package com.sryel.bharatcore.gui;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public class IgnoreListMenu implements BaseMenu {

    private final Inventory inventory;
    private final Player owner;
    private final List<UUID> ignoredList;

    public IgnoreListMenu(Player owner) {
        this.owner = owner;
        this.inventory = Bukkit.createInventory(this, 54, CC.parseMixed("<error>Ignored Players"));
        this.ignoredList = new ArrayList<>();
        
        populate();
    }

    private void populate() {
        inventory.clear();
        
        // Filler
        ItemStack filler = new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).name(" ").build();
        for (int i = 0; i < 9; i++) inventory.setItem(i, filler);
        for (int i = 45; i < 54; i++) inventory.setItem(i, filler);

        // Back Button
        inventory.setItem(49, new ItemBuilder(Material.ARROW).name("<warning>« Back to Settings").build());

        // Ignored Players
        Set<UUID> ignores = BharatCore.getInstance().getSocialManager().getIgnoreList(owner.getUniqueId());
        if (ignores == null || ignores.isEmpty()) {
            inventory.setItem(22, new ItemBuilder(Material.BARRIER).name("<error>No Ignored Players").build());
            return;
        }

        ignoredList.clear();
        ignoredList.addAll(ignores);

        int slot = 9;
        for (UUID uuid : ignoredList) {
            if (slot >= 45) break; 

            OfflinePlayer op = Bukkit.getOfflinePlayer(uuid);
            ItemStack head = new ItemStack(Material.PLAYER_HEAD);
            SkullMeta meta = (SkullMeta) head.getItemMeta();
            if (meta != null) {
                meta.setOwningPlayer(op);
                meta.displayName(CC.parseMixed("<error>" + (op.getName() != null ? op.getName() : "Unknown")));
                List<net.kyori.adventure.text.Component> lore = new ArrayList<>();
                lore.add(CC.parseMixed(""));
                lore.add(CC.parseMixed(" <gray>Status: <error>IGNORED"));
                lore.add(CC.parseMixed(""));
                lore.add(CC.parseMixed(" <gray>» <white>Click to unignore"));
                meta.lore(lore);
                head.setItemMeta(meta);
            }
            inventory.setItem(slot++, head);
        }
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    @Override
    public void onClick(InventoryClickEvent event) {
        int slot = event.getSlot();

        if (slot == 49) {
            new SettingsMenu(owner).open();
            return;
        }

        ItemStack clicked = event.getCurrentItem();
        if (clicked == null || clicked.getType() != Material.PLAYER_HEAD) return;

        int listIndex = slot - 9;
        if (listIndex >= 0 && listIndex < ignoredList.size()) {
            UUID target = ignoredList.get(listIndex);
            BharatCore.getInstance().getSocialManager().toggleIgnore(owner.getUniqueId(), target);
            CC.send(owner, "<success>You have unignored <warning>" + (Bukkit.getOfflinePlayer(target).getName()) + "<success>.");
            populate();
        }
    }

    public void open() {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(owner.getUniqueId())) {
            openBedrockForm();
            return;
        }
        owner.openInventory(inventory);
    }

    private void openBedrockForm() {
        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title("Ignored Players");

        Set<UUID> ignores = BharatCore.getInstance().getSocialManager().getIgnoreList(owner.getUniqueId());
        
        java.util.List<Runnable> actions = new ArrayList<>();
        
        if (ignores == null || ignores.isEmpty()) {
            form.content(CC.toBedrock("You have no ignored players."));
            form.button(CC.toBedrock("<warning>Back to Settings"));
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> new SettingsMenu(owner).open()));
        } else {
            form.content(CC.toBedrock("Click a player to unignore them."));
            form.button(CC.toBedrock("<warning>Back to Settings"));
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> new SettingsMenu(owner).open()));

            for (UUID uuid : ignores) {
                OfflinePlayer op = Bukkit.getOfflinePlayer(uuid);
                String name = op.getName() != null ? op.getName() : "Unknown";
                form.button(CC.toBedrock("<error>" + name + "\n<neutral>Ignored"));
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                    BharatCore.getInstance().getSocialManager().toggleIgnore(owner.getUniqueId(), uuid);
                    CC.send(owner, "<success>You have unignored <warning>" + name + "<success>.");
                    new IgnoreListMenu(owner).open();
                }));
            }
        }

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index >= 0 && index < actions.size()) {
                actions.get(index).run();
            }
        });

        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(owner, form.build());
    }
}
