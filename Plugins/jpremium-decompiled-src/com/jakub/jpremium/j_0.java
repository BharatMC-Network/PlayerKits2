/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.CommandSender
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.az;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.h_0;
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import net.md_5.bungee.api.CommandSender;

/*
 * Renamed from com.jakub.jpremium.J
 */
public class j_0
extends h_0 {
    public j_0(JPremium jPremium) {
        super(jPremium, "forceChangeEmailAddress");
    }

    @Override
    public void a(CommandSender commandSender, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 2) {
            this.e.a(commandSender, "forceChangeEmailAddressErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSender, "forceChangeEmailAddressErrorUserNotExist");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSender, "forceChangeEmailAddressErrorUserNotRegistered");
            return;
        }
        if (!at_02.hasHashedPassword()) {
            this.e.a(commandSender, "forceChangeEmailAddressErrorUserHasNotPassword");
            return;
        }
        String string = stringArray[1].toLowerCase();
        if (!az.b.matcher(string).matches()) {
            this.e.a(commandSender, "forceChangeEmailAddressErrorWrongEmailAddress");
            return;
        }
        at_02.b(string);
        this.e.a(commandSender, "forceChangeEmailAddressSuccessEmailAddressChanged");
        this.e.a(at_02, "changeEmailAddressSuccessEmailAddressChanged", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.ChangeEmailAddress(at_02, commandSender));
    }
}

