package com.sryel.bharatcore.utils;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.command.CommandSender;

public class CC {
    private static final MiniMessage MM = MiniMessage.miniMessage();
    private static com.sryel.bharatcore.manager.ThemeManager themeManager;
    private static final LegacyComponentSerializer AMPERSAND = LegacyComponentSerializer.builder()
            .character('&')
            .hexColors()
            .extractUrls()
            .build();
    
    public static void setThemeManager(com.sryel.bharatcore.manager.ThemeManager manager) {
        themeManager = manager;
    }
    
    private static final LegacyComponentSerializer SECTION = LegacyComponentSerializer.builder()
            .character('§')
            .hexColors()
            .extractUrls()
            .build();

    public static Component parse(String text) {
        if (text == null) return Component.empty();
        return MM.deserialize(text);
    }
    
    public static Component parseLegacy(String text) {
        if (text == null) return Component.empty();
        if (text.contains("§")) return SECTION.deserialize(text);
        return AMPERSAND.deserialize(text);
    }
    
    /**
     * Converts legacy & and § codes into MiniMessage tags without escaping existing tags.
     */
    public static String translate(String text) {
        if (text == null || text.isEmpty()) return "";

        if (themeManager != null) {
            text = themeManager.applyTheme(text);
        } else {
            text = text.replace("<primary>", "<gold>")
                       .replace("<secondary>", "<yellow>")
                       .replace("<success>", "<green>")
                       .replace("<error>", "<red>")
                       .replace("<warning>", "<yellow>")
                       .replace("<neutral>", "<gray>")
                       .replace("<highlight>", "<white>");
        }

        // 1. Handle Bungee/Spigot style hex: &x&r&r&g&g&b&b -> <#rrggbb>
        java.util.regex.Matcher bungeeHexMatcher = java.util.regex.Pattern.compile("(?i)[&§]x[&§]([A-Fa-f0-9])[&§]([A-Fa-f0-9])[&§]([A-Fa-f0-9])[&§]([A-Fa-f0-9])[&§]([A-Fa-f0-9])[&§]([A-Fa-f0-9])").matcher(text);
        StringBuilder sb1 = new StringBuilder();
        while (bungeeHexMatcher.find()) {
            bungeeHexMatcher.appendReplacement(sb1, "<#$1$2$3$4$5$6>");
        }
        bungeeHexMatcher.appendTail(sb1);
        text = sb1.toString();

        // 2. Handle standard legacy hex: &#RRGGBB -> <#RRGGBB>
        java.util.regex.Matcher hexMatcher = java.util.regex.Pattern.compile("(?i)[&§]#([A-Fa-f0-9]{6})").matcher(text);
        StringBuilder sb2 = new StringBuilder();
        while (hexMatcher.find()) {
            hexMatcher.appendReplacement(sb2, "<#$1>");
        }
        hexMatcher.appendTail(sb2);
        text = sb2.toString();

        // 3. Handle common MiniMessage hex typo: <##RRGGBB> -> <#RRGGBB>
        text = text.replaceAll("(?i)<##([A-Fa-f0-9]{6})>", "<#$1>");

        // 3. Map standard legacy codes to MiniMessage tags
        String[] legacy = {"&0", "&1", "&2", "&3", "&4", "&5", "&6", "&7", "&8", "&9", "&a", "&b", "&c", "&d", "&e", "&f", "&l", "&m", "&n", "&o", "&k", "&r",
                           "§0", "§1", "§2", "§3", "§4", "§5", "§6", "§7", "§8", "§9", "§a", "§b", "§c", "§d", "§e", "§f", "§l", "§m", "§n", "§o", "§k", "§r"};
        String[] mm = {"<black>", "<dark_blue>", "<dark_green>", "<dark_aqua>", "<dark_red>", "<dark_purple>", "<gold>", "<gray>", "<dark_gray>", "<blue>", "<green>", "<aqua>", "<red>", "<light_purple>", "<yellow>", "<white>", "<bold>", "<strikethrough>", "<underlined>", "<italic>", "<obfuscated>", "<reset>",
                       "<black>", "<dark_blue>", "<dark_green>", "<dark_aqua>", "<dark_red>", "<dark_purple>", "<gold>", "<gray>", "<dark_gray>", "<blue>", "<green>", "<aqua>", "<red>", "<light_purple>", "<yellow>", "<white>", "<bold>", "<strikethrough>", "<underlined>", "<italic>", "<obfuscated>", "<reset>"};

        for (int i = 0; i < legacy.length; i++) {
            text = text.replace(legacy[i], mm[i]);
            text = text.replace(legacy[i].toUpperCase(), mm[i]);
        }

        return text;
    }

    /**
     * Parses a string that may contain BOTH legacy codes (&7) and MiniMessage tags (<bold>).
     * Automatically applies PlaceholderAPI if the player is provided.
     */
    public static Component parseMixed(org.bukkit.entity.Player player, String text) {
        if (text == null || text.isEmpty()) return Component.empty();
        
        if (player != null && org.bukkit.Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            text = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(player, text);
        }
        
        return parseMixed(text);
    }

    /**
     * Parses a string that may contain BOTH legacy codes (&7) and MiniMessage tags (<bold>).
     */
    public static Component parseMixed(String text) {
        if (text == null || text.isEmpty()) return Component.empty();
        
        if (themeManager != null) {
            text = themeManager.applyTheme(text);
        }
        
        // First convert to MiniMessage format
        String processed = translate(text);
        
        // Then deserialize. Default MiniMessage instance handles everything.
        try {
            return MM.deserialize(processed);
        } catch (Exception e) {
            // Fallback to legacy if MM fails
            return LegacyComponentSerializer.legacyAmpersand().deserialize(text);
        }
    }
    
    public static Component parseMM(String text) {
        if (text == null || text.isEmpty()) return Component.empty();
        return MM.deserialize(text);
    }

    public static String toLegacy(Component component) {
        if (component == null) return "";
        return SECTION.serialize(component);
    }

    /**
     * Converts any string (with theme tags, MiniMessage, or legacy codes)
     * into a legacy section (§) formatted string suitable for Bedrock/Cumulus forms.
     */
    public static String toBedrock(String text) {
        if (text == null || text.isEmpty()) return "";
        return toLegacy(parseMixed(text));
    }

    public static java.util.List<Component> parseMMLines(java.util.List<String> lines) {
        java.util.List<Component> out = new java.util.ArrayList<>();
        if (lines == null) return out;
        for (String s : lines) out.add(parseMixed(s));
        return out;
    }

    public static void send(CommandSender sender, String text) {
        if (text == null || text.isEmpty()) return;
        
        if (sender instanceof org.bukkit.entity.Player player && org.bukkit.Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            text = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(player, text);
        }
        
        Component comp = parseMixed(text);
        sender.sendMessage(comp);
    }

    public static void broadcast(String text) {
        if (text == null || text.isEmpty()) return;
        Component comp = parseMixed(text);
        org.bukkit.Bukkit.broadcast(comp);
    }
    
    public static void sendActionBar(org.bukkit.entity.Player player, String text) {
        if (text == null || text.isEmpty()) return;
        
        if (org.bukkit.Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            text = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(player, text);
        }
        
        Component comp = parseMixed(text);

        String serverName = org.bukkit.Bukkit.getServer().getName();
        if (serverName.equalsIgnoreCase("CraftBukkit") || serverName.equalsIgnoreCase("Spigot")) {
            // Spigot doesn't have a native sendActionBar(Component) or even (String) in older versions
            // but modern Spigot has player.spigot().sendMessage(ChatMessageType.ACTION_BAR, ...)
            player.sendActionBar(toLegacy(comp));
        } else {
            player.sendActionBar(comp);
        }
    }

    /**
     * Strips ALL formatting (Legacy, Hex, MiniMessage) from a string.
     */
    public static String stripAll(String text) {
        if (text == null) return "";
        
        // 1. Resolve semantic theme tags first so they don't leak raw names if stripped or parsed
        if (themeManager != null) {
            text = themeManager.applyTheme(text);
        } else {
            text = text.replace("<primary>", "")
                       .replace("<secondary>", "")
                       .replace("<success>", "")
                       .replace("<error>", "")
                       .replace("<warning>", "")
                       .replace("<neutral>", "")
                       .replace("<highlight>", "");
        }

        // 2. Strip MiniMessage tags
        String plain = text.replaceAll("<[^>]*>", "");
        
        // 3. Strip Legacy codes (&7, §c) and Bungee Hex
        plain = plain.replaceAll("(?i)[&§][0-9a-fk-orx]", "");
        plain = plain.replaceAll("(?i)[&§]#[A-Fa-f0-9]{6}", "");
        
        return plain;
    }

    /**
     * Safely gets a Sound, avoiding 1.21 deprecation warnings for Sound.valueOf()
     * and supporting modern NamespacedKey registries.
     */
    @SuppressWarnings({"removal", "deprecation"})
    public static org.bukkit.Sound getSound(String soundStr, org.bukkit.Sound fallback) {
        if (soundStr == null || soundStr.isEmpty()) return fallback;
        try {
            // Modern Paper 1.21+ approach
            org.bukkit.NamespacedKey key = org.bukkit.NamespacedKey.minecraft(soundStr.toLowerCase().replace(".", "_"));
            org.bukkit.Sound sound = org.bukkit.Registry.SOUNDS.get(key);
            if (sound != null) return sound;
        } catch (Throwable t) {
            // Ignored, might not be on 1.21+
        }
        
        try {
            // Legacy approach
            return org.bukkit.Sound.valueOf(soundStr.toUpperCase());
        } catch (Exception e) {
            return fallback;
        }
    }
}
