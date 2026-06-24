package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.sql.*;
import com.sryel.bharatcore.model.Mail;
import com.sryel.bharatcore.utils.SchedulerUtil;

public class SocialManager {

    private final BharatCore plugin;
    // Maps recipient -> last sender for /reply
    private final Map<UUID, UUID> replyChannels = new ConcurrentHashMap<>();
    // Maps user -> Set of ignored UUIDs
    private final Map<UUID, Set<UUID>> ignoreLists = new ConcurrentHashMap<>();

    public SocialManager(BharatCore plugin) {
        this.plugin = plugin;
    }

    public void setReplyTarget(UUID recipient, UUID sender) {
        replyChannels.put(recipient, sender);
    }

    public UUID getReplyTarget(UUID recipient) {
        return replyChannels.get(recipient);
    }

    public void toggleSocialSpy(UUID uuid) {
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        if (profile != null) {
            profile.setSocialSpyEnabled(!profile.isSocialSpyEnabled());
        }
    }

    public boolean hasSocialSpy(UUID uuid) {
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        return profile != null && profile.isSocialSpyEnabled();
    }

    public boolean isIgnored(UUID user, UUID target) {
        Set<UUID> ignores = ignoreLists.get(user);
        return ignores != null && ignores.contains(target);
    }

    public Set<UUID> getIgnoreList(UUID user) {
        return ignoreLists.get(user);
    }

    public boolean toggleIgnore(UUID user, UUID target) {
        Set<UUID> ignores = ignoreLists.computeIfAbsent(user, k -> ConcurrentHashMap.newKeySet());
        if (ignores.contains(target)) {
            ignores.remove(target);
            deleteIgnoreFromDb(user, target);
            return false;
        } else {
            ignores.add(target);
            saveIgnoreToDb(user, target);
            return true;
        }
    }

    // --- Persistence Logic ---

    public void loadIgnores(UUID user) {
        plugin.getDatabaseManager().getExecutor().execute(() -> {
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("SELECT ignored_uuid FROM bharat_ignores WHERE uuid = ?")) {
                ps.setString(1, user.toString());
                ResultSet rs = ps.executeQuery();
                Set<UUID> ignores = ConcurrentHashMap.newKeySet();
                while (rs.next()) {
                    ignores.add(UUID.fromString(rs.getString("ignored_uuid")));
                }
                if (!ignores.isEmpty()) {
                    ignoreLists.put(user, ignores);
                }
            } catch (SQLException e) {
                plugin.getLogger().severe("Error loading ignores for " + user + ": " + e.getMessage());
            }
        });
    }

    private void saveIgnoreToDb(UUID user, UUID target) {
        plugin.getDatabaseManager().getExecutor().execute(() -> {
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("INSERT INTO bharat_ignores (uuid, ignored_uuid) VALUES (?, ?)")) {
                ps.setString(1, user.toString());
                ps.setString(2, target.toString());
                ps.executeUpdate();
            } catch (SQLException e) {
                plugin.getLogger().severe("Error saving ignore ( " + user + " -> " + target + "): " + e.getMessage());
            }
        });
    }

    private void deleteIgnoreFromDb(UUID user, UUID target) {
        plugin.getDatabaseManager().getExecutor().execute(() -> {
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("DELETE FROM bharat_ignores WHERE uuid = ? AND ignored_uuid = ?")) {
                ps.setString(1, user.toString());
                ps.setString(2, target.toString());
                ps.executeUpdate();
            } catch (SQLException e) {
                plugin.getLogger().severe("Error deleting ignore ( " + user + " -> " + target + "): " + e.getMessage());
            }
        });
    }

    // --- Offline Mail Logic ---

    public void sendMail(UUID receiver, String senderName, String message) {
        plugin.getDatabaseManager().getExecutor().execute(() -> {
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("INSERT INTO bharat_mail (receiver_uuid, sender_name, message) VALUES (?, ?, ?)")) {
                ps.setString(1, receiver.toString());
                ps.setString(2, senderName);
                ps.setString(3, message);
                ps.executeUpdate();
            } catch (SQLException e) {
                plugin.getLogger().severe("Error sending mail to " + receiver + ": " + e.getMessage());
            }
        });
    }

    public void getMailAsync(UUID receiver, java.util.function.Consumer<List<Mail>> callback) {
        plugin.getDatabaseManager().getExecutor().execute(() -> {
            List<Mail> mails = new ArrayList<>();
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("SELECT * FROM bharat_mail WHERE receiver_uuid = ? ORDER BY sent_at DESC")) {
                ps.setString(1, receiver.toString());
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    mails.add(new Mail(
                            rs.getInt("id"),
                            rs.getString("sender_name"),
                            rs.getString("message"),
                            rs.getTimestamp("sent_at")
                    ));
                }
                callback.accept(mails);
            } catch (SQLException e) {
                plugin.getLogger().severe("Error fetching mail for " + receiver + ": " + e.getMessage());
            }
        });
    }

    public void clearMail(UUID receiver) {
        plugin.getDatabaseManager().getExecutor().execute(() -> {
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("DELETE FROM bharat_mail WHERE receiver_uuid = ?")) {
                ps.setString(1, receiver.toString());
                ps.executeUpdate();
            } catch (SQLException e) {
                plugin.getLogger().severe("Error clearing mail for " + receiver + ": " + e.getMessage());
            }
        });
    }

    public void removePlayer(UUID uuid) {
        replyChannels.remove(uuid);
        replyChannels.values().removeIf(target -> target.equals(uuid));
        ignoreLists.remove(uuid);
    }

    /**
     * Note: In a full implementation, you should load/save ignore lists from the database.
     * For now, we'll keep them in memory per session for performance, 
     * but we can add DB persistence if requested.
     */
}
