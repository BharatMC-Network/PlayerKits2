/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.command.CommandSource
 *  net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bp;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandSource;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

/*
 * Renamed from com.jakub.jpremium.bH
 */
public class bh_0
extends bp {
    private static final DateTimeFormatter j = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").withZone(ZoneId.systemDefault());

    public bh_0(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "forceViewUserProfile");
    }

    @Override
    public void a(CommandSource commandSource, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 1) {
            this.e.a(commandSource, "forceViewUserProfileErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSource, "forceViewUserProfileErrorUserNotExist");
            return;
        }
        this.e.a(commandSource, at_02, "forceViewUserProfileSuccessProfile", "%unique_id%", this.a(at_02.getUniqueId()), "%premium_id%", this.a(at_02.getPremiumId()), "%nickname%", this.a(at_02.getLastNickname()), "%hashed_password%", this.a(at_02.getHashedPassword()), "%email_address%", this.a(at_02.getEmailAddress()), "%session_expires%", this.a(at_02.getSessionExpires()), "%last_server%", this.a(at_02.getLastServer()), "%last_address%", this.a(at_02.getLastAddress()), "%last_seen%", this.a(at_02.getLastSeen()), "%first_address%", this.a(at_02.getFirstAddress()), "%first_seen%", this.a(at_02.getFirstSeen()));
    }

    private String a(Instant instant) {
        return instant != null ? j.format(instant) : LegacyComponentSerializer.legacyAmpersand().serialize(this.e.a("forceViewUserProfileSuccessNoData", "", new String[0]));
    }

    private String a(Object object) {
        return object != null ? object.toString() : LegacyComponentSerializer.legacyAmpersand().serialize(this.e.a("forceViewUserProfileSuccessNoData", "", new String[0]));
    }
}

