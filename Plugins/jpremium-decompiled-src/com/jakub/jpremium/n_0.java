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
 * Renamed from com.jakub.jpremium.N
 */
public class n_0
extends h_0 {
    public n_0(JPremium jPremium) {
        super(jPremium, "forceCreatePassword");
    }

    @Override
    public void a(CommandSender commandSender, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 2) {
            this.e.a(commandSender, "forceCreatePasswordErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSender, "forceCreatePasswordErrorUserNotExist");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSender, "forceCreatePasswordErrorUserNotRegistered");
            return;
        }
        if (at_02.hasHashedPassword()) {
            this.e.a(commandSender, "forceCreatePasswordErrorUserAlreadyHasPassword");
            return;
        }
        av.a a2 = this.c.a(av.a.class, "passwordHashingAlgorithm");
        String string = av.a(a2, stringArray[1]);
        at_02.c(string);
        this.e.a(commandSender, "forceCreatePasswordSuccessPasswordCreated");
        this.e.a(at_02, "createPasswordSuccessPasswordCreated", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.CreatePassword(at_02, commandSender));
    }
}

