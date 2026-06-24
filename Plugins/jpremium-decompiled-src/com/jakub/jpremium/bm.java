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
import com.jakub.jpremium.ay_0;
import com.jakub.jpremium.library.com.warrenstrange.googleauth.GoogleAuthenticatorKey;
import com.jakub.jpremium.proxy.api.event.velocity.UserEvent;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.proxy.Player;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;

public class bm
extends ay_0 {
    public bm(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "requestSecondFactor");
    }

    @Override
    public void a(Player player, at_0 at_02, String[] stringArray) {
        if (at_02.isBedrock()) {
            this.e.a(at_02, "requestSecondFactorErrorUserBedrock", new String[0]);
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(at_02, "requestSecondFactorErrorUserPremium", new String[0]);
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(at_02, "requestSecondFactorErrorUserNotRegistered", new String[0]);
            return;
        }
        if (!at_02.isLogged()) {
            this.e.a(at_02, "requestSecondFactorErrorUserNotLogged", new String[0]);
            return;
        }
        if (at_02.hasVerificationToken()) {
            this.e.a(at_02, "requestSecondFactorErrorUserHasAlreadySecondFactor", new String[0]);
            return;
        }
        if (stringArray.length != 0) {
            this.e.a(at_02, "requestSecondFactorErrorUsage", new String[0]);
            return;
        }
        GoogleAuthenticatorKey googleAuthenticatorKey = this.a.f().createCredentials();
        at_02.k(googleAuthenticatorKey.getKey());
        String string = this.c.c("serverName");
        String string2 = String.format("otpauth://totp/%s:%s?secret=%s&issuer=%s", string, player.getUsername(), googleAuthenticatorKey.getKey(), string);
        try {
            String string3 = "https://api.qrserver.com/v1/create-qr-code/?size=256x256&data=" + URLEncoder.encode(string2, "UTF-8");
            Component component = this.e.a("requestSecondFactorSuccessSecondFactorRequested", "", new String[0]).clickEvent(ClickEvent.clickEvent((ClickEvent.Action)ClickEvent.Action.OPEN_URL, (String)string3));
            player.sendMessage(component);
            this.a.a(new UserEvent.RequestSecondFactor(at_02, (CommandSource)player));
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            unsupportedEncodingException.printStackTrace();
        }
    }
}

