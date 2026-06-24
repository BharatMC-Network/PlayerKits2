/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  com.google.inject.Inject
 *  com.velocitypowered.api.command.Command
 *  com.velocitypowered.api.command.CommandManager
 *  com.velocitypowered.api.event.EventManager
 *  com.velocitypowered.api.event.Subscribe
 *  com.velocitypowered.api.event.proxy.ProxyInitializeEvent
 *  com.velocitypowered.api.event.proxy.ProxyShutdownEvent
 *  com.velocitypowered.api.plugin.Plugin
 *  com.velocitypowered.api.proxy.Player
 *  com.velocitypowered.api.proxy.ProxyServer
 *  com.velocitypowered.api.proxy.messages.ChannelIdentifier
 *  com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier
 *  org.slf4j.Logger
 */
package com.jakub.jpremium.velocity;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.google.inject.Inject;
import com.jakub.jpremium.ab_0;
import com.jakub.jpremium.ac_0;
import com.jakub.jpremium.ae_0;
import com.jakub.jpremium.af_0;
import com.jakub.jpremium.ai_0;
import com.jakub.jpremium.aj_0;
import com.jakub.jpremium.ak_0;
import com.jakub.jpremium.ao_0;
import com.jakub.jpremium.ap_0;
import com.jakub.jpremium.aq_0;
import com.jakub.jpremium.ar_0;
import com.jakub.jpremium.as;
import com.jakub.jpremium.as_0;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.aw_0;
import com.jakub.jpremium.ax;
import com.jakub.jpremium.ax_0;
import com.jakub.jpremium.az;
import com.jakub.jpremium.az_0;
import com.jakub.jpremium.ba;
import com.jakub.jpremium.ba_0;
import com.jakub.jpremium.bb;
import com.jakub.jpremium.bb_0;
import com.jakub.jpremium.bc;
import com.jakub.jpremium.bc_0;
import com.jakub.jpremium.bd;
import com.jakub.jpremium.bd_0;
import com.jakub.jpremium.be;
import com.jakub.jpremium.be_0;
import com.jakub.jpremium.bf;
import com.jakub.jpremium.bf_0;
import com.jakub.jpremium.bg;
import com.jakub.jpremium.bg_0;
import com.jakub.jpremium.bh;
import com.jakub.jpremium.bh_0;
import com.jakub.jpremium.bi;
import com.jakub.jpremium.bi_0;
import com.jakub.jpremium.bj;
import com.jakub.jpremium.bj_0;
import com.jakub.jpremium.bk;
import com.jakub.jpremium.bk_0;
import com.jakub.jpremium.bl;
import com.jakub.jpremium.bl_0;
import com.jakub.jpremium.bm;
import com.jakub.jpremium.bm_0;
import com.jakub.jpremium.bn;
import com.jakub.jpremium.bn_0;
import com.jakub.jpremium.bo;
import com.jakub.jpremium.bo_0;
import com.jakub.jpremium.bp_0;
import com.jakub.jpremium.bq;
import com.jakub.jpremium.bq_0;
import com.jakub.jpremium.br;
import com.jakub.jpremium.br_0;
import com.jakub.jpremium.bs;
import com.jakub.jpremium.bs_0;
import com.jakub.jpremium.bt;
import com.jakub.jpremium.bt_0;
import com.jakub.jpremium.bu;
import com.jakub.jpremium.bv;
import com.jakub.jpremium.bv_0;
import com.jakub.jpremium.bw;
import com.jakub.jpremium.bw_0;
import com.jakub.jpremium.bx;
import com.jakub.jpremium.bx_0;
import com.jakub.jpremium.by;
import com.jakub.jpremium.by_0;
import com.jakub.jpremium.bz;
import com.jakub.jpremium.bz_0;
import com.jakub.jpremium.library.com.warrenstrange.googleauth.GoogleAuthenticator;
import com.jakub.jpremium.library.org.bstats.velocity.Metrics;
import com.jakub.jpremium.proxy.api.JPremiumApi;
import com.jakub.jpremium.proxy.api.resolver.CustomResolverProvider;
import com.jakub.jpremium.proxy.api.resolver.Resolver;
import com.velocitypowered.api.command.Command;
import com.velocitypowered.api.command.CommandManager;
import com.velocitypowered.api.event.EventManager;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.event.proxy.ProxyShutdownEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.messages.ChannelIdentifier;
import com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.util.EnumSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import org.slf4j.Logger;

@Plugin(id="jpremium", name="JPremium", version="CLEARED-1.26.0", authors={"Jakubson"}, description="A modern authentication plugin for Minecraft proxy servers.", url="https://builtbybit.com/resources/jpremium.17227/")
public class JPremiumVelocity
implements af_0 {
    public static final Path a = Paths.get("plugins/jpremium", new String[0]);
    private static final Path c = Paths.get("resources/proxy", new String[0]);
    public static final ChannelIdentifier b = MinecraftChannelIdentifier.create((String)"jpremium", (String)"state");
    private bz_0 d;
    private bz_0 e;
    private by_0 f;
    private bw_0 g;
    private Resolver h;
    private GoogleAuthenticator i;
    private bx_0 j;
    private static bv_0 k;
    private final java.util.logging.Logger l;
    private final ProxyServer m;
    private final Metrics.Factory n;
    private ExecutorService o;
    private Set<String> p;
    private String q;
    private ae_0 r;
    private Logger s;
    private ab_0 t;
    private ak_0 u;
    private final as_0 v = new as_0();

    public bz_0 a() {
        return this.d;
    }

    public bz_0 b() {
        return this.e;
    }

    public by_0 c() {
        return this.f;
    }

    public bw_0 d() {
        return this.g;
    }

    public Resolver e() {
        return this.h;
    }

    public GoogleAuthenticator f() {
        return this.i;
    }

    public ProxyServer g() {
        return this.m;
    }

    public java.util.logging.Logger h() {
        return this.l;
    }

    public Set<String> i() {
        return this.p;
    }

    public String j() {
        return this.q;
    }

    public ab_0 k() {
        return this.t;
    }

    public ak_0 l() {
        return this.u;
    }

    public as_0 m() {
        return this.v;
    }

    public void a(Runnable runnable) {
        this.o.execute(runnable);
    }

    public void a(Runnable runnable, long l2, TimeUnit timeUnit) {
        this.m.getScheduler().buildTask((Object)this, runnable).delay(l2, timeUnit).repeat(l2, timeUnit).schedule();
    }

    public void b(Runnable runnable, long l2, TimeUnit timeUnit) {
        this.m.getScheduler().buildTask((Object)this, runnable).delay(l2, timeUnit).schedule();
    }

    public <T> void a(T t2) {
        this.a(() -> this.m.getEventManager().fireAndForget(t2));
    }

    public String[] a(String string) {
        return this.d.d(string.concat("CommandAliases")).toArray(new String[0]);
    }

    @Inject
    public JPremiumVelocity(java.util.logging.Logger logger, Logger logger2, ProxyServer proxyServer, Metrics.Factory factory) {
        this.s = logger2;
        this.l = logger;
        this.m = proxyServer;
        this.n = factory;
    }

    @Subscribe
    public void a(ProxyInitializeEvent proxyInitializeEvent) {
        this.o = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors() + 1, new ThreadFactoryBuilder().setNameFormat("JPremium Async Task Executor #%d").build());
        this.l.info("JPremium is enabling...");
        try {
            this.j = new bx_0(this);
            if (!this.j.a()) {
                return;
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        try {
            this.r = new ae_0(a, this.s, this);
            this.r.a();
            this.r.b(EnumSet.of(ac_0.JAKARTA_MAIL, ac_0.JAKARTA_ACTIVATION, ac_0.CAFFEINE_CACHE));
            this.d = new bz_0(this, "configuration.yml");
            this.e = new bz_0(this, "messages.yml");
            this.d.a();
            this.e.a();
            if (!this.n()) {
                return;
            }
            this.t = this.a(this.d);
            this.u = this.a(this.d, this.t);
            as.a(this.d.a("recoveringPasswordDelay"), this.d.a("addressBanDuration"));
            if (this.d.b("useLegacyResolver") && this.d.b("useBackupServer")) {
                if (this.d.b("useBackupServer-IKnowWhatIamDoing")) {
                    this.l.warning("YOU ENABLED useBackupServer AND useBackupServer-IKnowWhatIamDoing OPTIONS, BUT THE BACKUP SERVER IS DEPRECATED!");
                    this.l.warning("YOU ENABLED IT AT YOUR OWN RISK! PREMIUM PLAYERS MAY BE DUPLICATED!");
                } else {
                    this.l.warning("* * * * * * * * * * * * * * * * * * *");
                    this.l.warning(" ");
                    this.l.warning(" YOU ENABLED useBackupServer OPTION, BUT IT'S DEPRECATED!");
                    this.l.warning(" IT IS HIGHLY RECOMMENDED TO DISABLE IT!");
                    this.l.warning(" IT WILL NOT WORK UNLESS YOU ADD A NEW OPTION (useBackupServer-IKnowWhatIamDoing: true) TO THE JPREMIUM CONFIGURATION");
                    this.l.warning(" ");
                    this.l.warning("* * * * * * * * * * * * * * * * * * *");
                }
            }
            this.o();
            this.p();
            this.f = new by_0(this);
            this.g = new bw_0(this);
            this.h = CustomResolverProvider.getResolver().orElseGet(() -> {
                this.l.info("Using the default resolver for fetching premium profiles.");
                return new ai_0(az.c);
            });
            this.i = new GoogleAuthenticator();
            k = new bv_0(this);
            JPremiumApi.setApp(k);
        }
        catch (Throwable throwable) {
            this.l.severe("Could not load JPremium assets!");
            throwable.printStackTrace();
            this.m.shutdown();
            return;
        }
        EventManager eventManager = this.m.getEventManager();
        CommandManager commandManager = this.m.getCommandManager();
        eventManager.register((Object)this, (Object)new bq_0(this));
        eventManager.register((Object)this, (Object)new bn_0(this));
        eventManager.register((Object)this, (Object)new bp_0(this));
        eventManager.register((Object)this, (Object)new br_0(this));
        eventManager.register((Object)this, (Object)new bj_0(this));
        eventManager.register((Object)this, (Object)new bl_0(this));
        eventManager.register((Object)this, (Object)new bk_0(this));
        eventManager.register((Object)this, (Object)new bo_0(this));
        eventManager.register((Object)this, (Object)new bt_0(this));
        eventManager.register((Object)this, (Object)new bs_0(this));
        eventManager.register((Object)this, (Object)new bm_0(this));
        new bi(this).c();
        new bk(this).c();
        new bo(this).c();
        new bj(this).c();
        new be(this).c();
        new bn(this).c();
        new bh(this).c();
        new bb(this).c();
        new bf(this).c();
        new ba(this).c();
        new az_0(this).c();
        new bg(this).c();
        new bl(this).c();
        new bd(this).c();
        new bm(this).c();
        if (this.d.b("riskyCommandsConfirmation")) {
            new bc(this).c();
        }
        new by(this).c();
        new bc_0(this).c();
        new bg_0(this).c();
        new ba_0(this).c();
        new bu(this).c();
        new bf_0(this).c();
        new bx(this).c();
        new bs(this).c();
        new bv(this).c();
        new br(this).c();
        new bq(this).c();
        new bw(this).c();
        new bd_0(this).c();
        new bt(this).c();
        new be_0(this).c();
        new bh_0(this).c();
        new bi_0(this).c();
        new bb_0(this).c();
        new bz(this).c();
        commandManager.register("jreload", (Command)new aw_0(this), new String[0]);
        commandManager.register("jpremium", (Command)new ax_0(this), new String[]{"jvelocity"});
        this.m.getChannelRegistrar().register(new ChannelIdentifier[]{b});
        Metrics metrics = this.n.make(this, 24702);
        this.l.info("JPremium has been enabled!");
    }

    @Subscribe
    public void a(ProxyShutdownEvent proxyShutdownEvent) {
        this.l.info("JPremium is disabling...");
        if (this.u != null) {
            this.u.b();
        }
        this.o.shutdown();
        try {
            if (!this.o.awaitTermination(800L, TimeUnit.MILLISECONDS)) {
                this.o.shutdownNow();
            }
        }
        catch (InterruptedException interruptedException) {
            this.o.shutdownNow();
        }
        this.r.b();
        this.l.info("JPremium has been disabled!");
    }

    public boolean n() {
        String string = this.d.c("accessToken");
        if (string.equals("{{ACCESS_TOKEN}}")) {
            String string2 = az.a(32);
            Path path = a.resolve("configuration.yml");
            String string3 = Files.readString(path);
            string3 = string3.replace("{{ACCESS_TOKEN}}", string2);
            Files.writeString(path, (CharSequence)string3, new OpenOption[0]);
            this.d.a();
            this.l.severe("* * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *");
            this.l.severe("It seems it is your first time you have used JPremium and you have not configured it yet!");
            this.l.severe("You need to install JPremium correctly so that your server can run!");
            this.l.severe("Please follow this wiki page: https://github.com/Jakubson/JPremiumCleared/wiki#first-installation");
            this.l.severe("If you have troubles with installation, you can contact with the author: https://www.spigotmc.org/conversations/add?to=Jakubson");
            this.l.severe("* * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *");
            this.m.shutdown();
            return false;
        }
        return true;
    }

    public void o() {
        this.p = Set.copyOf(Files.readAllLines(this.b("passwords.txt")));
    }

    public void p() {
        this.q = Files.readString(this.b("recovery.html"));
    }

    public Path b(String string) {
        Path path;
        block8: {
            Path path2 = c.resolve(string);
            path = a.resolve(string);
            if (Files.notExists(path, new LinkOption[0])) {
                Files.createDirectories(path.getParent(), new FileAttribute[0]);
                try (InputStream inputStream = this.getClass().getClassLoader().getResourceAsStream(path2.toString().replace("\\", "/"));){
                    if (inputStream != null) {
                        Files.copy(inputStream, path, new CopyOption[0]);
                        break block8;
                    }
                    throw new IOException(string + " does not exists!");
                }
            }
        }
        return path;
    }

    public Player a(at_0 at_02) {
        return this.g().getPlayer(at_02.getUniqueId()).orElse(null);
    }

    private ab_0 a(bz_0 bz_02) {
        ab_0 ab_02 = new ab_0();
        ab_02.a("%s:%d".formatted(bz_02.c("storageHost"), bz_02.a("storagePort")));
        ab_02.b(bz_02.c("storageUser"));
        ab_02.c(bz_02.c("storagePassword"));
        ab_02.d(bz_02.c("storageDatabase"));
        ab_02.a(bz_02.a("connectionPoolSize"));
        ab_02.c(bz_02.a("connectionPoolIdle"));
        ab_02.e(bz_02.a("connectionPoolTimeout"));
        ab_02.b(bz_02.a("connectionPoolLifetime"));
        ab_02.d(bz_02.a("connectionKeepAliveTime"));
        ab_02.a(bz_02.d("storageProperties").stream().map(string -> string.split("=")).collect(Collectors.toMap(stringArray -> stringArray[0], stringArray -> stringArray[1])));
        return ab_02;
    }

    private ak_0 a(bz_0 bz_02, ab_0 ab_02) {
        ax ax2 = bz_02.a(ax.class, "storageType", ax.MYSQL);
        aj_0 aj_02 = switch (ax2) {
            default -> throw new IncompatibleClassChangeError();
            case ax.SQLITE -> new aj_0(new ar_0(a.resolve("database.db"), this.r));
            case ax.MYSQL -> {
                this.r.b(Set.of(ac_0.HIKARI_CP, ac_0.MYSQL_DRIVER));
                yield new aj_0(new ap_0(ab_02));
            }
            case ax.MARIADB -> {
                this.r.b(Set.of(ac_0.HIKARI_CP, ac_0.MARIADB_DRIVER));
                yield new aj_0(new ao_0(ab_02));
            }
            case ax.POSTGRESQL -> {
                this.r.b(Set.of(ac_0.HIKARI_CP, ac_0.POSTGRESQL_DRIVER));
                yield new aj_0(new aq_0(ab_02));
            }
        };
        aj_02.a();
        return aj_02;
    }

    @Override
    public void a(Path path) {
        this.m.getPluginManager().addToClasspath((Object)this, path);
    }
}

