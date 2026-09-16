package com.sryel.bharatcore.gui;

import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;

public class FreezeMenu implements BaseMenu {

    private final Inventory inventory;

    public FreezeMenu() {
        this.inventory = Bukkit.createInventory(this, 27, CC.toLegacy(CC.parseMixed("<error><bold>SCREEN SHARE REQUIRED")));
        populate();
    }

    private void populate() {
        org.bukkit.inventory.ItemStack filler = new ItemBuilder(Material.RED_STAINED_GLASS_PANE).name(" ").build();
        for (int i = 0; i < 27; i++) {
            inventory.setItem(i, filler);
        }

        org.bukkit.inventory.ItemStack rules = new ItemBuilder(Material.WRITTEN_BOOK)
            .name("<primary><bold>Server Rules")
            .lore(
                "<gray>Click to receive a link",
                "<gray>to our server rules."
            ).build();

        org.bukkit.inventory.ItemStack info = new ItemBuilder(Material.ENCHANTED_BOOK)
            .name("<error><bold>YOU ARE FROZEN!")
            .lore(
                "",
                "<gray>You have been flagged for a Screen-Share.",
                "<gray>Do <bold>NOT</bold> log out or you will be banned.",
                "",
                "<warning>Please join our Discord to talk with staff:",
                "<white>discord.gg/bharatmc"
            ).build();
            
        org.bukkit.inventory.ItemStack discord = new ItemBuilder(Material.LIGHT_BLUE_DYE)
            .name("<#5865F2><bold>Join Discord")
            .lore(
                "<gray>Click to receive a link",
                "<gray>to our Discord server."
            ).build();

        inventory.setItem(11, rules);
        inventory.setItem(13, info);
        inventory.setItem(15, discord);
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    @Override
    public void onClick(InventoryClickEvent event) {
        event.setCancelled(true);
        if (event.getRawSlot() == 11) {
            event.getWhoClicked().sendMessage(CC.parseMixed("<primary>Rules Link: <white><click:open_url:'https://bharatmc.net/rules'><u>https://bharatmc.net/rules</u></click>"));
        } else if (event.getRawSlot() == 15) {
            org.bukkit.entity.Player p = (org.bukkit.entity.Player) event.getWhoClicked();
            p.sendMessage(CC.parseMixed("\n<#5865F2>Discord Link: <white><click:open_url:'https://discord.gg/bharatmc'><u>https://discord.gg/bharatmc</u></click>\n<gray><i>(Press 'T' to open chat. Your menu will reopen in 10 seconds)</i>\n"));
            com.sryel.bharatcore.BharatCore.getInstance().getFreezeManager().grantTempMenuBypass(p, 10);
            p.closeInventory();
        }
    }
}
