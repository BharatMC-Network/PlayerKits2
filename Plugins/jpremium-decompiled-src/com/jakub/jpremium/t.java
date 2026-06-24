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

public class t
extends q {
    public t(JPremium jPremium) {
        super(jPremium, "changePassword");
    }

    @Override
    public void a(ProxiedPlayer proxiedPlayer, at_0 at_02, String[] stringArray) {
        if (!at_02.isRegistered()) {
            this.e.a(at_02, "changePasswordErrorUserNotRegistered", new String[0]);
            return;
        }
        if (!at_02.isLogged()) {
            this.e.a(at_02, "changePasswordErrorUserNotLogged", new String[0]);
            return;
        }
        if (!at_02.hasHashedPassword()) {
            this.e.a(at_02, "changePasswordErrorUserHasNotPassword", new String[0]);
            return;
        }
        boolean bl2 = this.c.b("confirmPassword");
        if (stringArray.length != (bl2 ? 3 : 2)) {
            this.e.a(at_02, "changePasswordErrorUsage", new String[0]);
            return;
        }
        if (!stringArray[1].equals(stringArray[bl2 ? 2 : 1])) {
            this.e.a(at_02, "changePasswordErrorDifferentNewPasswords", new String[0]);
            return;
        }
        String string = this.c.c("safePasswordPattern");
        av.a a2 = this.c.a(av.a.class, "passwordHashingAlgorithm");
        String string2 = av.a(a2, stringArray[1]);
        if (!stringArray[1].matches(string)) {
            this.e.a(at_02, "changePasswordErrorUnsafeNewPassword", new String[0]);
            return;
        }
        if (stringArray[1].toLowerCase().contains(proxiedPlayer.getName().toLowerCase())) {
            this.e.a(at_02, "changePasswordErrorNewPasswordContainsNickname", new String[0]);
            return;
        }
        if (this.a.g().contains(stringArray[1].toLowerCase())) {
            this.e.a(at_02, "changePasswordErrorPasswordTooWeak", new String[0]);
            return;
        }
        if (!av.a(stringArray[0], at_02.getHashedPassword())) {
            this.e.a(at_02, "changePasswordErrorWrongCurrentPassword", new String[0]);
            return;
        }
        at_02.c(string2);
        this.e.a(at_02, "changePasswordSuccessPasswordChanged", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.ChangePassword(at_02, (CommandSender)proxiedPlayer));
    }
}

