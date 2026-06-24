/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.event.Subscribe
 *  com.velocitypowered.api.event.player.GameProfileRequestEvent
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ak_0;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.ay;
import com.jakub.jpremium.az;
import com.jakub.jpremium.bq_0;
import com.jakub.jpremium.bz_0;
import com.jakub.jpremium.proxy.api.event.velocity.UserEvent;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.player.GameProfileRequestEvent;
import java.time.Instant;
import java.util.UUID;

/*
 * Renamed from com.jakub.jpremium.bR
 */
public class br_0 {
    private final JPremiumVelocity a;
    private final bz_0 b;
    private final ak_0 c;

    public br_0(JPremiumVelocity jPremiumVelocity) {
        this.a = jPremiumVelocity;
        this.b = jPremiumVelocity.a();
        this.c = jPremiumVelocity.l();
    }

    @Subscribe
    public void a(GameProfileRequestEvent gameProfileRequestEvent) {
        Object object;
        boolean bl2 = this.b.b("floodgateSupport");
        if (bl2 && gameProfileRequestEvent.getGameProfile().getId().getMostSignificantBits() == 0L) {
            return;
        }
        String string = gameProfileRequestEvent.getUsername();
        String string2 = gameProfileRequestEvent.getConnection().getRemoteAddress().getAddress().getHostAddress();
        String string3 = string + string2;
        if (bq_0.a().getIfPresent((Object)string3) != null) {
            bq_0.a().invalidate((Object)string3);
            object = this.b.a(ay.class, "uniqueIdsType");
            UUID uUID = ((Enum)object).equals((Object)ay.FIXED) ? UUID.randomUUID() : (((Enum)object).equals((Object)ay.OFFLINE) ? az.a(string) : gameProfileRequestEvent.getOriginalProfile().getId());
            at_0 at_02 = new at_0(uUID);
            at_02.b(gameProfileRequestEvent.getOriginalProfile().getId());
            at_02.a(string);
            at_02.g(string2);
            at_02.c(Instant.now());
            gameProfileRequestEvent.setGameProfile(gameProfileRequestEvent.getGameProfile().withId(at_02.getUniqueId()));
            this.a.a(() -> this.c.a(at_02));
            this.a.m().a(at_02);
            this.a.a(new UserEvent.Register(at_02, null));
        }
        if ((object = (at_0)this.a.m().a(gameProfileRequestEvent.getUsername()).orElse(null)) != null) {
            gameProfileRequestEvent.setGameProfile(gameProfileRequestEvent.getGameProfile().withId(((at_0)object).getUniqueId()));
        }
    }
}

