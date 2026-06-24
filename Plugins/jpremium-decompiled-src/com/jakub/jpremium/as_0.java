/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/*
 * Renamed from com.jakub.jpremium.aS
 */
public class as_0 {
    private final Map<UUID, at_0> a = new ConcurrentHashMap<UUID, at_0>();

    public Set<at_0> a() {
        return Set.copyOf(this.a.values());
    }

    public Optional<at_0> a(UUID uUID) {
        return Optional.ofNullable(this.a.get(uUID));
    }

    public void a(at_0 at_02) {
        this.a.put(at_02.getUniqueId(), at_02);
    }

    public void b(at_0 at_02) {
        this.a.remove(at_02.getUniqueId());
    }

    public Optional<at_0> a(String string) {
        return this.a.values().stream().filter(at_02 -> string.equalsIgnoreCase(at_02.getLastNickname())).findFirst();
    }

    public Optional<at_0> b(UUID uUID) {
        return this.a.values().stream().filter(at_02 -> uUID.equals(at_02.getPremiumId())).findFirst();
    }
}

