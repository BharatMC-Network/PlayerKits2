package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerProfile;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Suggest;
import revxrsal.commands.annotation.Optional;
import revxrsal.commands.bukkit.annotation.CommandPermission;

public class PlaytimeCommand {

    private final BharatCore plugin;

    public PlaytimeCommand(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command("playtime")
    @CommandPermission("bharatcore.playtime")
    @Description("Check your or another player's playtime")
    public void playtime(CommandSender sender, @Optional @Suggest("@players") OfflinePlayer target) {
        Player player = (sender instanceof Player) ? (Player) sender : null;
        OfflinePlayer p = (target != null) ? target : (OfflinePlayer) sender;
        PlayerProfile profile = plugin.getProfileManager().getProfile(p.getUniqueId());
        
        long totalSeconds;
        if (profile != null) {
            totalSeconds = profile.getPlaytimeSeconds();
        } else {
            // Fallback to vanilla if profile not loaded yet (shouldn't happen for online players)
            totalSeconds = p.getStatistic(org.bukkit.Statistic.PLAY_ONE_MINUTE) / 20;
        }
        
        long days = totalSeconds / 86400;
        long hours = (totalSeconds % 86400) / 3600;
        long minutes = ((totalSeconds % 86400) % 3600) / 60;
        
        StringBuilder timeString = new StringBuilder();
        if (days > 0) timeString.append(days).append("d ");
        if (hours > 0) timeString.append(hours).append("h ");
        if (minutes > 0) timeString.append(minutes).append("m");
        if (timeString.length() == 0) timeString.append("< 1m");
        
        String finalTime = timeString.toString().trim();
        
        if (p.equals(player)) {
            CC.send(player, "<neutral>» &bYour Playtime: <highlight>" + finalTime);
            if (player != null) {
                com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                    new com.sryel.bharatcore.gui.PlaytimeMenu(player, 1).open();
                });
            }
        } else {
            CC.send(player, "<neutral>» &b" + p.getName() + "'s Playtime: <highlight>" + finalTime);
        }
    }
}
