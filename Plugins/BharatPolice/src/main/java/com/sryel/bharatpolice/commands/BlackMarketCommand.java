package com.sryel.bharatpolice.commands;

import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatpolice.BharatPolice;
import com.sryel.bharatpolice.manager.ConfigManager;
import com.sryel.bharatpolice.manager.PoliceManager;
import org.bukkit.entity.Player;
import com.sryel.bharatcore.lib.lamp.annotation.Command;
import com.sryel.bharatcore.lib.lamp.bukkit.annotation.CommandPermission;

import java.util.List;
import java.util.Random;

public class BlackMarketCommand {

    private final BharatPolice plugin;
    private final PoliceManager policeManager;
    private final ConfigManager configManager;
    private final com.sryel.bharatpolice.manager.BlackMarketManager blackMarketManager;
    private final Random random = new Random();

    private final String[] funnyReplies = {
        "&cBlack Market? Never heard of it, Officer.",
        "&cSorry Officer, this is just a... uh... totally legal bakery!",
        "&cMove along, nothing to see here, Cop!",
        "&cWait, you're a cop? I left my oven on, gotta go!",
        "&cWe don't sell donuts here, Officer. Try the next block.",
        "&cAre you wearing a wire? Get out of here!",
        "&cBlack Market? You mean the 'Dark Colored Marketplace'? It's closed."
    };

    public BlackMarketCommand(BharatPolice plugin, PoliceManager policeManager, ConfigManager configManager, com.sryel.bharatpolice.manager.BlackMarketManager blackMarketManager) {
        this.plugin = plugin;
        this.policeManager = policeManager;
        this.configManager = configManager;
        this.blackMarketManager = blackMarketManager;
    }

    @Command({"blackmarket", "bm"})
    public void openBlackMarket(Player player) {
        if (!configManager.isBlackMarketEnabled()) {
            CC.send(player, "&cThe Black Market is currently disabled.");
            return;
        }

        // --- THE FUNNY COP DENIAL FEATURE ---
        if (policeManager.isOnDuty(player) || player.hasPermission("bharatpolice.cop")) {
            String randomMsg = funnyReplies[random.nextInt(funnyReplies.length)];
            CC.send(player, randomMsg);
            return;
        }

        // Open the Black Market GUI
        CC.send(player, "&8[&5Dark Web&8] &7Opening the Black Market Auction House...");
        new com.sryel.bharatpolice.gui.BlackMarketGUI(player, plugin).open();
    }

    @com.sryel.bharatcore.lib.lamp.annotation.Command({"blackmarket sell", "bm sell"})
    public void listBlackMarketItem(Player player, double startingBid, double buyNow, int hours) {
        if (!configManager.isBlackMarketEnabled()) {
            CC.send(player, "&cThe Black Market is currently disabled.");
            return;
        }

        if (policeManager.isOnDuty(player) || player.hasPermission("bharatpolice.cop")) {
            String randomMsg = funnyReplies[random.nextInt(funnyReplies.length)];
            CC.send(player, randomMsg);
            return;
        }

        org.bukkit.inventory.ItemStack hand = player.getInventory().getItemInMainHand();
        if (hand.getType().isAir()) {
            CC.send(player, "&cYou must be holding an item to list it on the Black Market!");
            return;
        }

        if (startingBid < 100) {
            CC.send(player, "&cStarting bid must be at least $100!");
            return;
        }

        if (buyNow > 0 && buyNow <= startingBid) {
            CC.send(player, "&cBuy-It-Now price must be greater than starting bid!");
            return;
        }

        if (hours < 1 || hours > 72) {
            CC.send(player, "&cExpiration time must be between 1 and 72 hours!");
            return;
        }

        long expiresAt = System.currentTimeMillis() + ((long) hours * 60 * 60 * 1000);
        
        blackMarketManager.listNewItem(player.getUniqueId(), hand.clone(), startingBid, buyNow, expiresAt);
        player.getInventory().setItemInMainHand(null);
        
        CC.send(player, "&aSuccessfully listed your item on the Black Market!");
        org.bukkit.Bukkit.broadcast(CC.parse("&8[&5Dark Web&8] &7A new illegal item has been listed for auction!"));
    }
}
