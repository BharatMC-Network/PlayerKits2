/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.CommandSender
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.h_0;
import net.md_5.bungee.api.CommandSender;

/*
 * Renamed from com.jakub.jpremium.R
 */
public class r_0
extends h_0 {
    public r_0(JPremium jPremium) {
        super(jPremium, "forceMergePremiumUserProfile");
    }

    @Override
    public void a(CommandSender commandSender, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 2) {
            this.e.a(commandSender, "forceMergePremiumUserProfileErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSender, "forceMergePremiumUserProfileErrorUserNotExist");
            return;
        }
        if (!at_02.isPremium()) {
            this.e.a(commandSender, "forceMergePremiumUserProfileErrorUserNotPremium");
            return;
        }
        at_0 at_03 = this.d.a(stringArray[1]).orElse(null);
        if (at_03 == null) {
            this.e.a(commandSender, "forceMergePremiumUserProfileErrorMergedWithUserNotExist");
            return;
        }
        if (at_03.isBedrock()) {
            this.e.a(commandSender, "forceMergePremiumUserProfileErrorMergedWithUserBedrock");
            return;
        }
        if (at_03.isPremium()) {
            this.e.a(commandSender, "forceMergePremiumUserProfileErrorMergedWithUserPremium");
            return;
        }
        at_03.b(at_02.getPremiumId());
        at_03.a(at_02.getLastNickname());
        this.e.b(at_02, "forceMergePremiumUserProfileSuccessKickedMessage", new String[0]);
        this.e.b(at_03, "forceMergePremiumUserProfileSuccessKickedMessage", new String[0]);
        this.d.c(at_02);
        this.d.b(at_03);
        this.e.a(commandSender, "forceMergePremiumUserProfileSuccessMerged");
    }
}

