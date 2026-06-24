package net.bharatmc.pvp.arena;

import net.bharatmc.pvp.BharatPVP;
import org.bukkit.entity.Player;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

public class CombatTagManager {

    private final BharatPVP plugin;
    private final Map<UUID, Long> taggedPlayers = new ConcurrentHashMap<>();
    private final Map<UUID, UUID> taggers = new ConcurrentHashMap<>();
    private static final long TAG_DURATION_MS = 15000; // 15 seconds

    public CombatTagManager(BharatPVP plugin) {
        this.plugin = plugin;
    }

    public void tag(Player player, Player tagger) {
        taggedPlayers.put(player.getUniqueId(), System.currentTimeMillis() + TAG_DURATION_MS);
        if (tagger != null) {
            taggers.put(player.getUniqueId(), tagger.getUniqueId());
        }
    }

    public boolean isTagged(Player player) {
        Long expiry = taggedPlayers.get(player.getUniqueId());
        if (expiry == null) return false;
        if (System.currentTimeMillis() > expiry) {
            taggedPlayers.remove(player.getUniqueId());
            return false;
        }
        return true;
    }

    public long getRemainingTime(Player player) {
        Long expiry = taggedPlayers.get(player.getUniqueId());
        if (expiry == null) return 0;
        return Math.max(0, expiry - System.currentTimeMillis());
    }

    public void removeTag(Player player) {
        taggedPlayers.remove(player.getUniqueId());
        taggers.remove(player.getUniqueId());
    }

    public UUID getTagger(Player player) {
        if (!isTagged(player)) return null;
        return taggers.get(player.getUniqueId());
    }
}
