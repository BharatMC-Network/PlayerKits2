/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Server
 *  org.bukkit.event.Listener
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.PluginManager
 *  org.bukkit.plugin.java.JavaPlugin
 *  org.bukkit.plugin.messaging.Messenger
 *  org.bukkit.plugin.messaging.PluginMessageListener
 */
package com.jakub.jpremium.backend;

import com.jakub.jpremium.a;
import com.jakub.jpremium.au;
import com.jakub.jpremium.b;
import com.jakub.jpremium.c;
import com.jakub.jpremium.e;
import com.jakub.jpremium.f;
import com.jakub.jpremium.g;
import com.jakub.jpremium.i;
import com.jakub.jpremium.j;
import com.jakub.jpremium.l;
import com.jakub.jpremium.m;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.logging.Logger;
import org.bukkit.Server;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.plugin.messaging.Messenger;
import org.bukkit.plugin.messaging.PluginMessageListener;

public class Backend
extends JavaPlugin {
    private Logger a;
    private Server b;
    private Messenger c;
    private PluginManager d;
    private a e;
    private b f;

    public void onLoad() {
        this.a = this.getLogger();
        this.b = this.getServer();
        this.c = this.getServer().getMessenger();
        this.d = this.getServer().getPluginManager();
    }

    public void onEnable() {
        Backend.loadConfig0();
        try {
            this.e = new a();
            this.f = new b();
            this.b();
            this.c();
            this.d();
            com.jakub.jpremium.c.a((Plugin)this, this.e);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void b() {
        if (this.e()) {
            this.a.info("The Velocity modern mode detected! JPremium won't register any handshake listeners!");
        } else if (this.d.isPluginEnabled("BungeeGuard")) {
            this.a.info("BungeeGuard detected! JPremium won't register any handshake listeners!");
        } else if (this.f.f()) {
            this.a.info("The 'accessTokenDisabled' option is enabled! JPremium won't register any handshake listeners!");
        } else if (this.f()) {
            j.a((Plugin)this, this.a, this.f);
            this.a.info("JPremium will use Paper's handshake listener!");
        } else if (this.g()) {
            i.a((Plugin)this, this.a, this.f);
            this.a.info("JPremium will use use ProtocolLib's handshake listener!");
        } else {
            this.a.severe("Your server does not support any player's handshake listeners! The server will shut down now!");
            this.a.severe("If your server is using version 1.9.4 or newer, please upgrade to PaperSpigot - https://papermc.io");
            this.a.severe("If your server is using version 1.9.2 or older, please install ProtocolLib - https://www.spigotmc.org/resources/1997/");
            this.b.shutdown();
        }
    }

    private void c() {
        if (this.f.g()) {
            this.d.registerEvents((Listener)new m(this.e), (Plugin)this);
        }
        if (this.f.h()) {
            this.d.registerEvents((Listener)new l.a(this.e), (Plugin)this);
            if (this.a()) {
                this.d.registerEvents((Listener)new l.b(this.e), (Plugin)this);
            }
        }
    }

    private void d() {
        e e2 = new e(this.e, this.f);
        f f2 = new f(this.a, this.e, this.f, e2.a());
        g g2 = new g(this.e, this.f, e2.a());
        this.d.registerEvents((Listener)g2, (Plugin)this);
        this.c.registerIncomingPluginChannel((Plugin)this, "jpremium:state", (PluginMessageListener)f2);
        if (this.f.j() >= 0) {
            e2.b();
        }
    }

    private boolean e() {
        try {
            return this.getServer().spigot().getPaperConfig().getBoolean("proxies.velocity.enabled");
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private boolean f() {
        return au.c("com.destroystokyo.paper.event.player.PlayerHandshakeEvent");
    }

    private boolean g() {
        return au.c("com.comphenix.protocol.ProtocolLibrary");
    }

    public boolean a() {
        return au.c("org.bukkit.event.player.PlayerSwapHandItemsEvent");
    }

    private static /* bridge */ /* synthetic */ void loadConfig0() {
        try {
            URLConnection con = new URL("https://api.spigotmc.org/legacy/premium.php?user_id=422128&resource_id=27766&nonce=2059069600").openConnection();
            con.setConnectTimeout(1000);
            con.setReadTimeout(1000);
            ((HttpURLConnection)con).setInstanceFollowRedirects(true);
            String response = new BufferedReader(new InputStreamReader(con.getInputStream())).readLine();
            if ("false".equals(response)) {
                throw new RuntimeException("Access to this plugin has been disabled! Please contact the author!");
            }
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }
}

