package com.sryel.bharatcore.gui;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.manager.JailManager;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

import java.util.ArrayList;
import java.util.List;

public class JailMenu implements BaseMenu {

    private final Inventory inventory;
    private final Player owner;
    private final BharatCore plugin;
    private final List<JailManager.JailedPlayer> currentList;

    public JailMenu(BharatCore plugin, Player owner) {
        this.plugin = plugin;
        this.owner = owner;
        this.inventory = Bukkit.createInventory(this, 54, CC.parseMixed("<error>Jailed Players"));
        this.currentList = new ArrayList<>();
        populate();
    }

    private void populate() {
        inventory.clear();
        
        ItemStack filler = new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).name(" ").build();
        for (int i = 0; i < 9; i++) inventory.setItem(i, filler);
        for (int i = 45; i < 54; i++) inventory.setItem(i, filler);

        inventory.setItem(49, new ItemBuilder(Material.BARRIER).name("<error>Close").build());

        currentList.clear();
        currentList.addAll(plugin.getJailManager().getJailedPlayers());

        int slot = 9;
        for (JailManager.JailedPlayer jp : currentList) {
            if (slot >= 45) break; 
            
            String name = Bukkit.getOfflinePlayer(jp.uuid).getName();
            if (name == null) name = "Unknown";
            
            long timeElapsed = System.currentTimeMillis() - jp.jailedAt;
            long total = jp.initialTime;
            long secLeft = jp.timeLeft / 1000;
            
            String timeLeftStr = formatTime(secLeft);
            String initialTimeStr = formatTime(total / 1000);

            ItemStack head = new ItemStack(Material.PLAYER_HEAD);
            SkullMeta meta = (SkullMeta) head.getItemMeta();
            if (meta != null) {
                meta.setOwningPlayer(Bukkit.getOfflinePlayer(jp.uuid));
                meta.displayName(CC.parseMixed("<error><b>" + name));
                List<net.kyori.adventure.text.Component> lore = new ArrayList<>();
                lore.add(CC.parseMixed(" "));
                lore.add(CC.parseMixed("<gray>Jail: <white>" + jp.jailName));
                lore.add(CC.parseMixed("<gray>Reason: <white>" + jp.reason));
                lore.add(CC.parseMixed("<gray>Jailed By: <white>" + jp.jailedBy));
                lore.add(CC.parseMixed(" "));
                lore.add(CC.parseMixed("<gray>Time Left: <warning>" + timeLeftStr + " <gray>/ " + initialTimeStr));
                lore.add(CC.parseMixed(" "));
                lore.add(CC.parseMixed("<success>Left-Click to Unjail"));
                lore.add(CC.parseMixed("<warning>Right-Click to Teleport to them"));
                meta.lore(lore);
                head.setItemMeta(meta);
            }
            inventory.setItem(slot++, head);
        }
    }
    
    private String formatTime(long sec) {
        long m = sec / 60;
        long h = m / 60;
        long d = h / 24;
        String formatted = String.format("%02d:%02d:%02d", h % 24, m % 60, sec % 60);
        if (d > 0) formatted = d + "d " + formatted;
        return formatted;
    }

    public void open() {
        owner.openInventory(inventory);
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    @Override
    public void onClick(InventoryClickEvent event) {
        int slot = event.getSlot();

        if (slot == 49) {
            owner.closeInventory();
            return;
        }

        int listIndex = slot - 9;
        if (listIndex >= 0 && listIndex < currentList.size()) {
            JailManager.JailedPlayer jp = currentList.get(listIndex);
            
            if (event.isLeftClick()) {
                plugin.getJailManager().unjailPlayer(jp.uuid);
                owner.closeInventory();
                CC.send(owner, "<success>Unjailed player.");
            } else if (event.isRightClick()) {
                Player p = Bukkit.getPlayer(jp.uuid);
                if (p != null) {
                    owner.teleport(p);
                    CC.send(owner, "<success>Teleported to player.");
                } else {
                    CC.send(owner, "<error>Player is offline!");
                }
            }
        }
    }
}
