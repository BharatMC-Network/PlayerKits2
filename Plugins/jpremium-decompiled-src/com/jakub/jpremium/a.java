/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.bukkit.Bukkit
 *  org.bukkit.entity.Player
 */
package com.jakub.jpremium;

import com.google.gson.JsonObject;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.az;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class a {
    private final Map<UUID, a> a = new ConcurrentHashMap<UUID, a>();

    public Optional<a> a(UUID uUID) {
        return Optional.ofNullable(this.a.get(uUID));
    }

    public void a(a a2) {
        this.a.put(a2.a(), a2);
    }

    public void b(a a2) {
        this.a.remove(a2.a());
    }

    public static class a {
        private final UUID a;
        private at_0.a b;
        private String c;
        private JsonObject d;
        private boolean e;

        public UUID a() {
            return this.a;
        }

        public at_0.a b() {
            return this.b;
        }

        public void a(at_0.a a2) {
            this.b = a2;
        }

        public String c() {
            return this.c;
        }

        public void a(String string) {
            this.c = string;
        }

        public JsonObject d() {
            return this.d;
        }

        public void b(String string) {
            this.d = (JsonObject)az.c.fromJson(string, JsonObject.class);
        }

        public boolean e() {
            return this.e;
        }

        public void a(boolean bl2) {
            this.e = bl2;
        }

        public boolean f() {
            return this.c != null;
        }

        public boolean g() {
            return this.d != null;
        }

        private a(UUID uUID) {
            this.a = uUID;
            this.b = at_0.a.UNKNOWN;
        }

        public static a a(Player player) {
            return new a(player.getUniqueId());
        }

        public Player h() {
            return Bukkit.getPlayer((UUID)this.a);
        }
    }
}

