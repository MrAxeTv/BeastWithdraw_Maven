package me.mraxetv.beastwithdraw.commands.admin.subcmd;

import me.mraxetv.beastlib.commands.builder.CommandBuilder;
import me.mraxetv.beastlib.commands.builder.SubCommand;
import me.mraxetv.beastwithdraw.BeastWithdrawPlugin;
import me.mraxetv.beastwithdraw.utils.Utils;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Collections;
import java.util.List;

public class BWVersionCMD extends SubCommand {
    private static final String FREE_DOWNLOAD_URL = "https://modrinth.com/plugin/beastwithdraw";
    private static final String PLUS_DOWNLOAD_URL = "https://www.spigotmc.org/resources/beastwithdraw-plus-multy-withdraw.130867/";
    private static final String DIVIDER = "&8&m----------------------------------------";

    public BWVersionCMD(CommandBuilder handle, String name) {
        super(handle, name);
    }

    @Override
    public String getPermission() {
        return "BeastWithdraw.admin.version";
    }

    @Override
    public String getDescription() {
        return "Shows the plugin version, edition, and download links.";
    }

    @Override
    public List<String> getAliases() {
        return Collections.singletonList("ver");
    }

    @Override
    public boolean allowConsole() {
        return true;
    }

    @Override
    public void playerExecute(CommandSender sender, String[] strings) {
        sendVersionInformation(sender);
    }

    @Override
    public void consoleExecute(CommandSender sender, String[] strings) {
        sendVersionInformation(sender);
    }

    private void sendVersionInformation(CommandSender sender) {
        BeastWithdrawPlugin pl = BeastWithdrawPlugin.getInstance();
        boolean plus = pl.isPremiumProductBuild();

        pl.getUtils().sendMessage(sender, DIVIDER);
        pl.getUtils().sendMessage(sender, "&4Beast&bWithdraw &8» &ePlugin Information");
        pl.getUtils().sendMessage(sender, "&eAuthor: &fMrAxeTv");
        pl.getUtils().sendMessage(sender, "&eVersion: &f" + pl.getDescription().getVersion());
        pl.getUtils().sendMessage(sender, "&eEdition: " + (plus ? "&6Plus" : "&aFree"));
        sendDownloadLink(sender, pl, "&eFree version: ", "&a&n[Modrinth]", FREE_DOWNLOAD_URL);
        sendDownloadLink(sender, pl, "&ePlus version: ", "&6&n[SpigotMC]", PLUS_DOWNLOAD_URL);
        pl.getUtils().sendMessage(sender, DIVIDER);
    }

    private void sendDownloadLink(CommandSender sender, BeastWithdrawPlugin pl, String prefix, String label, String url) {
        if (sender instanceof Player) {
            try {
                BaseComponent[] prefixComponents = TextComponent.fromLegacyText(Utils.setColor(prefix));
                TextComponent message = new TextComponent(prefixComponents);
                TextComponent link = new TextComponent(TextComponent.fromLegacyText(Utils.setColor(label)));
                link.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, url));
                message.addExtra(link);
                ((Player) sender).spigot().sendMessage(message);
                return;
            } catch (Throwable ignored) {
                // Very old Spigot versions fall back to a visible URL below.
            }
        }
        pl.getUtils().sendMessage(sender, prefix + label + " &7" + url);
    }

    @Override
    public List<String> tabComplete(CommandSender commandSender, String[] strings) {
        return Collections.emptyList();
    }
}
