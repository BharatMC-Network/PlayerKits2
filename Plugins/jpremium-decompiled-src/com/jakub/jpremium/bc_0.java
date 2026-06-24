/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.command.CommandSource
 *  com.velocitypowered.api.proxy.Player
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.av;
import com.jakub.jpremium.bp;
import com.jakub.jpremium.proxy.api.event.velocity.UserEvent;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.proxy.Player;
import java.time.Instant;

/*
 * Renamed from com.jakub.jpremium.bC
 */
public class bc_0
extends bp {
    public bc_0(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "forceRegister");
    }

    @Override
    public void a(CommandSource commandSource, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 2) {
            this.e.a(commandSource, "forceRegisterErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSource, "forceRegisterErrorUserNotExist");
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(commandSource, "forceRegisterErrorUserBedrock");
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(commandSource, "forceRegisterErrorUserPremium");
            return;
        }
        if (at_02.isRegistered()) {
            this.e.a(commandSource, "forceRegisterErrorUserAlreadyRegistered");
            return;
        }
        int n2 = this.c.a("automaticSessionTime");
        av.a a2 = this.c.a(av.a.class, "passwordHashingAlgorithm");
        String string = av.a(a2, stringArray[1]);
        at_02.c(string);
        Player player = this.a.a(at_02);
        if (player != null) {
            Instant instant = Instant.now();
            Instant instant2 = instant.plusSeconds((long)n2 * 60L);
            String string2 = player.getRemoteAddress().getAddress().getHostAddress();
            at_02.a(true);
            at_02.a(0L);
            at_02.f(string2);
            at_02.b(instant);
            at_02.g(string2);
            at_02.c(instant);
            if (n2 > 0) {
                at_02.a(instant2);
            }
            this.e.a(at_02);
            this.e.b(at_02);
            this.e.d(at_02, "registerSuccessRegistered", new String[0]);
            this.f.a(at_02, player);
            this.f.a(at_02);
            if (at_02.hasSession()) {
                this.a.a(new UserEvent.StartSession(at_02, (CommandSource)player));
            }
        }
        this.e.a(commandSource, "forceRegisterSuccessRegistered");
        this.d.b(at_02);
        this.a.a(new UserEvent.Register(at_02, commandSource));
    }
}

