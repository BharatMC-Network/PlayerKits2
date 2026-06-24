package net.bharatmc.pvp.ui;

import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.utils.ItemUtils;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class DuelRoundSelectorGui {

    private static final LegacyComponentSerializer LEGACY = LegacyComponentSerializer.legacySection();

    public static void open(Player player, Player target, String kitId) {
        open(player, target, target.getName(), kitId);
    }

    public static void open(Player player, Object targetObj, String targetName, String kitId) {
        Gui gui = Gui.gui()

                .title(LEGACY.deserialize("§8Best of how many rounds?"))
                .rows(6)
                .disableAllInteractions()
                .create();

        // Round options: 1, 3, 5, 7, 9, 11, 15, 20
        int[] options = {1, 3, 5, 7, 9, 11, 15, 20};
        int[] slots = {10, 12, 14, 16, 28, 30, 32, 34};

        for (int i = 0; i < options.length; i++) {
            int rounds = options[i];
            int slot = slots[i];
            
            boolean hasPerm = rounds <= 1 || player.hasPermission("bharatpvp.rounds." + rounds) || player.hasPermission("bharatpvp.admin");
            
            Material mat = hasPerm ? Material.PAPER : Material.BARRIER;
            String name = (hasPerm ? "§a§lBest of " : "§c§lBest of ") + rounds;
            String lore = hasPerm ? "§7Click to send the challenge!" : "§cRequires VIP rank!";

            gui.setItem(slot, ItemBuilder.from(ItemUtils.create(mat, name, lore)).asGuiItem(event -> {
                if (!hasPerm) {
                    player.sendMessage("§cYou don't have permission for " + rounds + " rounds!");
                    return;
                }
                player.closeInventory();
                if (targetObj instanceof Player localTarget) {
                    BharatPVP.getInstance().getDuelRequestManager().sendRequest(player, localTarget, kitId, false, rounds);
                } else {
                    // It's a remote target name
                    BharatPVP.getInstance().getDuelRequestManager().sendRemoteRequest(player, null, targetName, kitId, false, rounds);
                }
            }));

        }

        gui.open(player);
    }
}
