package com.sryel.bharatpolice.gui;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
import com.sryel.bharatpolice.BharatPolice;
import com.sryel.bharatpolice.model.BlackMarketItem;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class BlackMarketGUI implements Listener {

    private final Player player;
    private final BharatPolice plugin;
    private final Inventory inventory;
    private int page = 0;
    private final List<BlackMarketItem> items;

    public BlackMarketGUI(Player player, BharatPolice plugin) {
        this.player = player;
        this.plugin = plugin;
        this.inventory = Bukkit.createInventory(null, 54, CC.parse("&8[&5Dark Web&8] &7Auction House"));
        this.items = plugin.getBlackMarketManager().getActiveAuctions();
        
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
        render();
    }

    public void open() {
        player.openInventory(inventory);
    }

    private void render() {
        inventory.clear();

        // Fill background
        ItemStack glass = new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).name(" ").build();
        for (int i = 0; i < 9; i++) inventory.setItem(i, glass);
        for (int i = 45; i < 54; i++) inventory.setItem(i, glass);

        inventory.setItem(49, new ItemBuilder(Material.BARRIER).name("&cClose").build());

        // Pagination
        if (page > 0) {
            inventory.setItem(45, new ItemBuilder(Material.ARROW).name("&ePrevious Page").build());
        }
        if ((page + 1) * 36 < items.size()) {
            inventory.setItem(53, new ItemBuilder(Material.ARROW).name("&eNext Page").build());
        }

        int start = page * 36;
        int end = Math.min(start + 36, items.size());
        
        int slot = 9;
        for (int i = start; i < end; i++) {
            BlackMarketItem bmItem = items.get(i);
            
            ItemStack displayItem = bmItem.getItem().clone();
            ItemMeta meta = displayItem.getItemMeta();
            if (meta != null) {
                List<net.kyori.adventure.text.Component> lore = meta.hasLore() ? meta.lore() : new ArrayList<>();
                if (lore == null) lore = new ArrayList<>();
                lore.add(CC.parse(" "));
                lore.add(CC.parse("&8&m------------------------"));
                lore.add(CC.parse("&7Seller: &f" + Bukkit.getOfflinePlayer(bmItem.getSeller()).getName()));
                lore.add(CC.parse("&7Starting Bid: &a$" + bmItem.getStartingBid()));
                lore.add(CC.parse("&7Current Bid: &e$" + bmItem.getCurrentBid()));
                if (bmItem.getBuyNowPrice() > 0) {
                    lore.add(CC.parse("&7Buy-It-Now: &b$" + bmItem.getBuyNowPrice()));
                }
                
                long timeLeft = bmItem.getExpiresAt() - System.currentTimeMillis();
                String timeStr = timeLeft > 0 ? (timeLeft / 3600000) + "h " + ((timeLeft % 3600000) / 60000) + "m" : "&cExpired";
                lore.add(CC.parse("&7Ends in: &f" + timeStr));
                lore.add(CC.parse("&8&m------------------------"));
                
                if (bmItem.getSeller().equals(player.getUniqueId())) {
                    lore.add(CC.parse("&cThis is your item."));
                } else {
                    lore.add(CC.parse("&eLeft-Click to bid (+10%)"));
                    if (bmItem.getBuyNowPrice() > 0) {
                        lore.add(CC.parse("&bRight-Click to Buy-It-Now"));
                    }
                }
                
                meta.lore(lore);
                displayItem.setItemMeta(meta);
            }
            inventory.setItem(slot++, displayItem);
        }
    }

    @EventHandler
    public void onClick(InventoryClickEvent e) {
        if (!e.getInventory().equals(inventory)) return;
        e.setCancelled(true);

        if (!(e.getWhoClicked() instanceof Player p)) return;
        if (!p.equals(player)) return;

        int slot = e.getRawSlot();
        if (slot == 49) {
            p.closeInventory();
            return;
        }

        if (slot == 45 && page > 0) {
            page--;
            render();
            return;
        }

        if (slot == 53 && (page + 1) * 36 < items.size()) {
            page++;
            render();
            return;
        }

        if (slot >= 9 && slot < 45) {
            int itemIndex = (page * 36) + (slot - 9);
            if (itemIndex >= items.size()) return;

            BlackMarketItem bmItem = items.get(itemIndex);
            if (bmItem.getSeller().equals(p.getUniqueId())) {
                CC.send(p, "&cYou cannot bid on your own item!");
                return;
            }
            
            if (bmItem.isExpired()) {
                CC.send(p, "&cThis auction has already expired!");
                p.closeInventory();
                return;
            }

            com.sryel.bharatcore.model.PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(p.getUniqueId());

            if (e.isRightClick() && bmItem.getBuyNowPrice() > 0) {
                // Buy It Now
                if (!profile.hasBalance(bmItem.getBuyNowPrice())) {
                    CC.send(p, "&cYou do not have enough money to buy this!");
                    return;
                }
                profile.withdrawBalance(bmItem.getBuyNowPrice());
                plugin.getBlackMarketManager().placeBid(p.getUniqueId(), bmItem.getId(), bmItem.getBuyNowPrice());
                p.closeInventory();
                
            } else if (e.isLeftClick()) {
                // Bid +10%
                double nextBid = bmItem.getCurrentBid() * 1.10;
                if (bmItem.getCurrentBid() == 0) nextBid = bmItem.getStartingBid();
                else if (nextBid - bmItem.getCurrentBid() < 10) nextBid = bmItem.getCurrentBid() + 10; // minimum increment
                
                nextBid = Math.round(nextBid * 100.0) / 100.0;
                
                if (bmItem.getBuyNowPrice() > 0 && nextBid >= bmItem.getBuyNowPrice()) {
                    nextBid = bmItem.getBuyNowPrice();
                }

                if (!profile.hasBalance(nextBid)) {
                    CC.send(p, "&cYou do not have enough money to place a bid of $" + nextBid + "!");
                    return;
                }
                
                profile.withdrawBalance(nextBid);
                
                // Refund previous bidder
                if (bmItem.getHighestBidder() != null) {
                    com.sryel.bharatcore.model.PlayerProfile oldBidder = BharatCore.getInstance().getProfileManager().getProfile(bmItem.getHighestBidder());
                    if (oldBidder != null) {
                        oldBidder.addBalance(bmItem.getCurrentBid());
                        Player op = Bukkit.getPlayer(bmItem.getHighestBidder());
                        if (op != null) CC.send(op, "&cYou were outbid on the Black Market! $" + bmItem.getCurrentBid() + " has been refunded.");
                    }
                }
                
                plugin.getBlackMarketManager().placeBid(p.getUniqueId(), bmItem.getId(), nextBid);
                CC.send(p, "&aYou placed a bid of &e$" + nextBid + "&a!");
                p.closeInventory();
            }
        }
    }

    @EventHandler
    public void onClose(InventoryCloseEvent e) {
        if (e.getInventory().equals(inventory)) {
            HandlerList.unregisterAll(this);
        }
    }
}
