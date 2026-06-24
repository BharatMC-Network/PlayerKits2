/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.event.EventTask
 *  com.velocitypowered.api.event.PostOrder
 *  com.velocitypowered.api.event.ResultedEvent$ComponentResult
 *  com.velocitypowered.api.event.Subscribe
 *  com.velocitypowered.api.event.connection.LoginEvent
 *  net.kyori.adventure.text.Component
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ak_0;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.az;
import com.jakub.jpremium.by_0;
import com.jakub.jpremium.bz_0;
import com.jakub.jpremium.proxy.api.event.velocity.UserEvent;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.event.EventTask;
import com.velocitypowered.api.event.PostOrder;
import com.velocitypowered.api.event.ResultedEvent;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.LoginEvent;
import java.time.Instant;
import java.util.UUID;
import net.kyori.adventure.text.Component;

/*
 * Renamed from com.jakub.jpremium.bN
 */
public class bn_0 {
    private final JPremiumVelocity a;
    private final bz_0 b;
    private final ak_0 c;
    private final by_0 d;

    public bn_0(JPremiumVelocity jPremiumVelocity) {
        this.a = jPremiumVelocity;
        this.b = jPremiumVelocity.a();
        this.c = jPremiumVelocity.l();
        this.d = jPremiumVelocity.c();
    }

    @Subscribe(order=PostOrder.FIRST)
    public EventTask a(LoginEvent loginEvent) {
        String string = loginEvent.getPlayer().getRemoteAddress().getAddress().getHostAddress();
        String string2 = loginEvent.getPlayer().getUsername();
        UUID uUID = loginEvent.getPlayer().getUniqueId();
        Component component = this.d.a("preLoginErrorUserNotLoaded", string2, new String[0]);
        Component component2 = this.d.a("preLoginErrorUserCannotBeLoaded", string2, new String[0]);
        at_0 at_02 = this.a.m().a(uUID).orElse(null);
        if (at_02 == null) {
            boolean bl2 = this.b.b("floodgateSupport");
            if (bl2 && uUID.getMostSignificantBits() == 0L) {
                return EventTask.async(() -> {
                    at_0 at_02 = this.c.a(uUID).orElse(null);
                    if (at_02 != null) {
                        this.a.m().a(at_02);
                        if (!string2.equals(at_02.getLastNickname())) {
                            at_02.a(string2);
                            this.c.b(at_02);
                        }
                    } else {
                        at_0 at_03 = new at_0(uUID);
                        at_03.a(string2);
                        at_03.g(string);
                        at_03.c(Instant.now());
                        this.c.a(at_03);
                        this.a.m().a(at_03);
                        this.a.a(new UserEvent.Register(at_03, null));
                    }
                });
            }
            if (bl2 && !az.d(this.b.c("allowedUsernamePattern")).matcher(string2).matches()) {
                loginEvent.setResult(ResultedEvent.ComponentResult.denied((Component)this.d.a("preLoginErrorInvalidNickname", string2, new String[0])));
                return null;
            }
            loginEvent.setResult(ResultedEvent.ComponentResult.denied((Component)component));
        }
        return null;
    }
}

