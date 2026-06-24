/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.command.CommandSource
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.az;
import com.jakub.jpremium.bp;
import com.jakub.jpremium.proxy.api.event.velocity.UserEvent;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandSource;

public class br
extends bp {
    public br(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "forceChangeEmailAddress");
    }

    @Override
    public void a(CommandSource commandSource, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 2) {
            this.e.a(commandSource, "forceChangeEmailAddressErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSource, "forceChangeEmailAddressErrorUserNotExist");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSource, "forceChangeEmailAddressErrorUserNotRegistered");
            return;
        }
        if (!at_02.hasHashedPassword()) {
            this.e.a(commandSource, "forceChangeEmailAddressErrorUserHasNotPassword");
            return;
        }
        String string = stringArray[1].toLowerCase();
        if (!az.b.matcher(string).matches()) {
            this.e.a(commandSource, "forceChangeEmailAddressErrorWrongEmailAddress");
            return;
        }
        at_02.b(string);
        this.e.a(commandSource, "forceChangeEmailAddressSuccessEmailAddressChanged");
        this.e.a(at_02, "changeEmailAddressSuccessEmailAddressChanged", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.ChangeEmailAddress(at_02, commandSource));
    }
}

