package com.sryel.bharatcore.gui;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class TpaConfirmMenu implements BaseMenu {

    private final Inventory inventory;
    private final Player requestor;
    private final Player target;

    public TpaConfirmMenu(Player requestor, Player target) {
        this.requestor = requestor;
        this.target = target;
        
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().tpaMenuConfig;
        this.inventory = Bukkit.createInventory(this, cfg.getInt("confirm-menu.size", 27), CC.parseMixed(cfg.getString("confirm-menu.title", "<color:#37BFF8>CONFIRM TPA REQUEST")));
        
        populate(cfg);
    }

    private void populate(YamlConfiguration cfg) {
        Material fillerMat = Material.matchMaterial(cfg.getString("confirm-menu.filler.material", "LIGHT_BLUE_STAINED_GLASS_PANE"));
        ItemStack filler = new ItemBuilder(fillerMat != null ? fillerMat : Material.LIGHT_BLUE_STAINED_GLASS_PANE)
            .name(cfg.getString("confirm-menu.filler.name", " ")).build();
            
        for (Integer slot : cfg.getIntegerList("confirm-menu.filler.slots")) {
            if (slot < inventory.getSize()) inventory.setItem(slot, filler);
        }

        String flyingStatus = target.isFlying() ? "YES" : "NO";

        // Target Skull
        ItemStack head = new ItemBuilder(Material.PLAYER_HEAD)
                .skullOwner(target)
                .name(cfg.getString("confirm-menu.target-skull.name", "").replace("{player}", target.getName()))
                .lore(cfg.getStringList("confirm-menu.target-skull.lore").stream()
                        .map(l -> l.replace("{player}", target.getName()).replace("{flying}", flyingStatus))
                        .toArray(String[]::new))
                .build();
        inventory.setItem(cfg.getInt("confirm-menu.target-skull.slot", 13), head);

        // Confirm
        Material confirmMat = Material.matchMaterial(cfg.getString("confirm-menu.confirm.material", "LIME_STAINED_GLASS_PANE"));
        inventory.setItem(cfg.getInt("confirm-menu.confirm.slot", 11), 
             new ItemBuilder(confirmMat != null ? confirmMat : Material.LIME_STAINED_GLASS_PANE)
             .name(cfg.getString("confirm-menu.confirm.name", ""))
             .lore(cfg.getStringList("confirm-menu.confirm.lore").stream().map(l -> l.replace("{player}", target.getName())).toArray(String[]::new)).build());

        // Cancel
        Material cancelMat = Material.matchMaterial(cfg.getString("confirm-menu.cancel.material", "RED_STAINED_GLASS_PANE"));
        inventory.setItem(cfg.getInt("confirm-menu.cancel.slot", 15), 
             new ItemBuilder(cancelMat != null ? cancelMat : Material.RED_STAINED_GLASS_PANE)
             .name(cfg.getString("confirm-menu.cancel.name", ""))
             .lore(cfg.getStringList("confirm-menu.cancel.lore").toArray(new String[0])).build());
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    @Override
    public void onClick(InventoryClickEvent event) {
        int slot = event.getSlot();
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().tpaMenuConfig;
        
        if (slot == cfg.getInt("confirm-menu.cancel.slot", 15)) {
            requestor.closeInventory();
            CC.send(requestor, "<color:#A8A8A8>TPA request cancelled.");
            return;
        }

        if (slot == cfg.getInt("confirm-menu.confirm.slot", 11)) {
            requestor.closeInventory();
            Bukkit.dispatchCommand(requestor, "tpa " + target.getName());
        }
    }
}
