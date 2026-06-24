/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.ProxyServer
 *  net.md_5.bungee.api.chat.TextComponent
 *  net.md_5.bungee.api.config.ServerInfo
 *  net.md_5.bungee.api.connection.PendingConnection
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 *  net.md_5.bungee.api.connection.Server
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ak_0;
import com.jakub.jpremium.aq;
import com.jakub.jpremium.ar;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.az;
import com.jakub.jpremium.bungee.JPremium;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.net.InetSocketAddress;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.PendingConnection;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.connection.Server;

public class ao {
    private final JPremium a;
    private final ProxyServer b;
    private final ar c;
    private final ak_0 d;
    private final aq e;

    public ao(JPremium jPremium) {
        this.a = jPremium;
        this.b = jPremium.getProxy();
        this.c = jPremium.a();
        this.d = jPremium.j();
        this.e = jPremium.c();
    }

    public ServerInfo a(List<String> list) {
        if (list.isEmpty()) {
            return null;
        }
        ServerInfo serverInfo = null;
        while (serverInfo == null && !list.isEmpty()) {
            int n2 = ThreadLocalRandom.current().nextInt(list.size());
            serverInfo = this.b.getServerInfo(list.get(n2));
            list.remove(n2);
        }
        return serverInfo;
    }

    public void a(at_0 at_02) {
        ProxiedPlayer proxiedPlayer;
        Object object;
        if (Objects.nonNull(at_02.a())) {
            object = this.a.a(at_02);
            if (object.getServer().getInfo().getName().equals(at_02.a())) {
                return;
            }
            proxiedPlayer = this.b.getServerInfo(at_02.a());
            if (Objects.nonNull(proxiedPlayer)) {
                at_02.h(null);
                object.connect((ServerInfo)proxiedPlayer);
                return;
            }
        }
        if (at_02.hasLastServer() && this.c.b("lastServerRedirection")) {
            object = this.b.getServerInfo(at_02.getLastServer());
            at_02.e(null);
            if (object != null) {
                this.e.a(at_02, "lastServerRedirection", new String[0]);
                this.a.a(at_02).connect((ServerInfo)object);
                return;
            }
        }
        if ((object = this.c.d("mainServerNames")).isEmpty()) {
            return;
        }
        proxiedPlayer = this.a.a(at_02);
        if (proxiedPlayer == null) {
            return;
        }
        if (object.contains(proxiedPlayer.getServer().getInfo().getName())) {
            return;
        }
        ServerInfo serverInfo = this.a((List<String>)object);
        if (serverInfo != null) {
            proxiedPlayer.connect(serverInfo);
        }
    }

    public ServerInfo a(at_0 at_02, ServerInfo serverInfo) {
        List<String> list = this.c.d("limboServerNames");
        List<String> list2 = this.c.d("mainServerNames");
        if (at_02.isLogged()) {
            if (at_02.hasLastServer() && this.c.b("lastServerRedirection")) {
                ServerInfo serverInfo2 = this.b.getServerInfo(at_02.getLastServer());
                at_02.e(null);
                this.a.a(() -> this.d.b(at_02));
                if (serverInfo2 != null) {
                    at_02.b(true);
                    return serverInfo2;
                }
            }
            if (list2.isEmpty()) {
                return null;
            }
            if (this.b(at_02, serverInfo)) {
                return serverInfo;
            }
            return this.a(list2);
        }
        if (list.isEmpty()) {
            return null;
        }
        if (this.b(at_02, serverInfo)) {
            at_02.h(serverInfo.getName());
        }
        return this.a(list);
    }

    private boolean b(at_0 at_02, ServerInfo serverInfo) {
        PendingConnection pendingConnection = this.a.a(at_02).getPendingConnection();
        InetSocketAddress inetSocketAddress = pendingConnection.getVirtualHost();
        if (inetSocketAddress != null) {
            String string = (String)pendingConnection.getListener().getForcedHosts().get(inetSocketAddress.getHostString());
            return string != null && string.equals(serverInfo.getName());
        }
        return false;
    }

    public void a(at_0 at_02, Server server) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        ProxiedPlayer proxiedPlayer = this.a.a(at_02);
        if (proxiedPlayer == null) {
            this.a.getLogger().warning("Could not send data to a back-end server for player %s due to missing player!".formatted(at_02.getLastNickname()));
            return;
        }
        String string = at_02.i().name();
        String string2 = at_02.j();
        String string3 = this.c.c("accessToken");
        String string4 = az.c.toJson((Object)at_02);
        try {
            dataOutputStream.writeUTF(Objects.requireNonNull(string3, "accessToken"));
            dataOutputStream.writeUTF(Objects.requireNonNull(string, "state"));
            dataOutputStream.writeUTF(Objects.requireNonNull(string2, "captchaCode"));
            dataOutputStream.writeUTF(Objects.requireNonNull(string4, "extraData"));
            server.sendData("jpremium:state", byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            proxiedPlayer.disconnect(TextComponent.fromLegacy((String)"Could not send data to a Spigot server!"));
            throwable.printStackTrace();
        }
    }
}

