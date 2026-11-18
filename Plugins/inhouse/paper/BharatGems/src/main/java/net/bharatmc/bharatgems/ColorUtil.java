package net.bharatmc.bharatgems;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.ChatColor;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Utility for parsing hex colors (&#RRGGBB) and legacy color codes (&a-&f, &0-&9, &k-&o, &r)
 * into colored Strings and Adventure Components without default italics.
 */
public final class ColorUtil {

    private static final Pattern HEX_PATTERN = Pattern.compile("&#([A-Fa-f0-9]{6})");

    private ColorUtil() {
    }

    /**
     * Translates hex codes (&#RRGGBB) and standard alternate color codes (&) to Minecraft section formatting.
     *
     * @param message input raw string
     * @return formatted colored string
     */
    public static String colorize(String message) {
        if (message == null) {
            return "";
        }
        Matcher matcher = HEX_PATTERN.matcher(message);
        StringBuilder buffer = new StringBuilder();
        while (matcher.find()) {
            String hex = matcher.group(1);
            StringBuilder replacement = new StringBuilder("§x");
            for (char c : hex.toCharArray()) {
                replacement.append('§').append(c);
            }
            matcher.appendReplacement(buffer, replacement.toString());
        }
        matcher.appendTail(buffer);
        return ChatColor.translateAlternateColorCodes('&', buffer.toString());
    }

    /**
     * Converts a string with hex and legacy color codes into an Adventure Component with italics disabled by default.
     *
     * @param message input raw string
     * @return non-italicized Adventure Component
     */
    public static Component toComponent(String message) {
        if (message == null || message.isEmpty()) {
            return Component.empty().decoration(TextDecoration.ITALIC, false);
        }
        String colorized = colorize(message);
        return LegacyComponentSerializer.legacySection()
                .deserialize(colorized)
                .decoration(TextDecoration.ITALIC, false);
    }

    /**
     * Converts a list of raw string lines into a list of Adventure Components.
     *
     * @param lines raw lore lines
     * @return list of Adventure Components
     */
    public static List<Component> toComponentList(List<String> lines) {
        List<Component> components = new ArrayList<>();
        if (lines == null) {
            return components;
        }
        for (String line : lines) {
            components.add(toComponent(line));
        }
        return components;
    }

    /**
     * Converts a list of raw strings into a list of legacy colorized strings.
     *
     * @param lines raw string lines
     * @return list of colorized strings
     */
    public static List<String> colorizeList(List<String> lines) {
        List<String> result = new ArrayList<>();
        if (lines == null) {
            return result;
        }
        for (String line : lines) {
            result.add(colorize(line));
        }
        return result;
    }
}
