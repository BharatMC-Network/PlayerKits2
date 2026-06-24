/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.ChatColor
 *  net.md_5.bungee.api.chat.BaseComponent
 *  net.md_5.bungee.api.chat.TextComponent
 *  net.md_5.bungee.api.connection.PendingConnection
 *  net.md_5.bungee.api.event.LoginEvent
 *  net.md_5.bungee.api.plugin.Listener
 *  net.md_5.bungee.connection.InitialHandler
 *  net.md_5.bungee.event.EventHandler
 *  net.md_5.bungee.protocol.packet.Handshake
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ah;
import com.jakub.jpremium.ak_0;
import com.jakub.jpremium.aq;
import com.jakub.jpremium.ar;
import com.jakub.jpremium.as_0;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bungee.JPremium;
import java.lang.reflect.Field;
import java.util.Objects;
import java.util.UUID;
import java.util.logging.Logger;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.connection.PendingConnection;
import net.md_5.bungee.api.event.LoginEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.connection.InitialHandler;
import net.md_5.bungee.event.EventHandler;
import net.md_5.bungee.protocol.packet.Handshake;

public class af
implements Listener {
    private final JPremium a;
    private final ar b;
    private final ak_0 c;
    private final aq d;
    private final boolean e;
    private final Logger f;
    private final as_0 g;
    private final Field h;
    private final Field i;

    public af(JPremium jPremium) {
        this.a = jPremium;
        this.b = jPremium.a();
        this.c = jPremium.j();
        this.d = jPremium.c();
        this.e = jPremium.getProxy().getPluginManager().getPlugin("BungeeGuard") != null || this.b.b("accessTokenDisabled");
        this.f = jPremium.getLogger();
        this.g = jPremium.k();
        this.h = this.a(this.f);
        this.i = this.b(this.f);
    }

    private Field a(Logger logger) {
        try {
            return InitialHandler.class.getDeclaredField("uniqueId");
        }
        catch (NoSuchFieldException noSuchFieldException) {
            logger.severe("Could not find uniqueId filed in InitialHandler! JPremium will not work correctly!");
            return null;
        }
    }

    private Field b(Logger logger) {
        try {
            return InitialHandler.class.getDeclaredField("rewriteId");
        }
        catch (NoSuchFieldException noSuchFieldException) {
            logger.warning("Could not find rewriteId filed in InitialHandler! You are using an old proxy or your fork does not have that field?");
            return null;
        }
    }

    @EventHandler(priority=-128)
    public void a(LoginEvent loginEvent) {
        PendingConnection pendingConnection = loginEvent.getConnection();
        String string = pendingConnection.getAddress().getAddress().getHostAddress();
        String string2 = pendingConnection.getName();
        String string3 = string2 + string;
        BaseComponent baseComponent = this.d.a("preLoginPremiumVerification", string2, new String[0]);
        BaseComponent baseComponent2 = this.d.a("preLoginErrorUserNotLoaded", string2, new String[0]);
        if (ah.a().containsKey(string3)) {
            ah.a().put(string3, Boolean.TRUE);
            loginEvent.setReason(baseComponent);
            loginEvent.setCancelled(true);
            return;
        }
        at_0 at_02 = this.g.a(string2).orElse(null);
        String string4 = this.b.c("accessToken");
        InitialHandler initialHandler = (InitialHandler)pendingConnection;
        Handshake handshake = initialHandler.getHandshake();
        if (at_02 != null) {
            UUID uUID;
            UUID uUID2;
            if (at_02.isPremium() && !(uUID2 = at_02.getPremiumId()).equals(uUID = pendingConnection.getUniqueId())) {
                at_02.a((String)null);
                this.a.a(() -> this.c.b(at_02));
                loginEvent.setReason(TextComponent.fromLegacy((String)"[Authorization] Please re-join to the server", (ChatColor)ChatColor.GREEN));
                loginEvent.setCancelled(true);
                return;
            }
            uUID2 = at_02.getUniqueId();
            if (Objects.nonNull(this.h)) {
                this.h.setAccessible(true);
                this.h.set(initialHandler, uUID2);
            }
            if (Objects.nonNull(this.i)) {
                this.i.setAccessible(true);
                this.i.set(initialHandler, uUID2);
            }
            if (!this.e) {
                handshake.setHost(string4);
                handshake.setPort(0);
            }
        } else {
            loginEvent.setReason(baseComponent2);
            loginEvent.setCancelled(true);
        }
    }
}

