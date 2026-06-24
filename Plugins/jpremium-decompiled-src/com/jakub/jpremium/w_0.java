/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.CommandSender
 *  net.md_5.bungee.api.chat.BaseComponent
 *  net.md_5.bungee.api.chat.ClickEvent
 *  net.md_5.bungee.api.chat.ClickEvent$Action
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.h_0;
import com.jakub.jpremium.library.com.warrenstrange.googleauth.GoogleAuthenticatorKey;
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Objects;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.connection.ProxiedPlayer;

/*
 * Renamed from com.jakub.jpremium.W
 */
public class w_0
extends h_0 {
    public w_0(JPremium jPremium) {
        super(jPremium, "forceRequestSecondFactor");
    }

    @Override
    public void a(CommandSender commandSender, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 1) {
            this.e.a(commandSender, "forceRequestSecondFactorErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSender, "forceRequestSecondFactorErrorUserNotExist");
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(commandSender, "forceRequestSecondFactorErrorUserBedrock");
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(commandSender, "forceRequestSecondFactorErrorUserPremium");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSender, "forceRequestSecondFactorErrorUserNotRegistered");
            return;
        }
        if (at_02.hasVerificationToken()) {
            this.e.a(commandSender, "forceRequestSecondFactorErrorUserHasAlreadySecondFactor");
            return;
        }
        GoogleAuthenticatorKey googleAuthenticatorKey = this.a.f().createCredentials();
        at_02.k(googleAuthenticatorKey.getKey());
        String string = this.c.c("serverName");
        String string2 = String.format("otpauth://totp/%s:%s?secret=%s&issuer=%s", string, at_02.getLastNickname(), googleAuthenticatorKey.getKey(), string);
        try {
            String string3 = "https://api.qrserver.com/v1/create-qr-code/?size=256x256&data=" + URLEncoder.encode(string2, "UTF-8");
            BaseComponent baseComponent = this.e.a("requestSecondFactorSuccessSecondFactorRequested", "", new String[0]);
            baseComponent.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, string3));
            for (BaseComponent baseComponent2 : baseComponent.getExtra()) {
                baseComponent2.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, string3));
            }
            ProxiedPlayer proxiedPlayer = this.a.a(at_02);
            if (Objects.nonNull(proxiedPlayer)) {
                proxiedPlayer.sendMessage(baseComponent);
            }
            this.e.a(commandSender, "forceRequestSecondFactorSuccessSecondFactorRequested");
            this.a.a(new UserEvent.RequestSecondFactor(at_02, commandSender));
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            unsupportedEncodingException.printStackTrace();
        }
    }
}

