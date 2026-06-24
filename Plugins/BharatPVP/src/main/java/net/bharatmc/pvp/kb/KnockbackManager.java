package net.bharatmc.pvp.kb;

import net.bharatmc.pvp.BharatPVP;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

import java.util.HashMap;
import java.util.Map;

public class KnockbackManager {

    private final BharatPVP plugin;
    private final Map<String, KBProfile> profiles = new HashMap<>();

    public KnockbackManager(BharatPVP plugin) {
        this.plugin = plugin;
        loadDefaults();
    }

    private void loadDefaults() {
        profiles.put("default", new KBProfile("default", 0.40, 0.40, 0.18, 0.36, 0.1, 1.0));
        profiles.put("sumo",    new KBProfile("sumo",    0.48, 0.48, 0.15, 0.30, 0.1, 1.0));
        profiles.put("boxing",  new KBProfile("boxing",  0.32, 0.32, 0.14, 0.28, 0.1, 1.0));
    }

    public void applyKnockback(Player victim, Player attacker) {
        String mode = "default";
        net.bharatmc.pvp.arena.CombatManager.DuelMatch match = plugin.getCombatManager().getMatch(victim);
        if (match != null) {
            mode = match.mode.toLowerCase();
        }

        KBProfile profile = profiles.getOrDefault(mode, profiles.get("default"));

        Vector direction = victim.getLocation().toVector()
                .subtract(attacker.getLocation().toVector());

        // BUG-09: guard against zero-length vector (players overlapping) to prevent NaN teleport
        if (direction.lengthSquared() < 1e-6) {
            // Use attacker's facing direction as fallback
            direction = attacker.getLocation().getDirection().setY(0);
        }
        direction = direction.normalize().setY(0); // keep only horizontal component

        double horizontal = profile.horizontal;
        // BUG-08: additive Y so falling/jumping momentum is respected — not a flat override
        double yBoost = profile.vertical;

        Vector velocity = direction.multiply(horizontal);
        velocity.setY(Math.min(victim.getVelocity().getY() + yBoost, profile.vertLimit));

        victim.setVelocity(velocity);
    }

    public record KBProfile(
        String name,
        double horizontal,
        double horizLimit,
        double vertical,
        double vertLimit,
        double friction,
        double gravity
    ) {}
}
