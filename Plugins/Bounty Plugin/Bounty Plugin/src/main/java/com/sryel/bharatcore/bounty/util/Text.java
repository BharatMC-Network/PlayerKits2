package com.sryel.bharatcore.bounty.util;

import org.bukkit.ChatColor;

import java.text.DecimalFormat;
import java.util.Map;

public final class Text {
    private static final DecimalFormat MONEY = new DecimalFormat("#,##0.##");

    private Text() {
    }

    public static String color(String input) {
        return ChatColor.translateAlternateColorCodes('&', input == null ? "" : input);
    }

    public static String strip(String input) {
        return ChatColor.stripColor(color(input));
    }

    public static String money(double amount) {
        return "$" + MONEY.format(amount);
    }

    public static String placeholders(String input, Map<String, String> replacements) {
        String output = input;
        for (Map.Entry<String, String> entry : replacements.entrySet()) {
            output = output.replace(entry.getKey(), entry.getValue());
        }
        return output;
    }
}
