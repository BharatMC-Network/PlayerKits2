package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerProfile;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Suggest;
import revxrsal.commands.annotation.Usage;
import revxrsal.commands.bukkit.annotation.CommandPermission;

public class MessageCommands {

    private final BharatCore plugin;

    public MessageCommands(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command({"message", "msg", "tell", "whisper", "w"})
    @Description("Send a private message to a player")
    @Usage("/msg <player> <message>")
    public void message(Player sender, @revxrsal.commands.annotation.Optional @Suggest("@players") Player target, @revxrsal.commands.annotation.Optional String[] messageArgs) {
        if (target == null || messageArgs == null || messageArgs.length == 0) {
            CC.send(sender, "<red>Usage: /msg <player> <message>");
            return;
        }
        String message = String.join(" ", messageArgs);
        if (!plugin.isModuleEnabled("social")) {
            CC.send(sender, "<red>The social module is disabled.");
            return;
        }

        if (sender.equals(target)) {
            CC.send(sender, "<red>You cannot message yourself!");
            return;
        }

        // Vanish check: hide staff from normal players (show "not found" to avoid revealing vanished players)
        boolean targetVanished = plugin.getStaffManager().isVanished(target.getUniqueId());
        boolean senderCanSeeVanish = sender.hasPermission("bharatcore.staff.seevanish");
        if (targetVanished && !senderCanSeeVanish) {
            CC.send(sender, "<red>Player not found.");
            return;
        }

        if (plugin.getSocialManager().isIgnored(target.getUniqueId(), sender.getUniqueId())) {
            CC.send(sender, "<red>You cannot message this player.");
            return;
        }

        PlayerProfile targetProfile = plugin.getProfileManager().getProfile(target.getUniqueId());
        if (targetProfile != null && !targetProfile.isDmsEnabled()) {
            CC.send(sender, "<red>This player has disabled their private messages.");
            return;
        }

        PlayerProfile senderProfile = plugin.getProfileManager().getProfile(sender.getUniqueId());
        if (senderProfile != null && !senderProfile.isDmsEnabled()) {
            CC.send(sender, "<red>You have disabled your private messages! /settings to enable.");
            return;
        }

        sendPrivateMessage(sender, target, message);
    }

    @Command({"reply", "r"})
    @Description("Reply to your last private message")
    @Usage("/reply <message>")
    public void reply(Player sender, @revxrsal.commands.annotation.Optional String[] messageArgs) {
        if (messageArgs == null || messageArgs.length == 0) {
            CC.send(sender, "<red>Usage: /reply <message>");
            return;
        }
        String message = String.join(" ", messageArgs);
        if (!plugin.isModuleEnabled("social")) {
            CC.send(sender, "<red>The social module is disabled.");
            return;
        }

        UUID targetUUID = plugin.getSocialManager().getReplyTarget(sender.getUniqueId());
        if (targetUUID == null) {
            CC.send(sender, "<red>You have no one to reply to.");
            return;
        }

        Player target = Bukkit.getPlayer(targetUUID);
        if (target == null) {
            CC.send(sender, "<red>The player you were messaging is no longer online.");
            return;
        }

        // Vanish check on reply too
        boolean targetVanished = plugin.getStaffManager().isVanished(target.getUniqueId());
        if (targetVanished && !sender.hasPermission("bharatcore.staff.seevanish")) {
            CC.send(sender, "<red>The player you were messaging is no longer online.");
            return;
        }

        if (plugin.getSocialManager().isIgnored(target.getUniqueId(), sender.getUniqueId())) {
            CC.send(sender, "<red>You cannot message this player.");
            return;
        }

        PlayerProfile targetProfile = plugin.getProfileManager().getProfile(target.getUniqueId());
        if (targetProfile != null && !targetProfile.isDmsEnabled()) {
            CC.send(sender, "<red>This player has disabled their private messages.");
            return;
        }

        sendPrivateMessage(sender, target, message);
    }

    @Command("ignore")
    @Description("Ignore all messages and TPA requests from a player")
    @Usage("/ignore <player>")
    public void ignore(Player sender, @Suggest("@players") Player target) {
        if (!plugin.isModuleEnabled("social")) {
            CC.send(sender, "<red>The social module is disabled.");
            return;
        }

        if (sender.equals(target)) {
            CC.send(sender, "<red>You cannot ignore yourself.");
            return;
        }

        boolean ignored = plugin.getSocialManager().toggleIgnore(sender.getUniqueId(), target.getUniqueId());
        String targetName = plugin.getNickManager().getNick(target.getUniqueId());
        if (targetName == null) targetName = target.getName();

        if (ignored) {
            CC.send(sender, "<green>You are now ignoring <yellow>" + targetName + "<green>.");
        } else {
            CC.send(sender, "<green>You are no longer ignoring <yellow>" + targetName + "<green>.");
        }
    }

    @Command("socialspy")
    @Description("Toggle Social Spy to see private messages")
    @CommandPermission("bharatcore.socialspy")
    public void socialSpy(Player sender) {
        if (!plugin.isModuleEnabled("social")) {
            CC.send(sender, "<red>The social module is disabled.");
            return;
        }

        plugin.getSocialManager().toggleSocialSpy(sender.getUniqueId());
        boolean enabled = plugin.getSocialManager().hasSocialSpy(sender.getUniqueId());
        CC.send(sender, "<gray>Social Spy is now " + (enabled ? "<green>ENABLED" : "<red>DISABLED") + "<gray>.");
    }

    @Command("msgtoggle")
    @Description("Toggle private messages")
    public void msgToggle(Player player) {
        if (!plugin.isModuleEnabled("social")) {
            CC.send(player, "<red>The social module is disabled.");
            return;
        }

        PlayerProfile profile = plugin.getProfileManager().getProfile(player.getUniqueId());
        if (profile == null) return;

        boolean newState = !profile.isDmsEnabled();
        profile.setDmsEnabled(newState);
        
        if (newState) {
            CC.send(player, "<green>Messages enabled. You can now receive DMs again.");
        } else {
            CC.send(player, "<red>Messages disabled. You will no longer receive DMs.");
        }
        player.playSound(player.getLocation(), Sound.UI_BUTTON_CLICK, 1f, 1f);
    }

    private void sendPrivateMessage(Player sender, Player target, String message) {
        String senderNick = plugin.getNickManager().getNick(sender.getUniqueId());
        String targetNick = plugin.getNickManager().getNick(target.getUniqueId());
        
        String sName = senderNick != null ? senderNick : sender.getName();
        String tName = targetNick != null ? targetNick : target.getName();

        String senderFormat = "<dark_gray>[<#FFAA00>You <dark_gray>-> <#FFAA00>" + tName + "<dark_gray>] <#FFAA00>" + message;
        String receiverFormat = "<dark_gray>[<#55FFFF>" + sName + " <dark_gray>-> <#55FFFF>You<dark_gray>] <#55FFFF>" + message;

        CC.send(sender, senderFormat);
        CC.send(target, receiverFormat);

        // Sound alert for receiver
        target.playSound(target.getLocation(), Sound.BLOCK_NOTE_BLOCK_CHIME, 1f, 1.5f);

        // Update reply channels
        plugin.getSocialManager().setReplyTarget(target.getUniqueId(), sender.getUniqueId());
        plugin.getSocialManager().setReplyTarget(sender.getUniqueId(), target.getUniqueId());

        // Social Spy alert for staff
        String spyFormat = "<dark_gray>[SPY] <gray>" + sName + " -> " + tName + ": <#FFE474>" + message;
        for (Player staff : Bukkit.getOnlinePlayers()) {
            if (plugin.getSocialManager().hasSocialSpy(staff.getUniqueId()) && !staff.equals(sender) && !staff.equals(target)) {
                CC.send(staff, spyFormat);
            }
        }
    }
}
