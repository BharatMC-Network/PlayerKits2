/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  me.clip.placeholderapi.expansion.PlaceholderExpansion
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.plugin.Plugin
 */
package com.jakub.jpremium;

import com.google.gson.JsonElement;
import com.jakub.jpremium.a;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Function;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;
import org.bukkit.plugin.Plugin;

public class d
extends PlaceholderExpansion {
    private static final DateTimeFormatter a = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").withZone(ZoneId.systemDefault());
    private final Plugin b;
    private final a c;

    public d(Plugin plugin, a a2) {
        this.b = plugin;
        this.c = a2;
    }

    public String getIdentifier() {
        return "JPremium";
    }

    public String getAuthor() {
        return "Jakubson";
    }

    public String getVersion() {
        return this.b.getDescription().getVersion();
    }

    public String onRequest(OfflinePlayer offlinePlayer, String string) {
        if (Objects.isNull(offlinePlayer)) {
            return null;
        }
        UUID uUID = offlinePlayer.getUniqueId();
        a.a a2 = this.c.a(uUID).orElse(null);
        if (Objects.isNull(a2)) {
            return null;
        }
        if (string.startsWith("state")) {
            return a2.b().name();
        }
        if (string.startsWith("captcha_code")) {
            return a2.c();
        }
        if (string.startsWith("unique_id")) {
            return this.a(a2, "uniqueId");
        }
        if (string.startsWith("premium_id")) {
            return this.a(a2, "premiumId");
        }
        if (string.startsWith("last_nickname")) {
            return this.a(a2, "lastNickname");
        }
        if (string.startsWith("hashed_password")) {
            return this.a(a2, "hashedPassword");
        }
        if (string.startsWith("verification_token")) {
            return this.a(a2, "verificationToken");
        }
        if (string.startsWith("email_address")) {
            return this.a(a2, "emailAddress");
        }
        if (string.startsWith("session_expires")) {
            return this.b(a2, "sessionExpires");
        }
        if (string.startsWith("last_server")) {
            return this.a(a2, "lastServer");
        }
        if (string.startsWith("last_address")) {
            return this.a(a2, "lastAddress");
        }
        if (string.startsWith("last_seen")) {
            return this.b(a2, "lastSeen");
        }
        if (string.startsWith("first_address")) {
            return this.a(a2, "firstAddress");
        }
        if (string.startsWith("first_seen")) {
            return this.b(a2, "firstSeen");
        }
        return null;
    }

    private String a(a.a a2, String string) {
        return this.a(a2, string, JsonElement::getAsString);
    }

    private String b(a.a a2, String string) {
        return this.a(a2, string, jsonElement -> a.format(Instant.ofEpochSecond(jsonElement.getAsLong())));
    }

    private String a(a.a a2, String string, Function<JsonElement, String> function) {
        if (a2.g() && a2.d().has(string)) {
            return function.apply(a2.d().get(string));
        }
        return "<null>";
    }
}

