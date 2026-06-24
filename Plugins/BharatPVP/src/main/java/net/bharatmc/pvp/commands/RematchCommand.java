package net.bharatmc.pvp.commands;

import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.arena.MapManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;

import java.util.UUID;

public class RematchCommand {

    private final BharatPVP plugin;

    public RematchCommand(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @Command("rematch")
    @Description("Request a rematch with your last opponent")
    public void rematch(Player player, String targetUuidStr) {
        UUID targetUuid;
        try {
            targetUuid = UUID.fromString(targetUuidStr);
        } catch (IllegalArgumentException e) {
            player.sendMessage("§cInvalid target.");
            return;
        }

        Player target = Bukkit.getPlayer(targetUuid);
        if (target == null) {
            player.sendMessage("§cYour opponent is no longer online.");
            return;
        }

        if (plugin.getCombatManager().getMatch(player) != null) {
            player.sendMessage("§cYou are currently in a match!");
            return;
        }
        if (plugin.getCombatManager().getMatch(target) != null) {
            player.sendMessage("§cThat player is currently in a match!");
            return;
        }

        if (plugin.getRematchManager().hasRequested(target, player)) {
            // Accept rematch
            player.sendMessage("§aRematch accepted!");
            target.sendMessage("§a" + player.getName() + " accepted your rematch!");

            plugin.getRematchManager().clear(target);

            String mode = plugin.getRematchManager().getLastMode(player);
            // BUG-20: carry over the ranked flag from the original match
            boolean ranked = plugin.getRematchManager().getLastRanked(player);

            // BUG-01: find a valid template name and world name separately
            String templateName = plugin.getMapManager().getRandomArena(mode);
            MapManager.ArenaTemplate template = plugin.getMapManager().getTemplate(templateName);

            if (template == null) {
                player.sendMessage("§cNo arenas available for rematch.");
                return;
            }

            // Generate a fresh world for this rematch
            String matchWorldName = "match-" + UUID.randomUUID().toString().substring(0, 8);
            plugin.getMapManager().generateArena(matchWorldName, templateName, world -> {
                if (world == null) {
                    player.sendMessage("§cFailed to generate arena for rematch.");
                    return;
                }
                // BUG-01: correct 6-arg signature: (p1, p2, mode, worldName, templateName, ranked)
                plugin.getCombatManager().startMatch(player, target, mode, world.getName(), templateName, ranked);
            });
        } else {
            // New explicit request — BUG-07: this is the ONLY place a pending request is created
            plugin.getRematchManager().requestRematch(player, target);
            player.sendMessage("§bRematch request sent to " + target.getName() + "! (30s to accept)");
            target.sendMessage("");
            target.sendMessage("§b§lREMATCH! §f" + player.getName() + " challenged you to a rematch.");
            target.sendMessage("§7Click the §b[REMATCH]§7 button in your chat to accept.");
        }
    }
}
