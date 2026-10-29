package com.sryel.bharatcore.gui;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.manager.TpaManager;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class TpaAcceptMenu implements BaseMenu {

    private final Inventory inventory;
    private final Player requestee; // The person being requested
    private final Player requester; // The person who sent the request

    public TpaAcceptMenu(Player requestee, Player requester) {
        this.requestee = requestee;
        this.requester = requester;
        
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().tpaMenuConfig;
        this.inventory = Bukkit.createInventory(this, cfg.getInt("accept-menu.size", 27), CC.parseMixed(cfg.getString("accept-menu.title", "<color:#37BFF8>CONFIRM TELEPORTATION")));
        
        populate(cfg);
    }

    public void open() {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(requestee.getUniqueId())) {
            openBedrockForm();
            return;
        }
        requestee.openInventory(inventory);
    }

    private void openBedrockForm() {
        if (requester == null || !requester.isOnline()) {
            CC.send(requestee, "<error>Player is offline!");
            return;
        }

        TpaManager.TpaRequest req = BharatCore.getInstance().getTpaManager().getRequest(requestee);
        String msg = (req != null && req.type == TpaManager.Type.HERE) ? "wants YOU to teleport to THEM" : "wants to teleport to YOU";

        org.geysermc.cumulus.form.ModalForm.Builder form = org.geysermc.cumulus.form.ModalForm.builder()
            .title(CC.toBedrock("Teleport Request"))
            .content(CC.toBedrock("<warning>" + requester.getName() + "</warning> " + msg + "\n\nThey are currently " + (requester.isFlying() ? "Flying" : "Walking") + "."))
            .button1(CC.toBedrock("<success>ACCEPT"))
            .button2(CC.toBedrock("<error>DENY"));

        form.validResultHandler((f, response) -> {
            if (response.clickedFirst()) {
                Bukkit.dispatchCommand(requestee, "tpaccept");
            } else {
                Bukkit.dispatchCommand(requestee, "tpdeny");
            }
        });

        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(requestee, form.build());
    }

    private void populate(YamlConfiguration cfg) {
        inventory.clear();
        
        // Safety check if requester logged out
        if (requester == null || !requester.isOnline()) {
            ItemStack error = new ItemBuilder(Material.BARRIER).name("<error>Player Offline").build();
            inventory.setItem(13, error);
            return;
        }

        Material fillerMat = Material.matchMaterial(cfg.getString("accept-menu.filler.material", "LIGHT_BLUE_STAINED_GLASS_PANE"));
        ItemStack filler = new ItemBuilder(fillerMat != null ? fillerMat : Material.LIGHT_BLUE_STAINED_GLASS_PANE)
            .name(cfg.getString("accept-menu.filler.name", " ")).build();
            
        for (Integer slot : cfg.getIntegerList("accept-menu.filler.slots")) {
            if (slot < inventory.getSize()) inventory.setItem(slot, filler);
        }

        TpaManager.TpaRequest req = BharatCore.getInstance().getTpaManager().getRequest(requestee);
        String flyingStatus = requester.isFlying() ? "YES" : "NO";
        String msg = (req != null && req.type == TpaManager.Type.HERE) ? "wants YOU to teleport to THEM" : "wants to teleport to YOU";

        // Requester Skull
        ItemStack head = new ItemBuilder(Material.PLAYER_HEAD)
                .skullOwner(requester)
                .name(cfg.getString("accept-menu.requester-skull.name", "").replace("{player}", requester.getName()))
                .lore(cfg.getStringList("accept-menu.requester-skull.lore").stream()
                        .map(l -> l.replace("{player}", requester.getName()).replace("{flying}", flyingStatus).replace("{message}", msg))
                        .toArray(String[]::new))
                .build();
        inventory.setItem(cfg.getInt("accept-menu.requester-skull.slot", 13), head);

        // Accept
        Material acceptMat = Material.matchMaterial(cfg.getString("accept-menu.accept.material", "LIME_STAINED_GLASS_PANE"));
        inventory.setItem(cfg.getInt("accept-menu.accept.slot", 11), 
             new ItemBuilder(acceptMat != null ? acceptMat : Material.LIME_STAINED_GLASS_PANE)
             .name(cfg.getString("accept-menu.accept.name", ""))
             .lore(cfg.getStringList("accept-menu.accept.lore").stream().map(l -> l.replace("{player}", requester.getName())).toArray(String[]::new)).build());

        // Deny
        Material denyMat = Material.matchMaterial(cfg.getString("accept-menu.deny.material", "RED_STAINED_GLASS_PANE"));
        inventory.setItem(cfg.getInt("accept-menu.deny.slot", 15), 
             new ItemBuilder(denyMat != null ? denyMat : Material.RED_STAINED_GLASS_PANE)
             .name(cfg.getString("accept-menu.deny.name", ""))
             .lore(cfg.getStringList("accept-menu.deny.lore").stream().map(l -> l.replace("{player}", requester.getName())).toArray(String[]::new)).build());
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    @Override
    public void onClick(InventoryClickEvent event) {
        int slot = event.getSlot();
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().tpaMenuConfig;
        
        if (slot == cfg.getInt("accept-menu.deny.slot", 33)) {
            requestee.closeInventory();
            Bukkit.dispatchCommand(requestee, "tpdeny");
            return;
        }

        if (slot == cfg.getInt("accept-menu.close.slot", 31)) {
            requestee.closeInventory();
            return;
        }

        if (slot == cfg.getInt("accept-menu.accept.slot", 29)) {
            requestee.closeInventory();
            Bukkit.dispatchCommand(requestee, "tpaccept");
        }
    }
}
