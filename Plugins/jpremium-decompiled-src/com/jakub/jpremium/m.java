/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.player.PlayerMoveEvent
 */
package com.jakub.jpremium;

import com.jakub.jpremium.a;
import com.jakub.jpremium.k;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerMoveEvent;

public class m
extends k {
    public m(a a2) {
        super(a2);
    }

    @EventHandler(priority=EventPriority.HIGH, ignoreCancelled=true)
    public void a(PlayerMoveEvent playerMoveEvent) {
        Location location = playerMoveEvent.getFrom();
        Location location2 = playerMoveEvent.getTo();
        if (location.getX() == location2.getX() && location.getY() == location2.getY() && location.getZ() == location2.getZ()) {
            return;
        }
        if (this.a((Entity)playerMoveEvent.getPlayer())) {
            location.setYaw(location2.getYaw());
            location.setPitch(location2.getPitch());
            playerMoveEvent.setTo(location);
        }
    }
}

