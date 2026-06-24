/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.CommandSender
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.n;
import java.util.Collection;
import net.md_5.bungee.api.CommandSender;

public class aa
extends n {
    public aa(JPremium jPremium) {
        super(jPremium, "forceViewUserProfiles", "jpremium.command.forceViewUserProfiles");
    }

    @Override
    public void a(CommandSender commandSender, String[] stringArray) {
        if (stringArray.length < 1) {
            this.e.a(commandSender, "forceViewUserProfilesErrorUsage");
            return;
        }
        String string = stringArray[0];
        this.e.a(commandSender, "forceViewUserProfilesLoadingProfiles");
        Collection<at_0> collection = this.d.b(string);
        if (collection.isEmpty()) {
            this.e.a(commandSender, "forceViewUserProfilesErrorUsersNotExist");
            return;
        }
        this.e.a(commandSender, "forceViewUserProfilesSuccessHeader");
        int n2 = 1;
        for (at_0 at_02 : collection) {
            this.e.a(commandSender, at_02.getLastNickname(), "forceViewUserProfilesSuccessProfile", "%ordinal%", String.valueOf(n2++), "%unique_id%", at_02.getUniqueId().toString(), "%premium_id%", at_02.getPremiumId() != null ? at_02.getPremiumId().toString() : "-", "%email_address%", at_02.getEmailAddress() != null ? at_02.getEmailAddress() : "-", "%session_expires%", at_02.getSessionExpires() != null ? at_02.getSessionExpires().toString() : "-", "%last_server%", at_02.getLastServer() != null ? at_02.getLastServer() : "-", "%last_address%", at_02.getLastAddress() != null ? at_02.getLastAddress() : "-", "%last_seen%", at_02.getLastSeen() != null ? at_02.getLastSeen().toString() : "-", "%first_address%", at_02.getFirstAddress() != null ? at_02.getFirstAddress() : "-", "%first_seen%", at_02.getFirstSeen() != null ? at_02.getFirstSeen().toString() : "-");
        }
    }
}

