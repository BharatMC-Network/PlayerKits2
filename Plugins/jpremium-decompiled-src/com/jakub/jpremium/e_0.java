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
import com.jakub.jpremium.library.com.warrenstrange.googleauth.GoogleAuthenticatorKey;
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import com.jakub.jpremium.q;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.connection.ProxiedPlayer;

/*
 * Renamed from com.jakub.jpremium.E
 */
public class e_0
extends q {
    public e_0(JPremium jPremium) {
        super(jPremium, "requestSecondFactor");
    }

    @Override
    public void a(ProxiedPlayer proxiedPlayer, at_0 at_02, String[] stringArray) {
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
        String string2 = String.format("otpauth://totp/%s:%s?secret=%s&issuer=%s", string, proxiedPlayer.getName(), googleAuthenticatorKey.getKey(), string);
        try {
            String string3 = "https://api.qrserver.com/v1/create-qr-code/?size=256x256&data=" + URLEncoder.encode(string2, "UTF-8");
            BaseComponent baseComponent = this.e.a("requestSecondFactorSuccessSecondFactorRequested", "", new String[0]);
            baseComponent.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, string3));
            for (BaseComponent baseComponent2 : baseComponent.getExtra()) {
                baseComponent2.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, string3));
            }
            proxiedPlayer.sendMessage(baseComponent);
            this.a.a(new UserEvent.RequestSecondFactor(at_02, (CommandSender)proxiedPlayer));
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            unsupportedEncodingException.printStackTrace();
        }
    }
}

