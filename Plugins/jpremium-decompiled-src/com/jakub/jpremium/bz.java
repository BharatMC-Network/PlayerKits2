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

public class bz
extends bp {
    public bz(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "forceMergePremiumUserProfile");
    }

    @Override
    public void a(CommandSource commandSource, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 2) {
            this.e.a(commandSource, "forceMergePremiumUserProfileErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSource, "forceMergePremiumUserProfileErrorUserNotExist");
            return;
        }
        if (!at_02.isPremium()) {
            this.e.a(commandSource, "forceMergePremiumUserProfileErrorUserNotPremium");
            return;
        }
        at_0 at_03 = this.d.a(stringArray[1]).orElse(null);
        if (at_03 == null) {
            this.e.a(commandSource, "forceMergePremiumUserProfileErrorMergedWithUserNotExist");
            return;
        }
        if (at_03.isBedrock()) {
            this.e.a(commandSource, "forceMergePremiumUserProfileErrorMergedWithUserBedrock");
            return;
        }
        if (at_03.isPremium()) {
            this.e.a(commandSource, "forceMergePremiumUserProfileErrorMergedWithUserPremium");
            return;
        }
        at_03.b(at_02.getPremiumId());
        at_03.a(at_02.getLastNickname());
        this.e.b(at_02, "forceMergePremiumUserProfileSuccessKickedMessage", new String[0]);
        this.e.b(at_03, "forceMergePremiumUserProfileSuccessKickedMessage", new String[0]);
        this.d.c(at_02);
        this.d.b(at_03);
        this.e.a(commandSource, "forceMergePremiumUserProfileSuccessMerged");
    }
}

