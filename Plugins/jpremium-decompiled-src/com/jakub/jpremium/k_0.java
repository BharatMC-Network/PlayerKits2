/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.CommandSender
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.av;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.h_0;
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import net.md_5.bungee.api.CommandSender;

/*
 * Renamed from com.jakub.jpremium.K
 */
public class k_0
extends h_0 {
    public k_0(JPremium jPremium) {
        super(jPremium, "forceChangePassword");
    }

    @Override
    public void a(CommandSender commandSender, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 2) {
            this.e.a(commandSender, "forceChangePasswordErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSender, "forceChangePasswordErrorUserNotExist");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSender, "forceChangePasswordErrorUserNotRegistered");
            return;
        }
        if (!at_02.hasHashedPassword()) {
            this.e.a(commandSender, "forceChangePasswordErrorUserHasNotPassword");
            return;
        }
        av.a a2 = this.c.a(av.a.class, "passwordHashingAlgorithm");
        String string = av.a(a2, stringArray[1]);
        at_02.c(string);
        this.e.a(commandSender, "forceChangePasswordSuccessPasswordChanged");
        this.e.a(at_02, "changePasswordSuccessPasswordChanged", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.ChangePassword(at_02, commandSender));
    }
}

