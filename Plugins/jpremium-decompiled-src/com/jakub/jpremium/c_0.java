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
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import com.jakub.jpremium.q;
import java.time.Instant;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.connection.Server;

/*
 * Renamed from com.jakub.jpremium.C
 */
public class c_0
extends q {
    public c_0(JPremium jPremium) {
        super(jPremium, "register");
    }

    @Override
    public void a(ProxiedPlayer proxiedPlayer, at_0 at_02, String[] stringArray) {
        if (at_02.isBedrock()) {
            this.e.a(at_02, "registerErrorUserBedrock", new String[0]);
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(at_02, "registerErrorUserPremium", new String[0]);
            return;
        }
        if (at_02.isRegistered()) {
            this.e.a(at_02, "registerErrorUserAlreadyRegistered", new String[0]);
            return;
        }
        boolean bl2 = this.c.b("confirmPassword");
        boolean bl3 = this.c.b("verifyCaptchaCode");
        int n2 = this.c.a("automaticSessionTime");
        int n3 = this.c.a("maximumUserProfilesPerAddress");
        int n4 = bl3 && bl2 ? 3 : (bl3 || bl2 ? 2 : 1);
        String string = this.c.c("safePasswordPattern");
        av.a a2 = this.c.a(av.a.class, "passwordHashingAlgorithm");
        if (stringArray.length != n4) {
            this.e.a(at_02, "registerErrorUsage", new String[0]);
            return;
        }
        if (!stringArray[0].equals(stringArray[bl2 ? 1 : 0])) {
            this.e.a(at_02, "registerErrorDifferentPasswords", new String[0]);
            return;
        }
        if (!stringArray[0].matches(string)) {
            this.e.a(at_02, "registerErrorUnsafePassword", new String[0]);
            return;
        }
        if (stringArray[0].toLowerCase().contains(proxiedPlayer.getName().toLowerCase())) {
            this.e.a(at_02, "registerErrorPasswordContainsNickname", new String[0]);
            return;
        }
        if (this.a.g().contains(stringArray[0].toLowerCase())) {
            this.e.a(at_02, "registerErrorPasswordTooWeak", new String[0]);
            return;
        }
        if (bl3 && !at_02.j().equals(stringArray[bl2 ? 2 : 1])) {
            this.e.a(at_02, "registerErrorWrongCaptchaCode", new String[0]);
            return;
        }
        Instant instant = Instant.now();
        Instant instant2 = instant.plusSeconds(n2 * 60);
        Server server = proxiedPlayer.getServer();
        String string2 = proxiedPlayer.getAddress().getAddress().getHostAddress();
        String string3 = av.a(a2, stringArray[0]);
        if (n3 > 0 && n3 <= this.d.b(string2).size()) {
            this.e.a(at_02, "registerErrorUserHasTooManyAccounts", new String[0]);
            return;
        }
        at_02.a(true);
        at_02.a(0L);
        at_02.c(string3);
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
        this.d.b(at_02);
        this.a.a(new UserEvent.Register(at_02, (CommandSender)proxiedPlayer));
        if (at_02.hasSession()) {
            this.a.a(new UserEvent.StartSession(at_02, (CommandSender)proxiedPlayer));
        }
    }
}

