/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.spongepowered.configurate.ConfigurationNode
 *  org.spongepowered.configurate.serialize.SerializationException
 *  org.spongepowered.configurate.yaml.YamlConfigurationLoader
 *  org.spongepowered.configurate.yaml.YamlConfigurationLoader$Builder
 */
package com.jakub.jpremium;

import com.jakub.jpremium.velocity.JPremiumVelocity;
import java.util.ArrayList;
import java.util.List;
import org.spongepowered.configurate.ConfigurationNode;
import org.spongepowered.configurate.serialize.SerializationException;
import org.spongepowered.configurate.yaml.YamlConfigurationLoader;

/*
 * Renamed from com.jakub.jpremium.bZ
 */
public class bz_0 {
    private final JPremiumVelocity a;
    private final String b;
    private ConfigurationNode c;

    public bz_0(JPremiumVelocity jPremiumVelocity, String string) {
        this.a = jPremiumVelocity;
        this.b = string;
    }

    public int a(String string) {
        return this.c.node(new Object[]{string}).getInt();
    }

    public boolean b(String string) {
        return this.c.node(new Object[]{string}).getBoolean();
    }

    public String c(String string) {
        return this.c.node(new Object[]{string}).getString();
    }

    public List<String> d(String string) {
        ConfigurationNode configurationNode = this.c.node(new Object[]{string});
        if (configurationNode.isList() && !configurationNode.empty()) {
            try {
                return new ArrayList<String>(configurationNode.getList(String.class));
            }
            catch (SerializationException serializationException) {
                throw new RuntimeException(serializationException);
            }
        }
        return new ArrayList<String>();
    }

    public <T extends Enum<T>> T a(Class<T> clazz, String string) {
        return Enum.valueOf(clazz, this.c(string));
    }

    public <T extends Enum<T>> T a(Class<T> clazz, String string, T t2) {
        return Enum.valueOf(clazz, this.c.node(new Object[]{string}).getString(t2.name()));
    }

    public void a() {
        this.c = ((YamlConfigurationLoader.Builder)YamlConfigurationLoader.builder().path(this.a.b(this.b))).build().load();
    }
}

