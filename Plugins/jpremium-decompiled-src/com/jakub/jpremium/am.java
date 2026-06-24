/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.ProxyServer
 *  net.md_5.bungee.api.chat.BaseComponent
 *  net.md_5.bungee.api.connection.PendingConnection
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 *  net.md_5.bungee.api.event.PreLoginEvent
 *  net.md_5.bungee.api.plugin.Plugin
 *  net.md_5.bungee.protocol.packet.LoginRequest
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ab;
import com.jakub.jpremium.ac;
import com.jakub.jpremium.ah;
import com.jakub.jpremium.ak_0;
import com.jakub.jpremium.aq;
import com.jakub.jpremium.ar;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.ay;
import com.jakub.jpremium.az;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import com.jakub.jpremium.proxy.api.resolver.Profile;
import com.jakub.jpremium.proxy.api.resolver.Resolver;
import com.jakub.jpremium.proxy.api.resolver.ResolverException;
import java.lang.reflect.Field;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.UUID;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.connection.PendingConnection;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.PreLoginEvent;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.protocol.packet.LoginRequest;

public class am
implements Runnable {
    private final JPremium a;
    private final ProxyServer b;
    private final ar c;
    private final ak_0 d;
    private final aq e;
    private final Resolver f;
    private final PreLoginEvent g;
    private final PendingConnection h;
    private final Field i;
    private String j;
    private UUID k;
    private UUID l;

    public am(JPremium jPremium, PreLoginEvent preLoginEvent, Field field) {
        this.a = jPremium;
        this.b = jPremium.getProxy();
        this.c = jPremium.a();
        this.d = jPremium.j();
        this.e = jPremium.c();
        this.f = jPremium.e();
        this.g = preLoginEvent;
        this.h = preLoginEvent.getConnection();
        this.j = this.h.getName();
        this.k = this.h.getUniqueId();
        this.i = field;
    }

    @Override
    public void run() {
        try {
            this.a();
            this.b();
            this.c();
            this.d();
            this.e();
        }
        catch (ac ac2) {
        }
        catch (ab ab2) {
            BaseComponent baseComponent = this.e.a(ab2.a(), ab2.b(), new String[0]);
            this.g.setReason(baseComponent);
            this.g.setCancelled(true);
        }
        catch (Throwable throwable) {
            if (throwable.getCause() != null && throwable.getCause().getCause() instanceof SQLIntegrityConstraintViolationException) {
                BaseComponent baseComponent = this.e.a("preLoginErrorUniqueIdCollision", this.j, new String[0]);
                this.g.setReason(baseComponent);
                this.g.setCancelled(true);
                this.a.getLogger().warning("Could not create a user for " + this.j + " due to UUID collision with an another player! Details: " + throwable.getMessage());
                return;
            }
            BaseComponent baseComponent = this.e.a("preLoginErrorUserCannotBeLoaded", this.j, new String[0]);
            this.g.setReason(baseComponent);
            this.g.setCancelled(true);
            throwable.printStackTrace();
        }
        finally {
            this.g.completeIntent((Plugin)this.a);
        }
    }

    private void a() {
        boolean bl2 = this.c.b("floodgateSupport");
        if (!bl2) {
            return;
        }
        if (this.k != null && this.k.getMostSignificantBits() == 0L) {
            at_0 at_02 = this.d.a(this.k).orElse(null);
            if (at_02 != null) {
                if (!this.j.equals(at_02.getLastNickname())) {
                    at_02.a(this.j);
                    this.d.b(at_02);
                }
                this.a.k().a(at_02);
                throw new ac();
            }
            String string = this.h.getAddress().getAddress().getHostAddress();
            at_0 at_03 = new at_0(this.k);
            at_03.a(this.j);
            at_03.g(string);
            at_03.c(Instant.now());
            this.d.a(at_03);
            this.a.k().a(at_03);
            this.a.a(new UserEvent.Register(at_03, null));
            throw new ac();
        }
    }

    private void b() {
        if (!az.d(this.c.c("allowedUsernamePattern")).matcher(this.j).matches()) {
            throw new ab("preLoginErrorInvalidNickname");
        }
        ProxiedPlayer proxiedPlayer = this.b.getPlayer(this.j);
        if (proxiedPlayer != null && proxiedPlayer.isConnected()) {
            throw new ab("preLoginErrorAlreadyOnline");
        }
    }

    private void c() {
        long l2 = System.currentTimeMillis();
        int n2 = this.c.a("automaticUnregisterTime");
        at_0 at_02 = this.d.a(this.j).orElse(null);
        if (at_02 != null) {
            if (at_02.isBedrock()) {
                throw new ab("preLoginErrorBedrockUser");
            }
            if (!at_02.isPremium()) {
                String string = at_02.getLastNickname();
                Timestamp timestamp = az.a(at_02.getLastSeen());
                Timestamp timestamp2 = new Timestamp(l2 - (long)n2 * 86400000L);
                if (this.j.equals(string)) {
                    if (n2 <= 0 || !at_02.isRegistered() || !at_02.hasLastSeen() || timestamp2.before(timestamp)) {
                        this.h.setOnlineMode(false);
                        this.a.k().a(at_02);
                        throw new ac();
                    }
                    at_02.c((String)null);
                    at_02.b((String)null);
                    at_02.a((Instant)null);
                    at_02.f(null);
                    at_02.b((Instant)null);
                    at_02.g(null);
                    at_02.c((Instant)null);
                    this.h.setOnlineMode(false);
                    this.d.b(at_02);
                    this.a.a(new UserEvent.Unregister(at_02, null));
                    throw new ac();
                }
                throw new ab("preLoginErrorInvalidNicknameCases", string);
            }
            this.h.setOnlineMode(true);
            this.a.k().a(at_02);
            throw new ac();
        }
    }

    private void d() {
        at_0 at_02;
        try {
            this.l = this.f.fetchProfile(this.j).map(Profile::id).orElse(null);
        }
        catch (ResolverException resolverException) {
            this.a.getLogger().warning("Unexpected error occurred during fetching a profile: " + resolverException.getMessage());
            throw new ab("preLoginErrorServersDown");
        }
        at_0 at_03 = at_02 = this.l != null ? (at_0)this.d.b(this.l).orElse(null) : null;
        if (at_02 != null) {
            at_02.a(this.j);
            this.d.b(at_02);
            this.h.setOnlineMode(true);
            this.a.k().a(at_02);
            throw new ac();
        }
    }

    private void e() {
        boolean bl2 = this.c.b("registerOnWebsite");
        boolean bl3 = this.c.b("registerPremiumUsers");
        boolean bl4 = this.c.b("secondLoginCracked");
        boolean bl5 = this.c.b("detectPremiumUniqueIdsInHandshake");
        this.l = bl3 ? this.l : null;
        ay ay2 = this.c.a(ay.class, "uniqueIdsType");
        UUID uUID = ay2.equals((Object)ay.FIXED) ? UUID.randomUUID() : (ay2.equals((Object)ay.OFFLINE) ? az.a(this.j) : this.l);
        UUID uUID2 = ay2.equals((Object)ay.FIXED) ? UUID.randomUUID() : az.a(this.j);
        String string = this.h.getAddress().getAddress().getHostAddress();
        if (bl5 && this.f()) {
            this.a(uUID, string);
            throw new ac();
        }
        if (bl2) {
            if (this.l != null) {
                this.a(uUID, string);
                throw new ac();
            }
            throw new ab("preLoginErrorRegisterAtWebsite");
        }
        if (this.l != null) {
            if (bl4) {
                String string2 = this.j + string;
                if (ah.a().containsKey(string2)) {
                    if (ah.a().get(string2).booleanValue()) {
                        this.a(uUID, string);
                    } else {
                        this.a(uUID2);
                    }
                    ah.a().remove(string2);
                } else {
                    ah.a().put(string2, Boolean.FALSE);
                    this.h.setOnlineMode(true);
                }
                throw new ac();
            }
            this.a(uUID, string);
            throw new ac();
        }
        this.a(uUID2);
        throw new ac();
    }

    private boolean f() {
        if (this.i == null || this.h.getVersion() < 760) {
            return false;
        }
        LoginRequest loginRequest = (LoginRequest)this.i.get(this.h);
        return loginRequest != null && loginRequest.getUuid() != null && loginRequest.getUuid().equals(this.l);
    }

    private void a(UUID uUID, String string) {
        at_0 at_02 = new at_0(uUID);
        at_02.b(this.l);
        at_02.a(this.j);
        at_02.g(string);
        at_02.c(Instant.now());
        this.d.a(at_02);
        this.a.k().a(at_02);
        this.h.setOnlineMode(true);
        this.a.a(new UserEvent.Register(at_02, null));
    }

    private void a(UUID uUID) {
        at_0 at_02 = new at_0(uUID);
        at_02.a(this.j);
        this.d.a(at_02);
        this.a.k().a(at_02);
        this.h.setOnlineMode(false);
    }
}

