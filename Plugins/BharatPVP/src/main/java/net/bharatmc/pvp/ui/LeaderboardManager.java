package net.bharatmc.pvp.ui;

import net.bharatmc.pvp.BharatPVP;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.EntityType;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

public class LeaderboardManager {

    private final BharatPVP plugin;
    private final List<ArmorStand> holograms = new ArrayList<>();
    private Location location;

    public LeaderboardManager(BharatPVP plugin) {
        this.plugin = plugin;
        this.location = plugin.getDatabaseManager().loadGlobalLocation("leaderboard");
        
        if (location != null) {
            startUpdateTask();
        }
    }

    public void setLocation(Location loc) {
        this.location = loc;
        plugin.getDatabaseManager().saveGlobalLocation("leaderboard", loc);
        refresh();
    }

    private void startUpdateTask() {
        plugin.getServer().getAsyncScheduler().runAtFixedRate(plugin, task -> {
            refresh();
        }, 1, 5, TimeUnit.MINUTES);
    }

    public void refresh() {
        if (location == null) return;

        plugin.getRankingManager().getTopPlayersAsync(10).thenAccept(topPlayers -> {
            plugin.getServer().getRegionScheduler().run(plugin, location, task -> {
                clearHolograms();
                
                Location current = location.clone().add(0, 3.5, 0);
                
                // Header
                spawnLine(current, "<gradient:#FFD700:#FF8C00><bold>🏆 GLOBAL TOP 10 🏆</bold></gradient>");
                current.add(0, -0.3, 0);
                spawnLine(current, "<gray>Practice Elo Leaderboard");
                current.add(0, -0.4, 0);

                for (int i = 0; i < topPlayers.size(); i++) {
                    LeaderboardEntry entry = topPlayers.get(i);
                    String color = i == 0 ? "<gold>" : (i == 1 ? "<white>" : (i == 2 ? "<brown>" : "<gray>"));
                    String line = "<yellow>#" + (i + 1) + " " + color + entry.name() + " <dark_gray>» <aqua>" + entry.elo() + " ELO";
                    spawnLine(current, line);
                    current.add(0, -0.25, 0);
                }
                
                current.add(0, -0.2, 0);
                spawnLine(current, "<dark_gray>Updated every 5 minutes");
            });
        }).exceptionally(ex -> {
            plugin.getLogger().severe("Failed to refresh leaderboard: " + ex.getMessage());
            return null;
        });
    }


    private void spawnLine(Location loc, String text) {
        ArmorStand as = (ArmorStand) loc.getWorld().spawnEntity(loc, EntityType.ARMOR_STAND);
        as.setVisible(false);
        as.setGravity(false);
        as.setCanPickupItems(false);
        as.setCustomNameVisible(true);
        as.setMarker(true);
        as.customName(MiniMessage.miniMessage().deserialize(text));
        holograms.add(as);
    }

    public void clearHolograms() {
        holograms.forEach(org.bukkit.entity.Entity::remove);
        holograms.clear();
        
        // Safety: remove any nearby armor stands that might be stuck
        if (location != null) {
            location.getWorld().getNearbyEntities(location, 2, 5, 2).stream()
                    .filter(e -> e.getType() == EntityType.ARMOR_STAND)
                    .forEach(org.bukkit.entity.Entity::remove);
        }
    }

    public static record LeaderboardEntry(String name, int elo) {}
}
