package net.bharatmc.pvp.ranking;

import java.util.UUID;
import java.util.Map;
import java.util.HashMap;

public class PlayerProfile {
    
    private final UUID uuid;
    private String playstyle;
    private final Map<String, ModeStats> modeStats;
    private final Map<String, String> customLayouts;
    private final Map<String, String> armorTrims;
    private final Map<String, String> cosmetics;
    private final Map<String, Boolean> settings;

    public static class ModeStats {
        public int elo = 800;
        public int tier = 0; // 0 = UNRANKED (not yet placed). 1=HT1 … 10=LT5
        public int matches = 0;
        public int wins = 0;
        public int kills = 0;
        public int deaths = 0;
    }

    // ── Tier Computation ─────────────────────────────────────────────────────

    /**
     * Derives a tier (1–10) from a raw ELO value.
     * <pre>
     *  ≥ 2500 → 1  (HT1)
     *  ≥ 2000 → 2  (LT1)
     *  ≥ 1700 → 3  (HT2)
     *  ≥ 1400 → 4  (LT2)
     *  ≥ 1200 → 5  (HT3)
     *  ≥ 1050 → 6  (LT3)
     *  ≥  960 → 7  (HT4)
     *  ≥  900 → 8  (LT4)
     *  ≥  850 → 9  (HT5)
     *  < 850  → 10 (LT5)
     * </pre>
     */
    public static int computeTier(int elo) {
        if (elo >= 2500) return 1;
        if (elo >= 2000) return 2;
        if (elo >= 1700) return 3;
        if (elo >= 1400) return 4;
        if (elo >= 1200) return 5;
        if (elo >= 1050) return 6;
        if (elo >=  960) return 7;
        if (elo >=  900) return 8;
        if (elo >=  850) return 9;
        return 10;
    }

    public static int getBaselineElo(int tier) {
        return switch (tier) {
            case 1 -> 2500;
            case 2 -> 2000;
            case 3 -> 1700;
            case 4 -> 1400;
            case 5 -> 1200;
            case 6 -> 1050;
            case 7 -> 960;
            case 8 -> 900;
            case 9 -> 850;
            case 10 -> 800;
            default -> 800;
        };
    }

    public int getElo() { return getStats("global").elo; }
    public int getKills() { return getStats("global").kills; }
    public int getDeaths() { return getStats("global").deaths; }
    public int getTier() { return getStats("global").tier; }
    
    public int getElo(String mode) { return getStats(mode).elo; }
    
    /** Returns total ranked matches played in the global mode. */
    public int getPlacementMatchesPlayed() {
        return getStats("global").matches;
    }

    public void setStats(String mode, ModeStats stats) {
        modeStats.put(mode, stats);
    }

    public void setPlaystyle(String playstyle) {
        this.playstyle = playstyle;
    }

    public PlayerProfile(UUID uuid) {
        this.uuid = uuid;
        this.playstyle = "NONE";
        this.modeStats = new HashMap<>();
        this.customLayouts = new HashMap<>();
        this.armorTrims = new HashMap<>();
        this.cosmetics = new HashMap<>();
        this.settings = new HashMap<>();
        setupDefaultSettings();
    }

    private void setupDefaultSettings() {
        this.settings.put("SCOREBOARD", true);
        this.settings.put("PRIVATE_MESSAGES", true);
        this.settings.put("DUEL_REQUESTS", true);
        this.settings.put("SOUNDS", true);
    }

    public int getGlobalElo() { return getStats("global").elo; }
    public int getGlobalWins() { return getStats("global").wins; }
    public int getGlobalLosses() { return getStats("global").matches - getStats("global").wins; }

    public ModeStats getStats(String mode) {
        return modeStats.computeIfAbsent(mode.toLowerCase(), k -> new ModeStats());
    }

    public String getTierName() {
        return getTierName("global");
    }

    public String getTierName(String mode) {
        int t = getStats(mode).tier;
        return switch (t) {
            case 1 -> "§b§lHT1";
            case 2 -> "§e§lLT1";
            case 3 -> "§bHT2";
            case 4 -> "§eLT2";
            case 5 -> "§3HT3";
            case 6 -> "§6LT3";
            case 7 -> "§3HT4";
            case 8 -> "§6LT4";
            case 9 -> "§9HT5";
            case 10 -> "§cLT5";
            default -> "§8UNRANKED";
        };

    }

    public Map<String, ModeStats> getModeStatsMap() {
        return modeStats;
    }

    public UUID getUuid() {
        return uuid;
    }

    public String getPlaystyle() {
        return playstyle;
    }

    public void saveCustomLayout(String mode, String base64Items) {
        this.customLayouts.put(mode.toLowerCase(), base64Items);
    }

    public String getCustomLayout(String mode) {
        return this.customLayouts.get(mode.toLowerCase());
    }

    public void setArmorTrim(String piece, String patternAndMaterial) {
        this.armorTrims.put(piece.toUpperCase(), patternAndMaterial);
    }

    public String getArmorTrim(String piece) {
        return this.armorTrims.get(piece.toUpperCase());
    }

    public boolean getSetting(String key) {
        return this.settings.getOrDefault(key.toUpperCase(), true);
    }

    public void setSetting(String key, boolean value) {
        this.settings.put(key.toUpperCase(), value);
    }

    public void setCosmetic(String type, String value) {
        this.cosmetics.put(type.toUpperCase(), value.toUpperCase());
    }

    public String getCosmetic(String type) {
        return this.cosmetics.getOrDefault(type.toUpperCase(), "NONE");
    }

    public Map<String, Boolean> getSettingsMap() { return settings; }
    public Map<String, String> getCustomLayoutsMap() { return customLayouts; }
    public Map<String, String> getArmorTrimsMap() { return armorTrims; }
    public Map<String, String> getCosmeticsMap() { return cosmetics; }
    
    private int unrankedMatches = 0;
    
    public int getUnrankedMatches() {
        return unrankedMatches;
    }
    
    public void setUnrankedMatches(int matches) {
        this.unrankedMatches = matches;
    }
    
    public void incrementUnrankedMatches() {
        this.unrankedMatches++;
    }
}
