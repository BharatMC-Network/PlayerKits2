/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.Cache
 *  com.google.common.cache.CacheBuilder
 *  com.velocitypowered.api.event.EventTask
 *  com.velocitypowered.api.event.PostOrder
 *  com.velocitypowered.api.event.Subscribe
 *  com.velocitypowered.api.event.connection.PreLoginEvent
 */
package com.jakub.jpremium;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.jakub.jpremium.bu_0;
import com.jakub.jpremium.bz_0;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.event.EventTask;
import com.velocitypowered.api.event.PostOrder;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.PreLoginEvent;
import java.time.Duration;

/*
 * Renamed from com.jakub.jpremium.bQ
 */
public class bq_0 {
    private final JPremiumVelocity b;
    private final bz_0 c;
    public static final Object a = new Object();
    private static final Cache<String, Object> d = CacheBuilder.newBuilder().expireAfterWrite(Duration.ofMinutes(5L)).build();

    public static Cache<String, Object> a() {
        return d;
    }

    public bq_0(JPremiumVelocity jPremiumVelocity) {
        this.b = jPremiumVelocity;
        this.c = jPremiumVelocity.a();
    }

    @Subscribe(order=PostOrder.LAST)
    public EventTask a(PreLoginEvent preLoginEvent) {
        if (preLoginEvent.getResult().isAllowed() && preLoginEvent.getConnection().isActive()) {
            boolean bl2 = this.c.b("floodgateSupport");
            if (bl2 && preLoginEvent.getResult().isForceOfflineMode()) {
                return null;
            }
            return EventTask.async((Runnable)new bu_0(this.b, preLoginEvent));
        }
        return null;
    }
}

