/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonObject
 *  com.jakub.jpremium.library.com.github.benmanes.caffeine.cache.Cache
 *  com.jakub.jpremium.library.com.github.benmanes.caffeine.cache.Caffeine
 */
package com.jakub.jpremium;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.jakub.jpremium.library.com.github.benmanes.caffeine.cache.Cache;
import com.jakub.jpremium.library.com.github.benmanes.caffeine.cache.Caffeine;
import com.jakub.jpremium.proxy.api.resolver.Profile;
import com.jakub.jpremium.proxy.api.resolver.Resolver;
import com.jakub.jpremium.proxy.api.resolver.ResolverException;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;

/*
 * Renamed from com.jakub.jpremium.aI
 */
public class ai_0
implements Resolver {
    private static final String a = "https://api.mojang.com/users/profiles/minecraft/%s";
    private static final String b = "https://api.minecraftservices.com/minecraft/profile/lookup/name/%s";
    private static final String c = "API returned an unexpected status code: %s";
    private static final String d = "Could not fetch profile! Mojang error: %s; Minecraft error: %s";
    private final Gson e;
    private final Cache<String, Optional<Profile>> f = Caffeine.newBuilder().expireAfterWrite(Duration.ofMinutes(45L)).build();

    public ai_0(Gson gson) {
        this.e = Objects.requireNonNull(gson);
    }

    @Override
    public Optional<Profile> fetchProfile(String string2) {
        return (Optional)this.f.get((Object)string2.toLowerCase(Locale.ROOT), string -> {
            try {
                return this.a(a, (String)string);
            }
            catch (IOException | InterruptedException exception) {
                try {
                    return this.a(b, (String)string);
                }
                catch (IOException | InterruptedException exception2) {
                    throw new ResolverException(String.format(d, exception.getMessage(), exception2.getMessage()));
                }
            }
        });
    }

    private Optional<Profile> a(String string, String string2) {
        String string3 = String.format(string, string2);
        HttpClient httpClient = HttpClient.newHttpClient();
        HttpRequest httpRequest = HttpRequest.newBuilder().timeout(Duration.ofSeconds(5L)).uri(URI.create(string3)).build();
        HttpResponse<String> httpResponse = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
        switch (httpResponse.statusCode()) {
            case 200: {
                JsonObject jsonObject = (JsonObject)this.e.fromJson(httpResponse.body(), JsonObject.class);
                String string4 = jsonObject.get("id").getAsString();
                String string5 = jsonObject.get("name").getAsString();
                return Optional.of(Profile.of(string4, string5));
            }
            case 204: 
            case 404: {
                return Optional.empty();
            }
        }
        throw new IOException(String.format(c, httpResponse.statusCode()));
    }
}

