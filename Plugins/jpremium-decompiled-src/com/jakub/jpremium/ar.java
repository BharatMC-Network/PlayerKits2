/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.config.Configuration
 *  net.md_5.bungee.config.ConfigurationProvider
 *  net.md_5.bungee.config.YamlConfiguration
 */
package com.jakub.jpremium;

import com.jakub.jpremium.bungee.JPremium;
import java.util.List;
import net.md_5.bungee.config.Configuration;
import net.md_5.bungee.config.ConfigurationProvider;
import net.md_5.bungee.config.YamlConfiguration;

public class ar {
    private static final ConfigurationProvider a = ConfigurationProvider.getProvider(YamlConfiguration.class);
    private final JPremium b;
    private final String c;
    private Configuration d;

    public ar(JPremium jPremium, String string) {
        this.b = jPremium;
        this.c = string;
    }

    public int a(String string) {
        return this.d.getInt(string);
    }

    public boolean b(String string) {
        return this.d.getBoolean(string);
    }

    public String c(String string) {
        return this.d.getString(string, null);
    }

    public List<String> d(String string) {
        return this.d.getStringList(string);
    }

    public <T extends Enum<T>> T a(Class<T> clazz, String string) {
        return Enum.valueOf(clazz, this.d.getString(string));
    }

    public <T extends Enum<T>> T a(Class<T> clazz, String string, T t2) {
        return Enum.valueOf(clazz, this.d.getString(string, t2.name()));
    }

    public void a() {
        this.d = a.load(this.b.b(this.c).toFile());
    }
}

