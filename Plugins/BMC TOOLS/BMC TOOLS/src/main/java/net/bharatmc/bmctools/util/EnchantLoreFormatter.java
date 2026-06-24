package net.bharatmc.bmctools.util;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;

public final class EnchantLoreFormatter {
    private static final Map<String, String> PRETTY_NAMES = new LinkedHashMap<String, String>();

    static {
        PRETTY_NAMES.put("DIG_SPEED", "Efficiency");
        PRETTY_NAMES.put("LOOT_BONUS_BLOCKS", "Fortune");
        PRETTY_NAMES.put("DURABILITY", "Unbreaking");
        PRETTY_NAMES.put("DAMAGE_ALL", "Sharpness");
        PRETTY_NAMES.put("MENDING", "Mending");
    }

    private EnchantLoreFormatter() {
    }

    public static List<String> format(Map<Enchantment, Integer> enchants, String lineFormat) {
        List<String> lines = new ArrayList<String>();
        for (Map.Entry<Enchantment, Integer> entry : enchants.entrySet()) {
            lines.add(Chat.color(lineFormat
                    .replace("%enchant%", prettyName(entry.getKey()))
                    .replace("%level%", toRoman(entry.getValue()))
                    .replace("%raw_level%", String.valueOf(entry.getValue()))));
        }
        return lines;
    }

    public static String prettyName(Enchantment enchantment) {
        String raw = enchantment.getName();
        if (PRETTY_NAMES.containsKey(raw)) {
            return PRETTY_NAMES.get(raw);
        }
        NamespacedKey key = enchantment.getKey();
        return titleCase(key == null ? raw : key.getKey());
    }

    public static String titleCase(String raw) {
        String cleaned = raw == null ? "" : raw.toLowerCase(Locale.ROOT).replace('_', ' ').replace('-', ' ');
        StringBuilder builder = new StringBuilder();
        boolean upper = true;
        for (int i = 0; i < cleaned.length(); i++) {
            char c = cleaned.charAt(i);
            if (Character.isWhitespace(c)) {
                upper = true;
                builder.append(c);
            } else if (upper) {
                builder.append(Character.toUpperCase(c));
                upper = false;
            } else {
                builder.append(c);
            }
        }
        return builder.toString().trim();
    }

    public static String toRoman(int number) {
        if (number <= 0) {
            return String.valueOf(number);
        }
        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        StringBuilder builder = new StringBuilder();
        int remaining = number;
        for (int i = 0; i < values.length; i++) {
            while (remaining >= values[i]) {
                builder.append(symbols[i]);
                remaining -= values[i];
            }
        }
        return builder.toString();
    }
}
