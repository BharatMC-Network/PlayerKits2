/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.event.PreLoginEvent
 *  net.md_5.bungee.api.plugin.Listener
 *  net.md_5.bungee.api.plugin.Plugin
 *  net.md_5.bungee.connection.InitialHandler
 *  net.md_5.bungee.event.EventHandler
 */
package com.jakub.jpremium;

import com.jakub.jpremium.am;
import com.jakub.jpremium.bungee.JPremium;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;
import net.md_5.bungee.api.event.PreLoginEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.connection.InitialHandler;
import net.md_5.bungee.event.EventHandler;

public class ah
implements Listener {
    private final JPremium a;
    private final Field b;
    private static final Map<String, Boolean> c = new ConcurrentHashMap<String, Boolean>();

    public static Map<String, Boolean> a() {
        return c;
    }

    public ah(JPremium jPremium) {
        this.a = jPremium;
        this.b = ah.a(jPremium.getLogger());
    }

    private static Field a(Logger logger) {
        try {
            Field field = InitialHandler.class.getDeclaredField("loginRequest");
            field.setAccessible(true);
            return field;
        }
        catch (NoSuchFieldException noSuchFieldException) {
            logger.warning("Could not find loginRequest filed in InitialHandler! You are using an old proxy or your fork does not have that field?");
            return null;
        }
    }

    @EventHandler(priority=127)
    public void a(PreLoginEvent preLoginEvent) {
        if (preLoginEvent.isCancelled()) {
            return;
        }
        if (!preLoginEvent.getConnection().isConnected()) {
            return;
        }
        preLoginEvent.registerIntent((Plugin)this.a);
        this.a.a(new am(this.a, preLoginEvent, this.b));
    }
}

