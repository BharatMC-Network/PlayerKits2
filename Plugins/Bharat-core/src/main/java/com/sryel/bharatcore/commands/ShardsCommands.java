package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.*;
import revxrsal.commands.annotation.Suggest;
import revxrsal.commands.bukkit.annotation.CommandPermission;

public class ShardsCommands {

    private final BharatCore plugin;

    public ShardsCommands(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command("shards")
    @Description("Check your shards balance")
    public void shards(CommandSender sender, @Optional @Suggest("@players") OfflinePlayer target) {
        OfflinePlayer player = (target == null && sender instanceof Player) ? (Player) sender : target;
        if (player == null) {
            CC.send(sender, "<error>Usage: /shards <player>");
            return;
        }

        plugin.getShardsManager().getShardsAsync(player.getUniqueId()).thenAccept(shards -> {
            String formatted = plugin.getShardsManager().format(shards);

            if (player.equals(sender)) {
                String msg = plugin.getConfig().getString("shards-settings.messages.shards-self", "<gray>Your shards: <primary>{shards}")
                        .replace("{shards}", formatted);
                CC.send(sender, msg);
                if (sender instanceof Player p) {
                    CC.sendActionBar(p, msg);
                }
            } else {
                String msg = plugin.getConfig().getString("shards-settings.messages.shards-others", "<gray>{player}'s shards: <primary>{shards}")
                        .replace("{player}", player.getName())
                        .replace("{shards}", formatted);
                CC.send(sender, msg);
            }
        });
    }

    @Command("shardsadmin")
    @Description("Manage player shards")
    @CommandPermission("bharatcore.shards.admin")
    public void shardsAdmin(CommandSender sender, @Suggest("shards_actions") String action, @Suggest("@players") OfflinePlayer target, double amount) {
        String formatted = plugin.getShardsManager().format(amount);
        
        switch (action.toLowerCase()) {
            case "give" -> {
                plugin.getShardsManager().addShards(target.getUniqueId(), amount);
                CC.send(sender, "<white>You gave <primary>" + formatted + " Shards <white>to <#00a4fc>" + target.getName() + "<white>.");
                if (target.isOnline() && target.getPlayer() != null) {
                    CC.send(target.getPlayer(), "<white>You received <primary>" + formatted + " Shards.");
                }
            }
            case "set" -> {
                plugin.getShardsManager().setShards(target.getUniqueId(), amount);
                CC.send(sender, "<white>You set <#00a4fc>" + target.getName() + "'s <primary>Shards <white>to <primary>" + formatted + "<white>.");
                if (target.isOnline() && target.getPlayer() != null) {
                    CC.send(target.getPlayer(), "<white>Your shards were set to <primary>" + formatted + "<white>.");
                }
            }
            case "take" -> {
                plugin.getShardsManager().takeShards(target.getUniqueId(), amount);
                CC.send(sender, "<white>You took <primary>" + formatted + " Shards <white>from <#00a4fc>" + target.getName() + "<white>.");
                if (target.isOnline() && target.getPlayer() != null) {
                    CC.send(target.getPlayer(), "<white>You lost <primary>" + formatted + " Shards.");
                }
            }
            default -> CC.send(sender, "<error>Usage: /shardsadmin <give|set|take> <player> <amount>");
        }
    }

    @Command({"shardshop", "afkshop"})
    @Description("Open the shard shop menu")
    public void shardShop(Player sender) {
        if (!plugin.isModuleEnabled("shards")) {
            CC.send(sender, "<error>The shards module is disabled.");
            return;
        }
        new com.sryel.bharatcore.gui.ShardShopMenu(sender).open();
    }

    @Command({"daily", "dailyreward"})
    @Description("Claim your daily shard reward")
    public void claim(Player sender) {
        if (!plugin.isModuleEnabled("shards")) {
            CC.send(sender, "<error>The shards module is disabled.");
            return;
        }
        plugin.getDailyRewardManager().checkAndGiveReward(sender);
    }
}
