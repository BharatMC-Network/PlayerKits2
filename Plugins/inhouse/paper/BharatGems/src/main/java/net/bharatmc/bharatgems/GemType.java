package net.bharatmc.bharatgems;

import org.bukkit.potion.PotionEffectType;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Enumeration representing the exactly four supported BharatGems.
 * Internal IDs are strictly:
 * - speed
 * - strength
 * - fire_res
 * - regeneration
 */
public enum GemType {
    SPEED("speed", "Speed", "Gives Speed II", PotionEffectType.SPEED, 1, 10001, 10),
    STRENGTH("strength", "Strength", "Gives Strength II", PotionEffectType.STRENGTH, 1, 10002, 12),
    FIRE_RES("fire_res", "Fire Resistance", "Gives Fire Resistance I", PotionEffectType.FIRE_RESISTANCE, 0, 10003, 14),
    REGENERATION("regeneration", "Regeneration", "Gives Regeneration II", PotionEffectType.REGENERATION, 1, 10004, 16);

    private final String id;
    private final String gemBaseName;
    private final String defaultEffectDescription;
    private final PotionEffectType defaultPotionEffectType;
    private final int defaultAmplifier;
    private final int defaultCustomModelData;
    private final int defaultGuiSlot;

    private static final Map<String, GemType> BY_ID;

    static {
        Map<String, GemType> map = new HashMap<>();
        for (GemType type : values()) {
            map.put(type.id.toLowerCase(), type);
            // Also accept alternative formats like fire_resistance or fireres for flexibility
            if (type == FIRE_RES) {
                map.put("fire_resistance", type);
                map.put("fireresistance", type);
                map.put("fireres", type);
            }
        }
        BY_ID = Collections.unmodifiableMap(map);
    }

    GemType(String id, String gemBaseName, String defaultEffectDescription,
            PotionEffectType defaultPotionEffectType, int defaultAmplifier,
            int defaultCustomModelData, int defaultGuiSlot) {
        this.id = id;
        this.gemBaseName = gemBaseName;
        this.defaultEffectDescription = defaultEffectDescription;
        this.defaultPotionEffectType = defaultPotionEffectType;
        this.defaultAmplifier = defaultAmplifier;
        this.defaultCustomModelData = defaultCustomModelData;
        this.defaultGuiSlot = defaultGuiSlot;
    }

    public String getId() {
        return id;
    }

    public String getGemBaseName() {
        return gemBaseName;
    }

    public String getDefaultEffectDescription() {
        return defaultEffectDescription;
    }

    public PotionEffectType getDefaultPotionEffectType() {
        return defaultPotionEffectType;
    }

    public int getDefaultAmplifier() {
        return defaultAmplifier;
    }

    public int getDefaultCustomModelData() {
        return defaultCustomModelData;
    }

    public int getDefaultGuiSlot() {
        return defaultGuiSlot;
    }

    /**
     * Looks up a GemType by its internal ID (case-insensitive).
     *
     * @param id internal ID string
     * @return matching GemType or null if not found
     */
    public static GemType fromId(String id) {
        if (id == null) {
            return null;
        }
        return BY_ID.get(id.toLowerCase().trim());
    }
}
