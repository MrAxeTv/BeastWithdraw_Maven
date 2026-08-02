package me.mraxetv.beastwithdraw.managers.assets;

import me.mraxetv.beastwithdraw.BeastWithdrawPlugin;
import me.mraxetv.beastwithdraw.commands.WithdrawCMD;
import org.bukkit.entity.Player;

public class BeastMcMMORedeemSkillHandler extends BeastMcMMORedeemHandler {
    public BeastMcMMORedeemSkillHandler(BeastWithdrawPlugin plugin, String id) {
        super(plugin, id, "Withdraw-Skill.yml", "Depositer-Skills.yml");
        removeLegacyPermissionConfig();
    }

    @Override
    public String getConfigName() {
        return "McMMORedeemSkillCredits";
    }

    @Override
    public WithdrawCMD getWithdrawCMD() {
        return null;
    }

    @Override
    public String getDepositorPermission() {
        return getPermissionNode("Depositor.Skill.Use");
    }

    @Override
    public String applyPlaceholders(String value, Player player) {
        if (value == null) {
            return null;
        }

        String skillName = getSkillPlaceholderContext();
        if (skillName == null || skillName.trim().isEmpty()) {
            skillName = "mcMMO Skill";
        }

        String text = value
                .replace("%type%", skillName)
                .replace("%skill%", skillName)
                .replace("%TYPE%", skillName)
                .replace("%SKILL%", skillName);
        return super.applyPlaceholders(text, player);
    }

    @Override
    public boolean hasRedeemPermission(Player player) {
        return hasPermissionNode(player, "Redeem");
    }

    @Override
    public boolean hasStackedRedeemPermission(Player player) {
        return hasPermissionNode(player, "Redeem.Stacked");
    }

    @Override
    public boolean hasWithdrawAllPermission(Player player) {
        return hasPermissionNode(player, "Withdraw.All");
    }

    @Override
    public boolean hasBypassFeePermission(Player player) {
        return hasPermissionNode(player, "ByPass.Fee");
    }

    @Override
    public boolean hasBypassTaxPermission(Player player) {
        return hasPermissionNode(player, "ByPass.Tax");
    }

    @Override
    public boolean hasPermissionNote(Player player, String permissionName) {
        if (permissionName == null || permissionName.trim().isEmpty()) {
            return false;
        }
        if (player == null) {
            return false;
        }
        return player.hasPermission(getPermissionNode("PermissionNotes." + permissionName.trim()));
    }

    private void removeLegacyPermissionConfig() {
        boolean changed = false;
        if (getConfig().contains("Settings.Permission")) {
            getConfig().remove("Settings.Permission");
            changed = true;
        }
        if (getConfig().contains("Settings.Permissions")) {
            getConfig().remove("Settings.Permissions");
            changed = true;
        }
        if (changed) {
            saveConfig();
        }
    }
}
