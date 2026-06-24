/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.CommandSender
 *  net.md_5.bungee.api.chat.BaseComponent
 *  net.md_5.bungee.api.chat.TextComponent
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.h_0;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;

/*
 * Renamed from com.jakub.jpremium.Z
 */
public class z_0
extends h_0 {
    private static final DateTimeFormatter h = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").withZone(ZoneId.systemDefault());

    public z_0(JPremium jPremium) {
        super(jPremium, "forceViewUserProfile");
    }

    @Override
    public void a(CommandSender commandSender, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 1) {
            this.e.a(commandSender, "forceViewUserProfileErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSender, "forceViewUserProfileErrorUserNotExist");
            return;
        }
        this.e.a(commandSender, at_02, "forceViewUserProfileSuccessProfile", "%unique_id%", this.a(at_02.getUniqueId()), "%premium_id%", this.a(at_02.getPremiumId()), "%nickname%", this.a(at_02.getLastNickname()), "%hashed_password%", this.a(at_02.getHashedPassword()), "%email_address%", this.a(at_02.getEmailAddress()), "%session_expires%", this.a(at_02.getSessionExpires()), "%last_server%", this.a(at_02.getLastServer()), "%last_address%", this.a(at_02.getLastAddress()), "%last_seen%", this.a(at_02.getLastSeen()), "%first_address%", this.a(at_02.getFirstAddress()), "%first_seen%", this.a(at_02.getFirstSeen()));
    }

    private String a(Instant instant) {
        return instant != null ? h.format(instant) : TextComponent.toLegacyText((BaseComponent[])new BaseComponent[]{this.e.a("forceViewUserProfileSuccessNoData", "", new String[0])});
    }

    private String a(Object object) {
        return object != null ? object.toString() : TextComponent.toLegacyText((BaseComponent[])new BaseComponent[]{this.e.a("forceViewUserProfileSuccessNoData", "", new String[0])});
    }
}

