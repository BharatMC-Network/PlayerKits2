package com.sryel.bharatcore.gui;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.manager.ConfigManager;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class TpaMenu implements BaseMenu {

    private final Inventory inventory;
    private final Player requestor;
    private final int page;
    private final List<Player> targetablePlayers = new ArrayList<>();
    private final List<Player> thisPagePlayers = new ArrayList<>();

    public TpaMenu(Player requestor, int page) {
        this.requestor = requestor;
        this.page = page;
        
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().tpaMenuConfig;
        int size = cfg.getInt("player-menu.size", 36);
        String title = cfg.getString("player-menu.title", "Select Player").replace("{page}", String.valueOf(page));
        
        this.inventory = Bukkit.createInventory(this, size, CC.parseMixed(title));
        populate(cfg);
    }

    public void open() {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(requestor.getUniqueId())) {
            openBedrockForm();
            return;
        }
        requestor.openInventory(inventory);
    }

    private void openBedrockForm() {
        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title("Select Player")
            .content("Choose a player to send a teleport request to:");

        targetablePlayers.clear();
        boolean canSeeVanished = requestor.hasPermission("bharatcore.staff.seevanish");
        for (Player p : Bukkit.getOnlinePlayers()) {
            if (p.equals(requestor)) continue;
            if (p.hasMetadata("NPC")) continue;
            if (!canSeeVanished && BharatCore.getInstance().getStaffManager().isVanished(p.getUniqueId())) continue;
            targetablePlayers.add(p);
        }

        if (targetablePlayers.isEmpty()) {
            form.content("There are no other players online.");
            form.button("Close");
            form.validResultHandler((f, response) -> {});
            com.sryel.bharatcore.utils.FloodgateUtil.sendForm(requestor, form.build());
            return;
        }

        for (Player target : targetablePlayers) {
            form.button(target.getName());
        }

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index >= 0 && index < targetablePlayers.size()) {
                Player target = targetablePlayers.get(index);
                if (target != null && target.isOnline()) {
                    com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                        String title = "SEND TPA REQUEST";
                        String text = "Send a teleport request to " + target.getName() + "?";
                        com.sryel.bharatcore.utils.DialogManager.showConfirmationDialog(requestor, title, text, () -> {
                            requestor.performCommand("tpa " + target.getName());
                        }, () -> {
                            new TpaMenu(requestor, 1).open();
                        });
                    });
                }
            }
        });

        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(requestor, form.build());
    }

    private void populate(YamlConfiguration cfg) {
        inventory.clear();
        
        // Filler (respects empty list for floating look)
        Material fillerMat = Material.matchMaterial(cfg.getString("player-menu.filler.material", "AIR"));
        if (fillerMat != null && fillerMat != Material.AIR) {
            ItemStack filler = new ItemBuilder(fillerMat).name(cfg.getString("player-menu.filler.name", " ")).build();
            for (Integer slot : cfg.getIntegerList("player-menu.filler.slots")) {
                if (slot < inventory.getSize()) inventory.setItem(slot, filler);
            }
        }

        // Close
        int closeSlot = cfg.getInt("player-menu.close-button.slot", 31);
        if (closeSlot >= 0 && closeSlot < inventory.getSize()) {
            Material closeMat = Material.matchMaterial(cfg.getString("player-menu.close-button.material", "BARRIER"));
            inventory.setItem(closeSlot, 
                 new ItemBuilder(closeMat != null ? closeMat : Material.BARRIER)
                 .name(cfg.getString("player-menu.close-button.name", "<error>CLOSE"))
                 .lore(cfg.getStringList("player-menu.close-button.lore").toArray(new String[0])).build());
        }

        // Fill targetable players
        targetablePlayers.clear();
        boolean canSeeVanished = requestor.hasPermission("bharatcore.staff.seevanish");
        
        for (Player p : Bukkit.getOnlinePlayers()) {
            if (p.equals(requestor)) continue;
            if (p.hasMetadata("NPC")) continue;
            if (!canSeeVanished && BharatCore.getInstance().getStaffManager().isVanished(p.getUniqueId())) continue;
            targetablePlayers.add(p);
        }

        List<Integer> playerSlots = cfg.getIntegerList("player-menu.player-slots");
        int perPage = Math.max(1, playerSlots.size());
        int totalPages = (int) Math.ceil((double) targetablePlayers.size() / perPage);
        if (totalPages == 0) totalPages = 1;
        
        int startIndex = (page - 1) * perPage;
        
        thisPagePlayers.clear();
        for (int i = 0; i < perPage; i++) {
            int targetIndex = startIndex + i;
            if (targetIndex >= targetablePlayers.size()) break;
            
            Player target = targetablePlayers.get(targetIndex);
            thisPagePlayers.add(target);
            
            ItemStack head = new ItemBuilder(Material.PLAYER_HEAD)
                    .skullOwner(target)
                    .name(cfg.getString("player-menu.player-head.name", "").replace("{player}", target.getName()))
                    .lore(cfg.getStringList("player-menu.player-head.lore").stream().map(l -> l.replace("{player}", target.getName())).toArray(String[]::new))
                    .build();
            inventory.setItem(playerSlots.get(i), head);
        }

        // Pagination
        if (page > 1) {
            int prevSlot = cfg.getInt("player-menu.previous-page.slot", 27);
            if (prevSlot >= 0 && prevSlot < inventory.getSize()) {
                Material prevMat = Material.matchMaterial(cfg.getString("player-menu.previous-page.material", "ARROW"));
                inventory.setItem(prevSlot, 
                     new ItemBuilder(prevMat != null ? prevMat : Material.ARROW)
                     .name(cfg.getString("player-menu.previous-page.name", "PREVIOUS").replace("{page}", String.valueOf(page - 1)))
                     .lore(cfg.getStringList("player-menu.previous-page.lore").toArray(new String[0]))
                     .build());
            }
        }

        if (page < totalPages) {
            int nextSlot = cfg.getInt("player-menu.next-page.slot", 35);
            if (nextSlot >= 0 && nextSlot < inventory.getSize()) {
                Material nextMat = Material.matchMaterial(cfg.getString("player-menu.next-page.material", "ARROW"));
                inventory.setItem(nextSlot, 
                     new ItemBuilder(nextMat != null ? nextMat : Material.ARROW)
                     .name(cfg.getString("player-menu.next-page.name", "NEXT").replace("{page}", String.valueOf(page + 1)))
                     .lore(cfg.getStringList("player-menu.next-page.lore").toArray(new String[0]))
                     .build());
            }
        }
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    @Override
    public void onClick(InventoryClickEvent event) {
        int slot = event.getSlot();
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().tpaMenuConfig;
        
        if (slot == cfg.getInt("player-menu.close-button.slot", 31)) {
            requestor.closeInventory();
            return;
        }

        if (slot == cfg.getInt("player-menu.previous-page.slot", 27) && page > 1) {
            new TpaMenu(requestor, page - 1).open();
            return;
        }

        List<Integer> playerSlots = cfg.getIntegerList("player-menu.player-slots");
        int perPage = Math.max(1, playerSlots.size());
        int totalPages = (int) Math.ceil((double) targetablePlayers.size() / perPage);

        if (slot == cfg.getInt("player-menu.next-page.slot", 35) && page < totalPages) {
            new TpaMenu(requestor, page + 1).open();
            return;
        }
        
        if (playerSlots.contains(slot)) {
            int index = playerSlots.indexOf(slot);
            if (index < thisPagePlayers.size()) {
                Player target = thisPagePlayers.get(index);
                if (target != null && target.isOnline()) {
                    requestor.closeInventory();
                    
                    String title = "SEND TPA REQUEST";
                    String text = "Send a teleport request to " + target.getName() + "?";
                    
                    com.sryel.bharatcore.utils.DialogManager.showConfirmationDialog(requestor, title, text, () -> {
                        // Confirm action
                        requestor.performCommand("tpa " + target.getName());
                    }, () -> {
                        // Cancel action
                        new TpaMenu(requestor, page).open();
                    });
                }
            }
        }
    }
}
