/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.CommandSender
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.av;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import com.jakub.jpremium.q;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.connection.ProxiedPlayer;

public class x
extends q {
    public x(JPremium jPremium) {
        super(jPremium, "createPassword");
    }

    @Override
    public void a(ProxiedPlayer proxiedPlayer, at_0 at_02, String[] stringArray) {
        if (!at_02.isRegistered()) {
            this.e.a(at_02, "createPasswordErrorUserNotRegistered", new String[0]);
            return;
        }
        if (!at_02.isLogged()) {
            this.e.a(at_02, "createPasswordErrorUserNotLogged", new String[0]);
            return;
        }
        if (at_02.hasHashedPassword()) {
            this.e.a(at_02, "createPasswordErrorUserAlreadyHasPassword", new String[0]);
            return;
        }
        boolean bl2 = this.c.b("confirmPassword");
        if (stringArray.length != (bl2 ? 2 : 1)) {
            this.e.a(at_02, "createPasswordErrorUsage", new String[0]);
            return;
        }
        String string = this.c.c("safePasswordPattern");
        av.a a2 = this.c.a(av.a.class, "passwordHashingAlgorithm");
        String string2 = av.a(a2, stringArray[0]);
        if (!stringArray[0].equals(stringArray[bl2 ? 1 : 0])) {
            this.e.a(at_02, "createPasswordErrorDifferentPasswords", new String[0]);
            return;
        }
        if (!stringArray[0].matches(string)) {
            this.e.a(at_02, "createPasswordErrorUnsafePassword", new String[0]);
            return;
        }
        if (stringArray[0].toLowerCase().contains(proxiedPlayer.getName().toLowerCase())) {
            this.e.a(at_02, "createPasswordErrorPasswordContainsNickname", new String[0]);
            return;
        }
        if (this.a.g().contains(stringArray[0].toLowerCase())) {
            this.e.a(at_02, "createPasswordErrorPasswordTooWeak", new String[0]);
            return;
        }
        at_02.c(string2);
        this.e.a(at_02, "createPasswordSuccessPasswordCreated", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.CreatePassword(at_02, (CommandSender)proxiedPlayer));
    }
}

