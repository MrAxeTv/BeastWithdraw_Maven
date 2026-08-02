package me.mraxetv.beastwithdraw.compatibility.shopkeepers;

import com.nisovin.shopkeepers.api.ShopkeepersAPI;
import com.nisovin.shopkeepers.api.events.ShopkeeperTradeEvent;
import com.nisovin.shopkeepers.api.trading.TradeEffect;
import com.nisovin.shopkeepers.api.ui.UISession;
import com.nisovin.shopkeepers.api.util.UnmodifiableItemStack;
import me.mraxetv.beastlib.lib.nbtapi.NBTItem;
import me.mraxetv.beastwithdraw.BeastWithdrawPlugin;
import me.mraxetv.beastwithdraw.managers.AssetHandler;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.inventory.TradeSelectEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.MerchantInventory;
import org.bukkit.inventory.MerchantRecipe;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * Adapts BeastWithdraw note inputs while they are inside a Shopkeepers trading UI.
 *
 * Shopkeepers and Minecraft compare modern item data components before firing the trade event.
 * Signer NBT and signer-specific lore therefore need to be adapted before a recipe can match. The
 * player's original item is kept outside the ItemStack and restored when it leaves the merchant
 * input. If a player shop receives the item, the Shopkeepers trade API is used to pass the original
 * signed item to the shop instead of the temporary recipe-matching representation.
 */
public final class ShopkeepersWithdrawHook implements Listener {

    private static final int FIRST_INPUT_SLOT = 0;
    private static final int SECOND_INPUT_SLOT = 1;

    private final BeastWithdrawPlugin plugin;
    private final Map<UUID, TrackedSession> trackedSessions = new HashMap<>();
    private final Set<UUID> pendingNormalizations = new HashSet<>();
    private boolean active = true;

    public ShopkeepersWithdrawHook(BeastWithdrawPlugin plugin) {
        this.plugin = plugin;
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    public void shutdown() {
        active = false;
        pendingNormalizations.clear();
        for (TrackedSession session : trackedSessions.values()) {
            restoreAll(session);
        }
        trackedSessions.clear();
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onInventoryOpen(InventoryOpenEvent event) {
        if (!(event.getPlayer() instanceof Player)) return;
        if (!(event.getInventory() instanceof MerchantInventory)) return;
        normalizeLater((Player) event.getPlayer());
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player)) return;
        Player player = (Player) event.getWhoClicked();
        TrackedSession session = trackedSessions.get(player.getUniqueId());

        int rawSlot = event.getRawSlot();
        if (session != null && (rawSlot == FIRST_INPUT_SLOT || rawSlot == SECOND_INPUT_SLOT)) {
            ItemStack restored = restoreSlot(session, rawSlot);
            if (restored != null) {
                event.setCurrentItem(restored);
            }
        }

        if (session != null || event.getView().getTopInventory() instanceof MerchantInventory) {
            normalizeLater(player);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onInventoryDrag(InventoryDragEvent event) {
        if (!(event.getWhoClicked() instanceof Player)) return;
        normalizeLater((Player) event.getWhoClicked());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onTradeSelect(TradeSelectEvent event) {
        if (!(event.getWhoClicked() instanceof Player)) return;
        normalizeLater((Player) event.getWhoClicked());
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onInventoryClose(InventoryCloseEvent event) {
        if (!(event.getPlayer() instanceof Player)) return;
        restoreSession((Player) event.getPlayer());
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerQuit(PlayerQuitEvent event) {
        restoreSession(event.getPlayer());
    }

    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onShopkeeperTrade(ShopkeeperTradeEvent event) {
        Player player = event.getPlayer();
        TrackedSession session = trackedSessions.get(player.getUniqueId());
        if (session == null || session.inventory != player.getOpenInventory().getTopInventory()) return;

        int firstSlot = event.isItemOrderSwapped() ? SECOND_INPUT_SLOT : FIRST_INPUT_SLOT;
        int secondSlot = event.isItemOrderSwapped() ? FIRST_INPUT_SLOT : SECOND_INPUT_SLOT;
        boolean altered = setOriginalReceivedItem(event, session, firstSlot, true);
        if (event.hasOfferedItem2()) {
            altered = setOriginalReceivedItem(event, session, secondSlot, false) || altered;
        }

        if (altered) {
            event.getTradeEffects().add(new TradeEffect() {
                @Override
                public void onTradeAborted(ShopkeeperTradeEvent tradeEvent) {
                    // The merchant input was not consumed, so the tracked original stays unchanged.
                }

                @Override
                public void onTradeApplied(ShopkeeperTradeEvent tradeEvent) {
                    syncTrackedAmounts(tradeEvent.getPlayer());
                }
            });
        }
    }

    private boolean setOriginalReceivedItem(
            ShopkeeperTradeEvent event,
            TrackedSession session,
            int physicalSlot,
            boolean firstItem
    ) {
        TrackedInput trackedInput = session.inputs.get(physicalSlot);
        if (trackedInput == null) return false;

        UnmodifiableItemStack offeredItem = firstItem
                ? event.getOfferedItem1()
                : event.getOfferedItem2();
        if (offeredItem == null) return false;

        ItemStack original = trackedInput.original.clone();
        original.setAmount(offeredItem.getAmount());
        UnmodifiableItemStack originalView = UnmodifiableItemStack.ofNonNull(original);
        if (firstItem) {
            event.setReceivedItem1(originalView);
        } else {
            event.setReceivedItem2(originalView);
        }
        return true;
    }

    private void normalizeLater(Player player) {
        if (!active || player == null) return;
        UUID playerId = player.getUniqueId();
        if (!pendingNormalizations.add(playerId)) return;

        Bukkit.getScheduler().runTask(plugin, () -> {
            pendingNormalizations.remove(playerId);
            if (active && player.isOnline()) {
                normalizeMerchantInputs(player);
            }
        });
    }

    private void normalizeMerchantInputs(Player player) {
        if (!isShopkeepersTradingSession(player)) {
            restoreSession(player);
            return;
        }

        InventoryView inventoryView = player.getOpenInventory();
        if (!(inventoryView.getTopInventory() instanceof MerchantInventory)) {
            restoreSession(player);
            return;
        }

        MerchantInventory merchantInventory = (MerchantInventory) inventoryView.getTopInventory();
        UUID playerId = player.getUniqueId();
        TrackedSession session = trackedSessions.get(playerId);
        if (session != null && session.inventory != merchantInventory) {
            restoreAll(session);
            trackedSessions.remove(playerId);
            session = null;
        }
        if (session == null) {
            session = new TrackedSession(merchantInventory);
            trackedSessions.put(playerId, session);
        }

        normalizeSlot(session, FIRST_INPUT_SLOT);
        normalizeSlot(session, SECOND_INPUT_SLOT);
        if (session.inputs.isEmpty()) {
            trackedSessions.remove(playerId);
        }
    }

    private void normalizeSlot(TrackedSession session, int slot) {
        ItemStack current = session.inventory.getItem(slot);
        TrackedInput trackedInput = session.inputs.get(slot);
        if (trackedInput != null) {
            if (isEmpty(current)) {
                session.inputs.remove(slot);
                return;
            }
            if (current.isSimilar(trackedInput.normalized)) {
                trackedInput.original.setAmount(current.getAmount());
                return;
            }
            session.inputs.remove(slot);
        }

        if (!isWithdrawNote(current)) return;
        ItemStack requiredItem = findMatchingRequiredItem(session.inventory, current);
        if (requiredItem == null || current.isSimilar(requiredItem)) return;

        ItemStack original = current.clone();
        ItemStack normalized = requiredItem.clone();
        normalized.setAmount(current.getAmount());
        session.inputs.put(slot, new TrackedInput(original, normalized));
        session.inventory.setItem(slot, normalized.clone());
    }

    private ItemStack findMatchingRequiredItem(MerchantInventory inventory, ItemStack offeredItem) {
        List<MerchantRecipe> recipes = inventory.getMerchant().getRecipes();
        int selectedRecipeIndex = inventory.getSelectedRecipeIndex();
        if (selectedRecipeIndex >= 0 && selectedRecipeIndex < recipes.size()) {
            ItemStack match = findMatchingIngredient(recipes.get(selectedRecipeIndex), offeredItem);
            if (match != null) return match;
        }

        for (int i = 0; i < recipes.size(); i++) {
            if (i == selectedRecipeIndex) continue;
            ItemStack match = findMatchingIngredient(recipes.get(i), offeredItem);
            if (match != null) return match;
        }
        return null;
    }

    private ItemStack findMatchingIngredient(MerchantRecipe recipe, ItemStack offeredItem) {
        for (ItemStack requiredItem : recipe.getIngredients()) {
            if (isSameWithdrawNoteIgnoringSigner(offeredItem, requiredItem)) {
                return requiredItem;
            }
        }
        return null;
    }

    private boolean isSameWithdrawNoteIgnoringSigner(ItemStack first, ItemStack second) {
        if (!isWithdrawNote(first) || !isWithdrawNote(second)) return false;
        ItemStack normalizedFirst = removeSignerIdentity(first);
        ItemStack normalizedSecond = removeSignerIdentity(second);
        return normalizedFirst.isSimilar(normalizedSecond);
    }

    private boolean isWithdrawNote(ItemStack itemStack) {
        if (isEmpty(itemStack) || !itemStack.hasItemMeta()) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if (!nbtItem.hasKey("bCraft") || !nbtItem.hasKey("RedeemType")) return false;

        String redeemType = nbtItem.getString("RedeemType");
        AssetHandler assetHandler = plugin.getWithdrawManager().getAssetHandler(redeemType);
        return assetHandler != null && nbtItem.hasKey(assetHandler.getNbtTag());
    }

    private ItemStack removeSignerIdentity(ItemStack itemStack) {
        ItemStack copy = itemStack.clone();
        ItemMeta itemMeta = copy.getItemMeta();
        if (itemMeta != null && itemMeta.hasLore()) {
            itemMeta.setLore(null);
            copy.setItemMeta(itemMeta);
        }

        NBTItem nbtItem = new NBTItem(copy);
        nbtItem.removeKey("Signer");
        nbtItem.removeKey("Signed");
        return nbtItem.getItem();
    }

    private boolean isShopkeepersTradingSession(Player player) {
        if (!ShopkeepersAPI.isEnabled()) return false;
        UISession session = ShopkeepersAPI.getUIRegistry().getUISession(player);
        return session != null
                && session.isValid()
                && session.isUIActive()
                && session.getUIType().equals(ShopkeepersAPI.getDefaultUITypes().getTradingUIType());
    }

    private void syncTrackedAmounts(Player player) {
        TrackedSession session = trackedSessions.get(player.getUniqueId());
        if (session == null) return;
        syncTrackedAmount(session, FIRST_INPUT_SLOT);
        syncTrackedAmount(session, SECOND_INPUT_SLOT);
        if (session.inputs.isEmpty()) {
            trackedSessions.remove(player.getUniqueId());
        }
    }

    private void syncTrackedAmount(TrackedSession session, int slot) {
        TrackedInput trackedInput = session.inputs.get(slot);
        if (trackedInput == null) return;
        ItemStack current = session.inventory.getItem(slot);
        if (isEmpty(current)) {
            session.inputs.remove(slot);
        } else if (current.isSimilar(trackedInput.normalized)) {
            trackedInput.original.setAmount(current.getAmount());
        } else {
            session.inputs.remove(slot);
        }
    }

    private void restoreSession(Player player) {
        pendingNormalizations.remove(player.getUniqueId());
        TrackedSession session = trackedSessions.remove(player.getUniqueId());
        if (session != null) {
            restoreAll(session);
        }
    }

    private void restoreAll(TrackedSession session) {
        restoreSlot(session, FIRST_INPUT_SLOT);
        restoreSlot(session, SECOND_INPUT_SLOT);
    }

    private ItemStack restoreSlot(TrackedSession session, int slot) {
        TrackedInput trackedInput = session.inputs.remove(slot);
        if (trackedInput == null) return null;

        ItemStack current = session.inventory.getItem(slot);
        if (isEmpty(current) || !current.isSimilar(trackedInput.normalized)) return null;

        ItemStack restored = trackedInput.original.clone();
        restored.setAmount(current.getAmount());
        session.inventory.setItem(slot, restored.clone());
        return restored;
    }

    private boolean isEmpty(ItemStack itemStack) {
        return itemStack == null || itemStack.getType().isAir() || itemStack.getAmount() <= 0;
    }

    private static final class TrackedSession {
        private final MerchantInventory inventory;
        private final Map<Integer, TrackedInput> inputs = new HashMap<>();

        private TrackedSession(MerchantInventory inventory) {
            this.inventory = inventory;
        }
    }

    private static final class TrackedInput {
        private final ItemStack original;
        private final ItemStack normalized;

        private TrackedInput(ItemStack original, ItemStack normalized) {
            this.original = original;
            this.normalized = normalized;
        }
    }
}
