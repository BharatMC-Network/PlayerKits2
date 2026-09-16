package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Suggest;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Optional;
import revxrsal.commands.bukkit.annotation.CommandPermission;

public class PingCommand {
    private final BharatCore plugin;

    public PingCommand(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command("ping")
    @Description("Check your or another player's ping")
    public void ping(CommandSender sender, @Optional @Suggest("@players") Player target) {
        if (target != null) {
            String msg = plugin.getConfig().getString("messages.ping-others", "<#FF0000>{player}<gray>᾽ѕ ᴘɪɴɢ ɪѕ <#FF0000>{ping}ms")
                    .replace("{player}", target.getName())
                    .replace("{ping}", String.valueOf(target.getPing()));
            CC.send(sender, msg);
            if (sender instanceof Player p) {
                CC.sendActionBar(p, msg);
                p.playSound(p.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1f, 1f);
            }
        } else if (sender instanceof Player p) {
            String msg = plugin.getConfig().getString("messages.ping-self", "<gray>ʏᴏᴜʀ ᴘɪɴɢ ɪѕ <#FF0000>{ping}ms")
                    .replace("{ping}", String.valueOf(p.getPing()));
            CC.send(sender, msg);
            p.sendActionBar(CC.parseMixed(msg));
            p.playSound(p.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1f, 1f);
        } else {
            CC.send(sender, "<error>Console doesn't have a ping!");
        }
    }
}
