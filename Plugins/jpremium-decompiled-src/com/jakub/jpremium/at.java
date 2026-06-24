/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.Location
 */
package com.jakub.jpremium;

import java.util.Objects;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;

public class at {
    private at() {
        throw new AssertionError();
    }

    public static int a(int n2) {
        return (n2 >= 0 && n2 <= 9 ? n2 : 0) - 1;
    }

    public static String a(String string) {
        return ChatColor.translateAlternateColorCodes((char)'&', (String)string);
    }

    public static String b(String string) {
        return string.replaceAll("[^a-zA-Z0-9 %_]", "?");
    }

    public static Location c(String string) {
        String[] stringArray = string.split("/");
        if (Objects.equals(stringArray.length, 6)) {
            double d2 = Double.parseDouble(stringArray[1]);
            double d3 = Double.parseDouble(stringArray[2]);
            double d4 = Double.parseDouble(stringArray[3]);
            float f2 = Float.parseFloat(stringArray[4]);
            float f3 = Float.parseFloat(stringArray[5]);
            return new Location(Bukkit.getWorld((String)stringArray[0]), d2, d3, d4, f2, f3);
        }
        return null;
    }
}

