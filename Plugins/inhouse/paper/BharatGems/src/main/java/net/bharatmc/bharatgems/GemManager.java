package net.bharatmc.bharatgems;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.potion.PotionEffectType;

import java.util.*;
import java.util.logging.Level;

/**
 * Manages configuration, gem settings, GUI definitions, and localized messages.
 */
public class GemManager {

    private final BharatGems plugin;
    private final Map<GemType, GemConfig> gemConfigs = new EnumMap<>(GemType.class);

    private int refreshIntervalTicks = 20;

    // GUI settings
    private String guiTitle = "&#FFD700BharatGems Preview";
    private int guiSize = 27;
    private boolean guiFillEmptySlots = true;
    private Material guiFillerMaterial = Material.GRAY_STAINED_GLASS_PANE;
    private String guiFillerName = " ";

    private boolean infoBookEnabled = true;
    private int infoBookSlot = 22;
    private Material infoBookMaterial = Material.BOOK;
    private String infoBookName = "&#FFD700About BharatGems";
    private List<String> infoBookLore = new ArrayList<>();

    private boolean closeButtonEnabled = true;
    private int closeButtonSlot = 26;
    private Material closeButtonMaterial = Material.BARRIER;
    private String closeButtonName = "&#FF4C4C&lClose Menu";
    private List<String> closeButtonLore = new ArrayList<>();

    private final Map<String, String> messages = new HashMap<>();

    public GemManager(BharatGems plugin) {
        this.plugin = plugin;
    }

    /**
     * Loads and validates all configurations from config.yml.
     */
    public void loadConfig() {
        plugin.reloadConfig();
        FileConfiguration config = plugin.getConfig();

        gemConfigs.clear();
        messages.clear();

        this.refreshIntervalTicks = Math.max(5, config.getInt("effect-refresh-interval-ticks", 20));

        // Load gem configurations
        ConfigurationSection gemsSection = config.getConfigurationSection("gems");
        for (GemType type : GemType.values()) {
            ConfigurationSection sec = gemsSection != null ? gemsSection.getConfigurationSection(type.getId()) : null;
            if (sec == null) {
                plugin.getLogger().warning("Configuration for gem '" + type.getId() + "' is missing! Falling back to built-in defaults.");
                gemConfigs.put(type, createDefaultConfig(type));
                continue;
            }

            boolean enabled = sec.getBoolean("enabled", true);
            String displayName = sec.getString("display-name", "&#FFD700" + type.getGemBaseName() + " Gem");
            
            Material material = parseMaterial(sec.getString("material", "AMETHYST_SHARD"), Material.AMETHYST_SHARD);
            int customModelData = sec.getInt("custom-model-data", type.getDefaultCustomModelData());
            
            PotionEffectType effectType = parsePotionEffectType(sec.getString("potion-effect"), type.getDefaultPotionEffectType());
            int amplifier = Math.max(0, sec.getInt("amplifier", type.getDefaultAmplifier()));
            int durationTicks = Math.max(20, sec.getInt("duration-ticks", 60));
            boolean particles = sec.getBoolean("particles", false);
            boolean icon = sec.getBoolean("icon", false);
            boolean enchantmentGlint = sec.getBoolean("enchantment-glint", true);
            int guiSlot = sec.getInt("gui-slot", type.getDefaultGuiSlot());

            List<String> lore = sec.getStringList("lore");
            if (lore.isEmpty()) {
                lore = createDefaultLore(type);
            }

            GemConfig gemConfig = new GemConfig(
                    type, enabled, displayName, material, customModelData,
                    effectType, amplifier, durationTicks, particles, icon,
                    enchantmentGlint, guiSlot, lore
            );
            gemConfigs.put(type, gemConfig);
        }

        // Load GUI settings
        ConfigurationSection guiSection = config.getConfigurationSection("gui");
        if (guiSection != null) {
            this.guiTitle = guiSection.getString("title", "&#FFD700BharatGems Preview");
            int rawSize = guiSection.getInt("size", 27);
            this.guiSize = (rawSize > 0 && rawSize <= 54 && rawSize % 9 == 0) ? rawSize : 27;
            this.guiFillEmptySlots = guiSection.getBoolean("fill-empty-slots", true);
            this.guiFillerMaterial = parseMaterial(guiSection.getString("filler-material", "GRAY_STAINED_GLASS_PANE"), Material.GRAY_STAINED_GLASS_PANE);
            this.guiFillerName = guiSection.getString("filler-name", " ");

            ConfigurationSection bookSection = guiSection.getConfigurationSection("info-book");
            if (bookSection != null) {
                this.infoBookEnabled = bookSection.getBoolean("enabled", true);
                this.infoBookSlot = bookSection.getInt("slot", 22);
                this.infoBookMaterial = parseMaterial(bookSection.getString("material", "BOOK"), Material.BOOK);
                this.infoBookName = bookSection.getString("display-name", "&#FFD700About BharatGems");
                this.infoBookLore = bookSection.getStringList("lore");
            }

            ConfigurationSection closeSection = guiSection.getConfigurationSection("close-button");
            if (closeSection != null) {
                this.closeButtonEnabled = closeSection.getBoolean("enabled", true);
                this.closeButtonSlot = closeSection.getInt("slot", 26);
                this.closeButtonMaterial = parseMaterial(closeSection.getString("material", "BARRIER"), Material.BARRIER);
                this.closeButtonName = closeSection.getString("display-name", "&#FF4C4C&lClose Menu");
                this.closeButtonLore = closeSection.getStringList("lore");
            }
        }

        // Load messages
        ConfigurationSection msgSection = config.getConfigurationSection("messages");
        if (msgSection != null) {
            for (String key : msgSection.getKeys(false)) {
                messages.put(key, msgSection.getString(key, ""));
            }
        }
    }

    private GemConfig createDefaultConfig(GemType type) {
        return new GemConfig(
                type,
                true,
                "&#FFD700" + type.getGemBaseName() + " Gem",
                Material.AMETHYST_SHARD,
                type.getDefaultCustomModelData(),
                type.getDefaultPotionEffectType(),
                type.getDefaultAmplifier(),
                60,
                false,
                false,
                true,
                type.getDefaultGuiSlot(),
                createDefaultLore(type)
        );
    }

    public static List<String> createDefaultLore(GemType type) {
        List<String> list = new ArrayList<>();
        list.add("&#808080GEM");
        list.add("");
        list.add("&#FFA500| &#FFFFFF" + type.getDefaultEffectDescription());
        list.add("&#FFA500| &#FFFFFFwhen offhanded.");
        list.add("");
        list.add("&#FFA500| &#FFFFFFPurchase Keys from:");
        list.add("&#FFA500\"» &#FFD700PLAY.BHARATMC.NET");
        return list;
    }

    private Material parseMaterial(String name, Material fallback) {
        if (name == null || name.trim().isEmpty()) {
            return fallback;
        }
        Material mat = Material.matchMaterial(name.trim().toUpperCase());
        if (mat == null) {
            plugin.getLogger().log(Level.WARNING, "Invalid material '{0}', falling back to {1}", new Object[]{name, fallback.name()});
            return fallback;
        }
        return mat;
    }

    @SuppressWarnings("deprecation")
    private PotionEffectType parsePotionEffectType(String name, PotionEffectType fallback) {
        if (name == null || name.trim().isEmpty()) {
            return fallback;
        }
        String clean = name.trim().toLowerCase();
        
        // Handle common aliases
        if (clean.equals("strength") || clean.equals("increase_damage")) {
            return PotionEffectType.STRENGTH;
        }
        if (clean.equals("speed") || clean.equals("swiftness")) {
            return PotionEffectType.SPEED;
        }
        if (clean.equals("fire_resistance") || clean.equals("fire_res")) {
            return PotionEffectType.FIRE_RESISTANCE;
        }
        if (clean.equals("regeneration") || clean.equals("regen")) {
            return PotionEffectType.REGENERATION;
        }

        // Try Paper registry first (1.21+)
        try {
            PotionEffectType type = Registry.POTION_EFFECT_TYPE.get(NamespacedKey.minecraft(clean));
            if (type != null) {
                return type;
            }
        } catch (Throwable ignored) {
        }

        // Try legacy Bukkit lookup
        PotionEffectType legacy = PotionEffectType.getByName(clean.toUpperCase());
        if (legacy != null) {
            return legacy;
        }

        plugin.getLogger().log(Level.WARNING, "Invalid potion effect type '{0}', falling back to {1}", new Object[]{name, fallback.getName()});
        return fallback;
    }

    public GemConfig getGemConfig(GemType type) {
        return gemConfigs.get(type);
    }

    public int getRefreshIntervalTicks() {
        return refreshIntervalTicks;
    }

    public String getGuiTitle() {
        return guiTitle;
    }

    public int getGuiSize() {
        return guiSize;
    }

    public boolean isGuiFillEmptySlots() {
        return guiFillEmptySlots;
    }

    public Material getGuiFillerMaterial() {
        return guiFillerMaterial;
    }

    public String getGuiFillerName() {
        return guiFillerName;
    }

    public boolean isInfoBookEnabled() {
        return infoBookEnabled;
    }

    public int getInfoBookSlot() {
        return infoBookSlot;
    }

    public Material getInfoBookMaterial() {
        return infoBookMaterial;
    }

    public String getInfoBookName() {
        return infoBookName;
    }

    public List<String> getInfoBookLore() {
        return infoBookLore;
    }

    public boolean isCloseButtonEnabled() {
        return closeButtonEnabled;
    }

    public int getCloseButtonSlot() {
        return closeButtonSlot;
    }

    public Material getCloseButtonMaterial() {
        return closeButtonMaterial;
    }

    public String getCloseButtonName() {
        return closeButtonName;
    }

    public List<String> getCloseButtonLore() {
        return closeButtonLore;
    }

    /**
     * Retrieves a colored message with prefix and placeholder replacements.
     */
    public String getMessage(String key, String... placeholders) {
        String prefix = messages.getOrDefault("prefix", "&#FFA500[&#FFD700BharatGems&#FFA500] &r");
        String template = messages.getOrDefault(key, key);
        for (int i = 0; i < placeholders.length - 1; i += 2) {
            template = template.replace(placeholders[i], placeholders[i + 1]);
        }
        return ColorUtil.colorize(prefix + template);
    }

    /**
     * Immutable data record representing a single gem's configuration.
     */
    public static class GemConfig {
        private final GemType type;
        private final boolean enabled;
        private final String displayName;
        private final Material material;
        private final int customModelData;
        private final PotionEffectType potionEffectType;
        private final int amplifier;
        private final int durationTicks;
        private final boolean particles;
        private final boolean icon;
        private final boolean enchantmentGlint;
        private final int guiSlot;
        private final List<String> lore;

        public GemConfig(GemType type, boolean enabled, String displayName, Material material,
                         int customModelData, PotionEffectType potionEffectType, int amplifier,
                         int durationTicks, boolean particles, boolean icon,
                         boolean enchantmentGlint, int guiSlot, List<String> lore) {
            this.type = type;
            this.enabled = enabled;
            this.displayName = displayName;
            this.material = material;
            this.customModelData = customModelData;
            this.potionEffectType = potionEffectType;
            this.amplifier = amplifier;
            this.durationTicks = durationTicks;
            this.particles = particles;
            this.icon = icon;
            this.enchantmentGlint = enchantmentGlint;
            this.guiSlot = guiSlot;
            this.lore = Collections.unmodifiableList(new ArrayList<>(lore));
        }

        public GemType getType() {
            return type;
        }

        public boolean isEnabled() {
            return enabled;
        }

        public String getDisplayName() {
            return displayName;
        }

        public Material getMaterial() {
            return material;
        }

        public int getCustomModelData() {
            return customModelData;
        }

        public PotionEffectType getPotionEffectType() {
            return potionEffectType;
        }

        public int getAmplifier() {
            return amplifier;
        }

        public int getDurationTicks() {
            return durationTicks;
        }

        public boolean isParticles() {
            return particles;
        }

        public boolean isIcon() {
            return icon;
        }

        public boolean isEnchantmentGlint() {
            return enchantmentGlint;
        }

        public int getGuiSlot() {
            return guiSlot;
        }

        public List<String> getLore() {
            return lore;
        }
    }
}
