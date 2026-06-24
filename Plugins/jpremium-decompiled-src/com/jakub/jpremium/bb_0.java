/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.command.CommandSource
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bp;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandSource;

/*
 * Renamed from com.jakub.jpremium.bB
 */
public class bb_0
extends bp {
    public bb_0(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "forcePurgeUserProfile");
    }

    @Override
    public void a(CommandSource commandSource, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 1) {
            this.e.a(commandSource, "forcePurgeUserProfileErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSource, "forcePurgeUserProfileErrorUserNotExist");
            return;
        }
        this.e.b(at_02, "forcePurgeUserProfileSuccessKickedMessage", new String[0]);
        this.e.a(commandSource, "forcePurgeUserProfileSuccessUserProfilePurged");
        this.d.c(at_02);
    }
}

