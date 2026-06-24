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
import com.jakub.jpremium.az;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import com.jakub.jpremium.q;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.connection.ProxiedPlayer;

public class s
extends q {
    public s(JPremium jPremium) {
        super(jPremium, "changeEmailAddress");
    }

    @Override
    public void a(ProxiedPlayer proxiedPlayer, at_0 at_02, String[] stringArray) {
        if (!at_02.isRegistered()) {
            this.e.a(at_02, "changeEmailAddressErrorUserNotRegistered", new String[0]);
            return;
        }
        if (!at_02.isLogged()) {
            this.e.a(at_02, "changeEmailAddressErrorUserNotLogged", new String[0]);
            return;
        }
        if (!at_02.hasHashedPassword()) {
            this.e.a(at_02, "changeEmailAddressErrorUserHasNotPassword", new String[0]);
            return;
        }
        if (stringArray.length != 2) {
            this.e.a(at_02, "changeEmailAddressErrorUsage", new String[0]);
            return;
        }
        if (!av.a(stringArray[0], at_02.getHashedPassword())) {
            this.e.a(at_02, "changeEmailAddressErrorWrongPassword", new String[0]);
            return;
        }
        if (!az.b.matcher(stringArray[1]).matches()) {
            this.e.a(at_02, "changeEmailAddressErrorWrongEmailAddress", new String[0]);
            return;
        }
        at_02.b(stringArray[1]);
        this.e.a(at_02, "changeEmailAddressSuccessEmailAddressChanged", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.ChangeEmailAddress(at_02, (CommandSender)proxiedPlayer));
    }
}

