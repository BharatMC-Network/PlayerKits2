/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.command.CommandSource
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.av_0;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandSource;
import java.util.Collection;

/*
 * Renamed from com.jakub.jpremium.bI
 */
public class bi_0
extends av_0 {
    public bi_0(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "forceViewUserProfiles", "jpremium.command.forceViewUserProfiles");
    }

    @Override
    public void a(CommandSource commandSource, String[] stringArray) {
        if (stringArray.length < 1) {
            this.e.a(commandSource, "forceViewUserProfilesErrorUsage");
            return;
        }
        String string = stringArray[0];
        this.e.a(commandSource, "forceViewUserProfilesLoadingProfiles");
        Collection<at_0> collection = this.d.b(string);
        if (collection.isEmpty()) {
            this.e.a(commandSource, "forceViewUserProfilesErrorUsersNotExist");
            return;
        }
        this.e.a(commandSource, "forceViewUserProfilesSuccessHeader");
        int n2 = 1;
        for (at_0 at_02 : collection) {
            this.e.a(commandSource, at_02.getLastNickname(), "forceViewUserProfilesSuccessProfile", "%ordinal%", String.valueOf(n2++), "%unique_id%", at_02.getUniqueId().toString(), "%premium_id%", at_02.getPremiumId() != null ? at_02.getPremiumId().toString() : "-", "%email_address%", at_02.getEmailAddress() != null ? at_02.getEmailAddress() : "-", "%session_expires%", at_02.getSessionExpires() != null ? at_02.getSessionExpires().toString() : "-", "%last_server%", at_02.getLastServer() != null ? at_02.getLastServer() : "-", "%last_address%", at_02.getLastAddress() != null ? at_02.getLastAddress() : "-", "%last_seen%", at_02.getLastSeen() != null ? at_02.getLastSeen().toString() : "-", "%first_address%", at_02.getFirstAddress() != null ? at_02.getFirstAddress() : "-", "%first_seen%", at_02.getFirstSeen() != null ? at_02.getFirstSeen().toString() : "-");
        }
    }
}

