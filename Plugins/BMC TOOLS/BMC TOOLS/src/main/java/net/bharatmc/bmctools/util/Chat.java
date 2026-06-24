package net.bharatmc.bmctools.util;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.ChatColor;

public final class Chat {
    private Chat() {
    }

    public static String color(String text) {
        return ChatColor.translateAlternateColorCodes('&', text == null ? "" : text);
    }

    public static List<String> color(List<String> lines) {
        List<String> colored = new ArrayList<String>();
        if (lines == null) {
            return colored;
        }
        for (String line : lines) {
            colored.add(color(line));
        }
        return colored;
    }
}
