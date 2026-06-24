/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.CommandSender
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 *  net.md_5.bungee.api.connection.Server
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.av;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.h_0;
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import java.time.Instant;
import java.util.Objects;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.connection.Server;

/*
 * Renamed from com.jakub.jpremium.U
 */
public class u_0
extends h_0 {
    public u_0(JPremium jPremium) {
        super(jPremium, "forceRegister");
    }

    @Override
    public void a(CommandSender commandSender, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 2) {
            this.e.a(commandSender, "forceRegisterErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSender, "forceRegisterErrorUserNotExist");
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(commandSender, "forceRegisterErrorUserBedrock");
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(commandSender, "forceRegisterErrorUserPremium");
            return;
        }
        if (at_02.isRegistered()) {
            this.e.a(commandSender, "forceRegisterErrorUserAlreadyRegistered");
            return;
        }
        int n2 = this.c.a("automaticSessionTime");
        av.a a2 = this.c.a(av.a.class, "passwordHashingAlgorithm");
        String string = av.a(a2, stringArray[1]);
        ProxiedPlayer proxiedPlayer = this.a.a(at_02);
        at_02.c(string);
        if (Objects.nonNull(proxiedPlayer)) {
            Instant instant = Instant.now();
            Instant instant2 = instant.plusSeconds(n2 * 60);
            Server server = proxiedPlayer.getServer();
            String string2 = proxiedPlayer.getAddress().getAddress().getHostAddress();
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
            this.f.a(at_02, server);
            this.f.a(at_02);
            if (at_02.hasSession()) {
                this.a.a(new UserEvent.StartSession(at_02, (CommandSender)proxiedPlayer));
            }
        }
        this.e.a(commandSender, "forceRegisterSuccessRegistered");
        this.d.b(at_02);
        this.a.a(new UserEvent.Register(at_02, commandSender));
    }
}

