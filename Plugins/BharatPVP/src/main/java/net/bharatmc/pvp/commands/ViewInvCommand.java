package net.bharatmc.pvp.commands;

import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.arena.InventorySnapshot;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.bukkit.annotation.CommandPermission;

import java.util.UUID;

public class ViewInvCommand {

    private final BharatPVP plugin;

    public ViewInvCommand(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @Command("viewinv")
    @CommandPermission("bharatpvp.use")
    public void viewInv(Player player, String targetUuidStr) {
        UUID targetUuid;
        try {
            targetUuid = UUID.fromString(targetUuidStr);
        } catch (IllegalArgumentException e) {
            player.sendMessage("§cInvalid target.");
            return;
        }

        InventorySnapshot snapshot = plugin.getCombatManager().getSnapshot(targetUuid);
        if (snapshot == null) {
            player.sendMessage("§cInventory snapshot no longer available.");
            return;
        }

        Inventory inv = Bukkit.createInventory(null, 54, "§8View: §0" + snapshot.ownerName());
        
        // Items
        for (int i = 0; i < snapshot.contents().length; i++) {
            if (i < 36) {
                inv.setItem(i, snapshot.contents()[i]);
            }
        }

        // Armor in the bottom row (45-48)
        ItemStack[] armor = snapshot.armor(); // [Boots, Leggings, Chestplate, Helmet] usually
        for (int i = 0; i < armor.length; i++) {
            inv.setItem(45 + i, armor[i]);
        }

        // Stats item (Slot 53)
        inv.setItem(53, new net.bharatmc.pvp.utils.ItemBuilder(org.bukkit.Material.PAPER)
                .name("§bMatch Stats")
                .lore("§7Health: §f" + String.format("%.1f", snapshot.health()) + "/20",
                      "§7Food: §f" + snapshot.food() + "/20",
                      "§7Active Potions: §f" + snapshot.effects().size())
                .build());

        player.openInventory(inv);
    }
}
