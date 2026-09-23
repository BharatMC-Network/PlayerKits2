package com.sryel.bharatcore.model;

import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

import java.util.UUID;

/**
 * Canonical result of a player-resolver lookup.
 *
 * <pre>
 * Resolution order (implemented in NickManager#resolvePlayer):
 *   1. UUID parse
 *   2. Exact online real username
 *   3. Exact online nickname  (activeNicks / nickToUuid cache)
 *   4. Persisted nickname from SQL  (metadata LIKE query)
 *   5. Exact offline real username  (bharat_stats.player_name)
 *   6. NOT_FOUND
 * </pre>
 *
 * Nickname is strictly a display alias. UUID is always the canonical identity.
 */
public final class PlayerResolution {

    public enum Status { ONLINE, OFFLINE, NOT_FOUND }

    private final UUID uuid;
    private final String realName;
    private final String nickname;        // null if not nicked
    private final Player onlinePlayer;   // null when offline
    private final OfflinePlayer offlinePlayer;
    private final Status status;

    private PlayerResolution(UUID uuid, String realName, String nickname,
                             Player onlinePlayer, OfflinePlayer offlinePlayer, Status status) {
        this.uuid = uuid;
        this.realName = realName;
        this.nickname = nickname;
        this.onlinePlayer = onlinePlayer;
        this.offlinePlayer = offlinePlayer;
        this.status = status;
    }

    // --- Factory methods ---

    public static PlayerResolution online(UUID uuid, String realName, String nickname,
                                          Player onlinePlayer, OfflinePlayer offlinePlayer) {
        return new PlayerResolution(uuid, realName, nickname, onlinePlayer, offlinePlayer, Status.ONLINE);
    }

    public static PlayerResolution offline(UUID uuid, String realName, String nickname,
                                           OfflinePlayer offlinePlayer) {
        return new PlayerResolution(uuid, realName, nickname, null, offlinePlayer, Status.OFFLINE);
    }

    public static PlayerResolution notFound() {
        return new PlayerResolution(null, null, null, null, null, Status.NOT_FOUND);
    }

    // --- Accessors ---

    public UUID getUuid()                    { return uuid; }
    public String getRealName()              { return realName; }
    /** Null if the resolved player is not currently nicked. */
    public String getNickname()              { return nickname; }
    /** Non-null only when status == ONLINE. */
    public Player getOnlinePlayer()          { return onlinePlayer; }
    public OfflinePlayer getOfflinePlayer()  { return offlinePlayer; }
    public Status getStatus()                { return status; }

    public boolean isFound()   { return status != Status.NOT_FOUND; }
    public boolean isOnline()  { return status == Status.ONLINE; }
    public boolean isNicked()  { return nickname != null; }
}
