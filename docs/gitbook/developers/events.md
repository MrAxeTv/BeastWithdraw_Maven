# Redemption Events

BeastWithdraw exposes Bukkit events in:

```java
me.mraxetv.beastwithdraw.events
```

They are fired during recognised **player right-click redemption attempts**.
They are cancellable requests, not successful-transaction receipts.

## Event Types

| Event | Registered note family |
| --- | --- |
| `CustomRedeemEvent` | Base event. Also the concrete event for mcMMO credit/skill notes and PlayerPoints notes. |
| `BTokensRedeemEvent` | BeastTokens currency notes. |
| `HeartRedeemEvent` | BeastLifeSteal heart notes. |
| `CashRedeemEvent` | Cash notes. |
| `BottleRedeemEvent` | XP bottles. |

All four specialised classes extend `CustomRedeemEvent`. They inherit its
handler list and cancellation state, so a listener for `CustomRedeemEvent`
also receives its subclasses.

## Available Data

`CustomRedeemEvent` has this constructor:

```java
public CustomRedeemEvent(Player player, ItemStack item,
                         double amount, String type, boolean offHand)
```

Each specialised event exposes the same constructor parameter types. Normal
integrations should listen for the events fired by BeastWithdraw rather than
constructing and firing their own.

| Method | Meaning |
| --- | --- |
| `getPlayer()` | The player attempting redemption. |
| `getItem()` | The original note item used by the redemption path. |
| `getAmount()` | Stored amount per note, as a `double`, before redemption tax or stack multiplication. |
| `getType()` | Note type ID from the interaction path. Compare IDs without assuming display-name casing. |
| `isOffHand()` | Whether the attempt came from the off hand. |
| `isCancelled()` | Current cancellation flag. |
| `setCancelled(boolean)` | Changes that flag. |

The event has no amount, player, or type setter. Treat `getItem()` as read-only.
Changing its data or stack size can interfere with the processor that runs
later. Clone it if you need to retain a snapshot.

`getAmount()` is not the final credited value. Sneak redemption may consume a
stack, taxes change the payout, heart capacity may permit only part of a note,
and cash processing uses the item's stored decimal value for its transaction.
Do not use the event's `double` as an exact cash receipt.

## Cancel Before Redemption Runs

Use `LOWEST` or `LOW` priority for a policy that must prevent all supported
right-click redemption types. The XP-bottle and heart processors run at
`NORMAL`. Cash, BeastTokens, and generic processors run at `HIGHEST`. Cancelling
at `HIGH`, `HIGHEST`, or `MONITOR` can therefore be too late for some types.

Example listener:

```java
import me.mraxetv.beastwithdraw.events.CustomRedeemEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

public final class LobbyRedemptionRule implements Listener {
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onRedeem(CustomRedeemEvent event) {
        if (event.getPlayer().getWorld().getName().equalsIgnoreCase("lobby")) {
            event.setCancelled(true);
        }
    }
}
```

Register it from your plugin's `onEnable` after declaring the
[BeastWithdraw dependency](api.md#compile-and-load):

```java
getServer().getPluginManager().registerEvents(new LobbyRedemptionRule(), this);
```

BeastWithdraw checks the cancellation flag before processing a redeemed value.
If the event remains cancelled when that processor runs, it does not credit
the balance or consume the note through that redemption path. Cancellation
after a processor has already run does not undo its transaction. Do not
uncancel another plugin's decision or modify events from a `MONITOR` listener.

For a server-wide world policy covering other redemption routes, use the
built-in [world restrictions](../notes/policies.md) instead of relying solely
on this example listener.

## Event Timing And Coverage

The interaction path first recognises the note and performs expiry and world
checks. Expired notes can be destroyed before any custom redemption event is
fired, and world-blocked attempts return before dispatch. The original Bukkit
interaction is cancelled before BeastWithdraw dispatches the custom event.

After dispatch starts, the appropriate BeastWithdraw listener performs its
remaining permission, capacity, tax, balance, and item-consumption work. An
uncancelled event can still end without a redemption: several rejection paths
return without setting the cancellation flag. A `MONITOR` listener that sees
`isCancelled() == false` therefore cannot infer payment success.

These events do **not** cover every movement of note value:

- The [depositor GUI](../menus/depositor.md) processes notes through its deposit
  service without firing these events.
- XP-bottle dispensers and XP death-note creation use their own listeners.
- Shopkeepers trades use the Shopkeepers integration's trade path.
- Withdrawal commands, withdrawal menu confirmation, and admin note creation
  do not emit these redemption events.

There is no general pre-withdraw or completed-transaction event in the current
event package. Use the existing note policies and transaction logs for the
behaviour they cover. Do not describe these right-click events as a complete
audit feed.
