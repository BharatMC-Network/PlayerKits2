/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.plugin.Plugin
 */
package com.jakub.jpremium;

import com.jakub.jpremium.a;
import com.jakub.jpremium.d;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

public class c {
    public static void a(Plugin plugin, a a2) {
        if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            new d(plugin, a2).register();
        }
    }
}

