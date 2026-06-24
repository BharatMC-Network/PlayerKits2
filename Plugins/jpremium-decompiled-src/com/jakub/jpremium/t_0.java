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
 * Renamed from com.jakub.jpremium.T
 */
public class t_0
extends h_0 {
    public t_0(JPremium jPremium) {
        super(jPremium, "forcePurgeUserProfile");
    }

    @Override
    public void a(CommandSender commandSender, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 1) {
            this.e.a(commandSender, "forcePurgeUserProfileErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSender, "forcePurgeUserProfileErrorUserNotExist");
            return;
        }
        this.e.b(at_02, "forcePurgeUserProfileSuccessKickedMessage", new String[0]);
        this.e.a(commandSender, "forcePurgeUserProfileSuccessUserProfilePurged");
        this.d.c(at_02);
    }
}

