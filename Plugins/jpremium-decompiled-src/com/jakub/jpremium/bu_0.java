/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.event.connection.PreLoginEvent
 *  com.velocitypowered.api.event.connection.PreLoginEvent$PreLoginComponentResult
 *  com.velocitypowered.api.network.ProtocolVersion
 *  com.velocitypowered.api.proxy.InboundConnection
 *  com.velocitypowered.api.proxy.Player
 *  com.velocitypowered.api.proxy.ProxyServer
 *  net.kyori.adventure.text.Component
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ab;
import com.jakub.jpremium.ac;
import com.jakub.jpremium.ak_0;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.ay;
import com.jakub.jpremium.az;
import com.jakub.jpremium.bq_0;
import com.jakub.jpremium.by_0;
import com.jakub.jpremium.bz_0;
import com.jakub.jpremium.proxy.api.event.velocity.UserEvent;
import com.jakub.jpremium.proxy.api.resolver.Profile;
import com.jakub.jpremium.proxy.api.resolver.Resolver;
import com.jakub.jpremium.proxy.api.resolver.ResolverException;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.event.connection.PreLoginEvent;
import com.velocitypowered.api.network.ProtocolVersion;
import com.velocitypowered.api.proxy.InboundConnection;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.UUID;
import net.kyori.adventure.text.Component;

/*
 * Renamed from com.jakub.jpremium.bU
 */
public class bu_0
implements Runnable {
    private final JPremiumVelocity a;
    private final ProxyServer b;
    private final bz_0 c;
    private final ak_0 d;
    private final by_0 e;
    private final Resolver f;
    private final PreLoginEvent g;
    private final InboundConnection h;
    private final String i;
    private UUID j;

    public bu_0(JPremiumVelocity jPremiumVelocity, PreLoginEvent preLoginEvent) {
        this.a = jPremiumVelocity;
        this.b = jPremiumVelocity.g();
        this.c = jPremiumVelocity.a();
        this.d = jPremiumVelocity.l();
        this.e = jPremiumVelocity.c();
        this.f = jPremiumVelocity.e();
        this.g = preLoginEvent;
        this.h = preLoginEvent.getConnection();
        this.i = preLoginEvent.getUsername();
    }

    @Override
    public void run() {
        try {
            this.a();
            this.b();
            this.c();
            this.d();
        }
        catch (ac ac2) {
        }
        catch (ab ab2) {
            Component component = this.e.a(ab2.a(), ab2.b(), new String[0]);
            this.g.setResult(PreLoginEvent.PreLoginComponentResult.denied((Component)component));
        }
        catch (Throwable throwable) {
            if (throwable.getCause() != null && throwable.getCause().getCause() instanceof SQLIntegrityConstraintViolationException) {
                Component component = this.e.a("preLoginErrorUniqueIdCollision", this.i, new String[0]);
                this.g.setResult(PreLoginEvent.PreLoginComponentResult.denied((Component)component));
                this.a.h().warning("Could not create a user for " + this.i + " due to UUID collision with an another player! Details: " + throwable.getMessage());
                return;
            }
            Component component = this.e.a("preLoginErrorUserCannotBeLoaded", this.i, new String[0]);
            this.g.setResult(PreLoginEvent.PreLoginComponentResult.denied((Component)component));
            throwable.printStackTrace();
        }
    }

    private void a() {
        if (!az.d(this.c.c("allowedUsernamePattern")).matcher(this.i).matches()) {
            throw new ab("preLoginErrorInvalidNickname");
        }
        Player player = this.b.getPlayer(this.i).orElse(null);
        if (player != null && player.isActive()) {
            throw new ab("preLoginErrorAlreadyOnline");
        }
    }

    private void b() {
        long l2 = System.currentTimeMillis();
        int n2 = this.c.a("automaticUnregisterTime");
        at_0 at_02 = this.d.a(this.i).orElse(null);
        if (at_02 != null && !at_02.isPremium()) {
            if (at_02.isBedrock()) {
                throw new ab("preLoginErrorBedrockUser");
            }
            String string = at_02.getLastNickname();
            Timestamp timestamp = az.a(at_02.getLastSeen());
            Timestamp timestamp2 = new Timestamp(l2 - (long)n2 * 86400000L);
            if (this.i.equals(string)) {
                if (n2 <= 0 || !at_02.isRegistered() || !at_02.hasLastSeen() || timestamp2.before(timestamp)) {
                    this.g.setResult(PreLoginEvent.PreLoginComponentResult.forceOfflineMode());
                    this.a.m().a(at_02);
                    throw new ac();
                }
                at_02.c((String)null);
                at_02.b((String)null);
                at_02.a((Instant)null);
                at_02.f(null);
                at_02.b((Instant)null);
                at_02.g(null);
                at_02.c((Instant)null);
                this.g.setResult(PreLoginEvent.PreLoginComponentResult.forceOfflineMode());
                this.d.b(at_02);
                this.a.a(new UserEvent.Unregister(at_02, null));
                this.a.m().a(at_02);
                throw new ac();
            }
            throw new ab("preLoginErrorInvalidNicknameCases", string);
        }
    }

    private void c() {
        at_0 at_02;
        try {
            this.j = this.f.fetchProfile(this.i).map(Profile::id).orElse(null);
        }
        catch (ResolverException resolverException) {
            this.a.h().warning("Unexpected error occurred during fetching a profile: " + resolverException.getMessage());
            throw new ab("preLoginErrorServersDown");
        }
        at_0 at_03 = this.d.a(this.i).orElse(null);
        at_0 at_04 = at_02 = this.j != null ? (at_0)this.d.b(this.j).orElse(null) : null;
        if (at_03 != null && at_03.isPremium() && (at_02 == null || !at_03.getUniqueId().equals(at_02.getUniqueId()))) {
            at_03.a((String)null);
            this.d.b(at_03);
        }
        if (at_02 != null) {
            Player player;
            String string = at_02.getLastNickname();
            if (this.i.equals(string)) {
                this.g.setResult(PreLoginEvent.PreLoginComponentResult.forceOnlineMode());
                this.a.m().a(at_02);
                throw new ac();
            }
            if (string != null && (player = (Player)this.a.g().getPlayer(string).orElse(null)) != null && player.isActive()) {
                throw new ab("preLoginErrorAlreadyOnline");
            }
            at_02.a(this.i);
            this.d.b(at_02);
            this.g.setResult(PreLoginEvent.PreLoginComponentResult.forceOnlineMode());
            this.a.m().a(at_02);
            throw new ac();
        }
    }

    private void d() {
        boolean bl2 = this.c.b("registerOnWebsite");
        boolean bl3 = this.c.b("registerPremiumUsers");
        boolean bl4 = this.c.b("secondLoginCracked");
        boolean bl5 = this.c.b("detectPremiumUniqueIdsInHandshake");
        ay ay2 = this.c.a(ay.class, "uniqueIdsType");
        UUID uUID = ay2.equals((Object)ay.FIXED) ? UUID.randomUUID() : (ay2.equals((Object)ay.OFFLINE) ? az.a(this.i) : this.j);
        UUID uUID2 = ay2.equals((Object)ay.FIXED) ? UUID.randomUUID() : az.a(this.i);
        String string = this.h.getRemoteAddress().getAddress().getHostAddress();
        if (bl5 && this.e()) {
            this.a(uUID, string);
            throw new ac();
        }
        UUID uUID3 = this.j = bl3 ? this.j : null;
        if (bl2) {
            if (this.j != null) {
                this.a(uUID, string);
                throw new ac();
            }
            throw new ab("preLoginErrorRegisterAtWebsite");
        }
        if (this.j != null) {
            if (bl4) {
                String string2 = this.i + string;
                if (bq_0.a().getIfPresent((Object)string2) != null) {
                    bq_0.a().invalidate((Object)string2);
                    this.a(uUID2);
                } else {
                    bq_0.a().put((Object)string2, bq_0.a);
                    this.g.setResult(PreLoginEvent.PreLoginComponentResult.forceOnlineMode());
                }
                throw new ac();
            }
            this.a(uUID, string);
            throw new ac();
        }
        this.a(uUID2);
        throw new ac();
    }

    private boolean e() {
        return this.g.getConnection().getProtocolVersion().noLessThan((Object)ProtocolVersion.MINECRAFT_1_19_1) && this.g.getUniqueId() != null && this.g.getUniqueId().equals(this.j);
    }

    private void a(UUID uUID, String string) {
        at_0 at_02 = new at_0(uUID);
        at_02.b(this.j);
        at_02.a(this.i);
        at_02.g(string);
        at_02.c(Instant.now());
        this.g.setResult(PreLoginEvent.PreLoginComponentResult.forceOnlineMode());
        this.d.a(at_02);
        this.a.m().a(at_02);
        this.a.a(new UserEvent.Register(at_02, null));
    }

    private void a(UUID uUID) {
        at_0 at_02 = new at_0(uUID);
        at_02.a(this.i);
        this.g.setResult(PreLoginEvent.PreLoginComponentResult.forceOfflineMode());
        this.d.a(at_02);
        this.a.m().a(at_02);
    }
}

