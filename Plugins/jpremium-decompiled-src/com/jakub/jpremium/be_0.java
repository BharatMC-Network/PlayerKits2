/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.command.CommandSource
 *  com.velocitypowered.api.proxy.Player
 *  net.kyori.adventure.text.Component
 *  net.kyori.adventure.text.event.ClickEvent
 *  net.kyori.adventure.text.event.ClickEvent$Action
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bp;
import com.jakub.jpremium.library.com.warrenstrange.googleauth.GoogleAuthenticatorKey;
import com.jakub.jpremium.proxy.api.event.velocity.UserEvent;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.proxy.Player;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;

/*
 * Renamed from com.jakub.jpremium.bE
 */
public class be_0
extends bp {
    public be_0(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "forceRequestSecondFactor");
    }

    @Override
    public void a(CommandSource commandSource, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 1) {
            this.e.a(commandSource, "forceRequestSecondFactorErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSource, "forceRequestSecondFactorErrorUserNotExist");
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(commandSource, "forceRequestSecondFactorErrorUserBedrock");
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(commandSource, "forceRequestSecondFactorErrorUserPremium");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSource, "forceRequestSecondFactorErrorUserNotRegistered");
            return;
        }
        if (at_02.hasVerificationToken()) {
            this.e.a(commandSource, "forceRequestSecondFactorErrorUserHasAlreadySecondFactor");
            return;
        }
        GoogleAuthenticatorKey googleAuthenticatorKey = this.a.f().createCredentials();
        at_02.k(googleAuthenticatorKey.getKey());
        String string = this.c.c("serverName");
        String string2 = String.format("otpauth://totp/%s:%s?secret=%s&issuer=%s", string, at_02.getLastNickname(), googleAuthenticatorKey.getKey(), string);
        try {
            String string3 = "https://api.qrserver.com/v1/create-qr-code/?size=256x256&data=" + URLEncoder.encode(string2, "UTF-8");
            Component component = this.e.a("requestSecondFactorSuccessSecondFactorRequested", "", new String[0]).clickEvent(ClickEvent.clickEvent((ClickEvent.Action)ClickEvent.Action.OPEN_URL, (String)string3));
            Player player = this.a.a(at_02);
            if (player != null) {
                player.sendMessage(component);
            }
            this.e.a(commandSource, "forceRequestSecondFactorSuccessSecondFactorRequested");
            this.a.a(new UserEvent.RequestSecondFactor(at_02, commandSource));
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            unsupportedEncodingException.printStackTrace();
        }
    }
}

