package net.bharatmc.pvp.ranking;

import net.bharatmc.pvp.BharatPVP;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Nightly Elo decay task.
 * Players inactive for >= 14 days in ranked lose 2% of their Elo
 * (floored so they can never drop below 1000).
 */
public class EloDecayTask {

    private static final int    INACTIVE_DAYS  = 14;
    private static final double DECAY_PERCENT  = 0.02; // 2% per cycle
    private static final int    ELO_FLOOR      = 1000;

    private final BharatPVP plugin;

    public EloDecayTask(BharatPVP plugin) {
        this.plugin = plugin;
    }

    /** Schedule once every 24 hours from plugin startup. */
    public void schedule() {
        plugin.getServer().getAsyncScheduler().runAtFixedRate(plugin, task -> {
            plugin.getLogger().info("[EloDecay] Running nightly decay cycle...");
            int decayed = 0;

            // Pull every (uuid, mode, elo, last_match) row from the DB directly
            String sql = "SELECT uuid, mode, elo FROM player_mode_stats " +
                         "WHERE elo > ? AND last_match < NOW() - (? * INTERVAL '1 day')";

            try (Connection conn = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, ELO_FLOOR);
                ps.setInt(2, INACTIVE_DAYS);
                ResultSet rs = ps.executeQuery();

                String updateSql = "UPDATE player_mode_stats SET elo = ?, tier = ? WHERE uuid = ? AND mode = ?";
                try (PreparedStatement upd = conn.prepareStatement(updateSql)) {
                    while (rs.next()) {
                        String uuidStr = rs.getString("uuid");
                        String mode    = rs.getString("mode");
                        int    elo     = rs.getInt("elo");

                        int loss   = (int) (elo * DECAY_PERCENT);
                        int newElo = Math.max(ELO_FLOOR, elo - loss);

                        upd.setInt(1, newElo);
                        upd.setInt(2, net.bharatmc.pvp.ranking.PlayerProfile.computeTier(newElo));
                        upd.setString(3, uuidStr);
                        upd.setString(4, mode);
                        upd.addBatch();
                        decayed++;

                        // Evict cached profile so it reloads fresh next login
                        try {
                            plugin.getRankingManager().evictProfile(UUID.fromString(uuidStr));
                        } catch (Exception ignored) {}
                    }
                    upd.executeBatch();
                }
            } catch (SQLException e) {
                plugin.getLogger().severe("[EloDecay] DB error: " + e.getMessage());
            }

            plugin.getLogger().info("[EloDecay] Cycle complete. Decayed " + decayed + " rows.");
        }, 24, 24, TimeUnit.HOURS);
    }
}
