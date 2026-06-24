/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.Listener
 */
package com.jakub.jpremium;

import com.jakub.jpremium.a;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Listener;

public abstract class k
implements Listener {
    private final a a;

    public k(a a2) {
        this.a = a2;
    }

    protected boolean a(Entity entity) {
        return entity instanceof Player && this.a.a(entity.getUniqueId()).filter(a2 -> !a2.h().hasMetadata("NPC")).filter(a2 -> !a2.b().a()).isPresent();
    }

    protected void a(Cancellable cancellable, Entity entity) {
        if (this.a(entity)) {
            cancellable.setCancelled(true);
        }
    }
}

