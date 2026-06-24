package net.bharatmc.pvp.commands;

import net.bharatmc.pvp.BharatPVP;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Optional;
import revxrsal.commands.bukkit.annotation.CommandPermission;

public class KitSaveCommand {

    private final BharatPVP plugin;

    public KitSaveCommand(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @Command("kitsave")
    @CommandPermission("bharatpvp.admin")
    @Description("Save current inventory as a server kit")
    public void saveKit(Player player, String name, @Optional String displayName) {
        String kitName = name.toLowerCase();
        String finalDisplayName = displayName != null ? displayName : kitName;
        
        ItemStack[] contents = player.getInventory().getContents();
        String serialized = plugin.getKitManager().serializeItems(contents);

        if (serialized == null) {
            player.sendMessage("§cFailed to serialize inventory!");
            return;
        }

        plugin.getDatabaseManager().saveServerKit(
                kitName,
                finalDisplayName,
                player.getInventory().getItemInMainHand().getType().name(),
                "NORMAL",
                serialized
        );

        player.sendMessage("§aKit '§e" + kitName + "§a' has been saved to the database using your current inventory.");
    }
}
