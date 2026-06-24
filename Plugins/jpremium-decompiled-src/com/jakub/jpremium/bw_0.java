/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.proxy.Player
 *  com.velocitypowered.api.proxy.ProxyServer
 *  com.velocitypowered.api.proxy.ServerConnection
 *  com.velocitypowered.api.proxy.server.RegisteredServer
 *  net.kyori.adventure.text.Component
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ak_0;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.az;
import com.jakub.jpremium.by_0;
import com.jakub.jpremium.bz_0;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.ServerConnection;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import net.kyori.adventure.text.Component;

/*
 * Renamed from com.jakub.jpremium.bW
 */
public class bw_0 {
    private final JPremiumVelocity a;
    private final ProxyServer b;
    private final bz_0 c;
    private final ak_0 d;
    private final by_0 e;

    public bw_0(JPremiumVelocity jPremiumVelocity) {
        this.b = jPremiumVelocity.g();
        this.c = jPremiumVelocity.a();
        this.d = jPremiumVelocity.l();
        this.e = jPremiumVelocity.c();
        this.a = jPremiumVelocity;
    }

    public RegisteredServer a(List<String> list) {
        if (list.isEmpty()) {
            return null;
        }
        RegisteredServer registeredServer = null;
        while (registeredServer == null && !list.isEmpty()) {
            int n2 = ThreadLocalRandom.current().nextInt(list.size());
            registeredServer = this.b.getServer(list.get(n2)).orElse(null);
            list.remove(n2);
        }
        return registeredServer;
    }

    public void a(at_0 at_02) {
        RegisteredServer registeredServer;
        if (at_02.hasLastServer() && this.c.b("lastServerRedirection")) {
            registeredServer = this.b.getServer(at_02.getLastServer()).orElse(null);
            at_02.e(null);
            if (registeredServer != null) {
                at_02.b(true);
                this.a.a(at_02).createConnectionRequest(registeredServer).fireAndForget();
                return;
            }
        }
        if ((registeredServer = this.c.d("mainServerNames")).isEmpty()) {
            return;
        }
        Player player = this.a.a(at_02);
        if (player == null) {
            return;
        }
        if (registeredServer.contains(((ServerConnection)this.a.a(at_02).getCurrentServer().orElse(null)).getServerInfo().getName())) {
            return;
        }
        RegisteredServer registeredServer2 = this.a((List<String>)registeredServer);
        if (registeredServer2 != null) {
            this.a.a(at_02).createConnectionRequest(registeredServer2).fireAndForget();
        }
    }

    public RegisteredServer b(at_0 at_02) {
        List<String> list = this.c.d("limboServerNames");
        List<String> list2 = this.c.d("mainServerNames");
        if (at_02.isLogged()) {
            if (at_02.hasLastServer() && this.c.b("lastServerRedirection")) {
                RegisteredServer registeredServer = this.b.getServer(at_02.getLastServer()).orElse(null);
                at_02.e(null);
                this.a.a(() -> this.d.b(at_02));
                if (registeredServer != null) {
                    at_02.b(true);
                    return registeredServer;
                }
            }
            if (list2.isEmpty()) {
                return null;
            }
            return this.a(list2);
        }
        if (list.isEmpty()) {
            return null;
        }
        return this.a(list);
    }

    public void a(at_0 at_02, Player player) {
        ServerConnection serverConnection = player.getCurrentServer().orElse(null);
        if (Objects.isNull(serverConnection)) {
            this.a.h().warning("Could not send data to a back-end server for player %s because the player isn't connected to any server!".formatted(at_02.getLastNickname()));
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        String string = at_02.i().name();
        String string2 = at_02.j();
        String string3 = this.c.c("accessToken");
        String string4 = az.c.toJson((Object)at_02);
        try {
            dataOutputStream.writeUTF(Objects.requireNonNull(string3, "accessToken"));
            dataOutputStream.writeUTF(Objects.requireNonNull(string, "state"));
            dataOutputStream.writeUTF(Objects.requireNonNull(string2, "captchaCode"));
            dataOutputStream.writeUTF(Objects.requireNonNull(string4, "extraData"));
            serverConnection.sendPluginMessage(JPremiumVelocity.b, byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            player.disconnect((Component)Component.text((String)"Could not send data to a Spigot server!"));
            throwable.printStackTrace();
        }
    }
}

