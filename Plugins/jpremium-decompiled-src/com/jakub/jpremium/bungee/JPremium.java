/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  net.md_5.bungee.api.ProxyServer
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 *  net.md_5.bungee.api.plugin.Command
 *  net.md_5.bungee.api.plugin.Event
 *  net.md_5.bungee.api.plugin.Listener
 *  net.md_5.bungee.api.plugin.Plugin
 *  net.md_5.bungee.api.plugin.PluginManager
 *  net.md_5.bungee.api.scheduler.TaskScheduler
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 */
package com.jakub.jpremium.bungee;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.jakub.jpremium.P;
import com.jakub.jpremium.a_0;
import com.jakub.jpremium.aa;
import com.jakub.jpremium.ab_0;
import com.jakub.jpremium.ac_0;
import com.jakub.jpremium.ad;
import com.jakub.jpremium.ae;
import com.jakub.jpremium.ae_0;
import com.jakub.jpremium.af;
import com.jakub.jpremium.af_0;
import com.jakub.jpremium.ag;
import com.jakub.jpremium.ah;
import com.jakub.jpremium.ah_0;
import com.jakub.jpremium.ai;
import com.jakub.jpremium.ai_0;
import com.jakub.jpremium.aj;
import com.jakub.jpremium.aj_0;
import com.jakub.jpremium.ak;
import com.jakub.jpremium.ak_0;
import com.jakub.jpremium.al;
import com.jakub.jpremium.an;
import com.jakub.jpremium.ao;
import com.jakub.jpremium.ao_0;
import com.jakub.jpremium.ap;
import com.jakub.jpremium.ap_0;
import com.jakub.jpremium.aq;
import com.jakub.jpremium.aq_0;
import com.jakub.jpremium.ar;
import com.jakub.jpremium.ar_0;
import com.jakub.jpremium.as;
import com.jakub.jpremium.as_0;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.ax;
import com.jakub.jpremium.az;
import com.jakub.jpremium.b_0;
import com.jakub.jpremium.c_0;
import com.jakub.jpremium.d_0;
import com.jakub.jpremium.e_0;
import com.jakub.jpremium.f_0;
import com.jakub.jpremium.g_0;
import com.jakub.jpremium.i_0;
import com.jakub.jpremium.j_0;
import com.jakub.jpremium.k_0;
import com.jakub.jpremium.l_0;
import com.jakub.jpremium.library.com.warrenstrange.googleauth.GoogleAuthenticator;
import com.jakub.jpremium.library.org.bstats.bungeecord.Metrics;
import com.jakub.jpremium.m_0;
import com.jakub.jpremium.n_0;
import com.jakub.jpremium.o;
import com.jakub.jpremium.o_0;
import com.jakub.jpremium.p_0;
import com.jakub.jpremium.proxy.api.JPremiumApi;
import com.jakub.jpremium.proxy.api.resolver.CustomResolverProvider;
import com.jakub.jpremium.proxy.api.resolver.Resolver;
import com.jakub.jpremium.q_0;
import com.jakub.jpremium.r;
import com.jakub.jpremium.r_0;
import com.jakub.jpremium.s;
import com.jakub.jpremium.s_0;
import com.jakub.jpremium.t;
import com.jakub.jpremium.t_0;
import com.jakub.jpremium.u;
import com.jakub.jpremium.u_0;
import com.jakub.jpremium.v;
import com.jakub.jpremium.v_0;
import com.jakub.jpremium.w;
import com.jakub.jpremium.w_0;
import com.jakub.jpremium.x;
import com.jakub.jpremium.x_0;
import com.jakub.jpremium.y;
import com.jakub.jpremium.y_0;
import com.jakub.jpremium.z;
import com.jakub.jpremium.z_0;
import java.net.MalformedURLException;
import java.net.URLClassLoader;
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
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Command;
import net.md_5.bungee.api.plugin.Event;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.api.plugin.PluginManager;
import net.md_5.bungee.api.scheduler.TaskScheduler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JPremium
extends Plugin
implements af_0 {
    private static final Logger b = LoggerFactory.getLogger(JPremium.class);
    public static final Path a = Paths.get("plugins/JPremium", new String[0]);
    private static final Path c = Paths.get("resources/proxy", new String[0]);
    private ar d;
    private ar e;
    private aq f;
    private ao g;
    private Resolver h;
    private GoogleAuthenticator i;
    private ap j;
    private static an k;
    private java.util.logging.Logger l;
    private ProxyServer m;
    private PluginManager n;
    private TaskScheduler o;
    private ExecutorService p;
    private Set<String> q;
    private String r;
    private ae_0 s;
    private ab_0 t;
    private ak_0 u;
    private final as_0 v = new as_0();
    private ah_0 w;

    public ar a() {
        return this.d;
    }

    public ar b() {
        return this.e;
    }

    public aq c() {
        return this.f;
    }

    public ao d() {
        return this.g;
    }

    public Resolver e() {
        return this.h;
    }

    public GoogleAuthenticator f() {
        return this.i;
    }

    public Set<String> g() {
        return this.q;
    }

    public String h() {
        return this.r;
    }

    public ab_0 i() {
        return this.t;
    }

    public ak_0 j() {
        return this.u;
    }

    public as_0 k() {
        return this.v;
    }

    public void a(Runnable runnable) {
        this.p.execute(runnable);
    }

    public void a(Runnable runnable, long l2, TimeUnit timeUnit) {
        this.o.schedule((Plugin)this, runnable, l2, l2, timeUnit);
    }

    public void b(Runnable runnable, long l2, TimeUnit timeUnit) {
        this.o.schedule((Plugin)this, runnable, l2, timeUnit);
    }

    public <T extends Event> void a(T t2) {
        this.a(() -> this.n.callEvent(t2));
    }

    public String[] a(String string) {
        return this.d.d(string.concat("CommandAliases")).toArray(new String[0]);
    }

    public void onEnable() {
        this.l = this.getLogger();
        this.m = this.getProxy();
        this.n = this.m.getPluginManager();
        this.o = this.m.getScheduler();
        this.p = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors() + 1, new ThreadFactoryBuilder().setNameFormat("JPremium Async Task Executor #%d").build());
        this.l.info("JPremium is enabling...");
        try {
            this.j = new ap(this);
            if (!this.j.a()) {
                return;
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        try {
            this.w = ah_0.a((URLClassLoader)this.getClass().getClassLoader());
            this.s = new ae_0(a, b, this);
            this.s.a();
            this.s.b(EnumSet.of(ac_0.JAKARTA_MAIL, ac_0.JAKARTA_ACTIVATION, ac_0.CAFFEINE_CACHE));
            this.d = new ar(this, "configuration.yml");
            this.e = new ar(this, "messages.yml");
            this.d.a();
            this.e.a();
            if (!this.l()) {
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
            this.m();
            this.n();
            this.f = new aq(this);
            this.g = new ao(this);
            this.h = CustomResolverProvider.getResolver().orElseGet(() -> {
                this.l.info("Using the default resolver for fetching premium profiles.");
                return new ai_0(az.c);
            });
            this.i = new GoogleAuthenticator();
            k = new an(this);
            JPremiumApi.setApp(k);
        }
        catch (Throwable throwable) {
            this.l.severe("Could not load JPremium assets!");
            throwable.printStackTrace();
            this.m.stop();
            return;
        }
        if (this.n.getPlugin("BungeeGuard") != null) {
            this.l.info("BungeeGuard detected! JPremium won't add the access token to the player's handshake!");
        } else if (this.d.b("accessTokenDisabled")) {
            this.l.info("The 'accessTokenDisabled' option is enabled! JPremium won't add the access token to the player's handshake!");
        }
        this.n.registerListener((Plugin)this, (Listener)new ah(this));
        this.n.registerListener((Plugin)this, (Listener)new af(this));
        this.n.registerListener((Plugin)this, (Listener)new ag(this));
        this.n.registerListener((Plugin)this, (Listener)new ae(this));
        this.n.registerListener((Plugin)this, (Listener)new ai(this));
        this.n.registerListener((Plugin)this, (Listener)new aj(this));
        this.n.registerListener((Plugin)this, (Listener)new ak(this));
        this.n.registerListener((Plugin)this, (Listener)new ad(this));
        this.n.registerListener((Plugin)this, (Listener)new al(this));
        this.n.registerCommand((Plugin)this, (Command)new a_0(this));
        this.n.registerCommand((Plugin)this, (Command)new c_0(this));
        this.n.registerCommand((Plugin)this, (Command)new g_0(this));
        this.n.registerCommand((Plugin)this, (Command)new t(this));
        this.n.registerCommand((Plugin)this, (Command)new x(this));
        this.n.registerCommand((Plugin)this, (Command)new b_0(this));
        this.n.registerCommand((Plugin)this, (Command)new w(this));
        this.n.registerCommand((Plugin)this, (Command)new f_0(this));
        this.n.registerCommand((Plugin)this, (Command)new z(this));
        this.n.registerCommand((Plugin)this, (Command)new s(this));
        this.n.registerCommand((Plugin)this, (Command)new d_0(this));
        this.n.registerCommand((Plugin)this, (Command)new v(this));
        this.n.registerCommand((Plugin)this, (Command)new r(this));
        this.n.registerCommand((Plugin)this, (Command)new y(this));
        this.n.registerCommand((Plugin)this, (Command)new e_0(this));
        if (this.d.b("riskyCommandsConfirmation")) {
            this.n.registerCommand((Plugin)this, (Command)new u(this));
        }
        this.n.registerCommand((Plugin)this, (Command)new q_0(this));
        this.n.registerCommand((Plugin)this, (Command)new u_0(this));
        this.n.registerCommand((Plugin)this, (Command)new y_0(this));
        this.n.registerCommand((Plugin)this, (Command)new k_0(this));
        this.n.registerCommand((Plugin)this, (Command)new n_0(this));
        this.n.registerCommand((Plugin)this, (Command)new s_0(this));
        this.n.registerCommand((Plugin)this, (Command)new m_0(this));
        this.n.registerCommand((Plugin)this, (Command)new x_0(this));
        this.n.registerCommand((Plugin)this, (Command)new P(this));
        this.n.registerCommand((Plugin)this, (Command)new j_0(this));
        this.n.registerCommand((Plugin)this, (Command)new v_0(this));
        this.n.registerCommand((Plugin)this, (Command)new l_0(this));
        this.n.registerCommand((Plugin)this, (Command)new w_0(this));
        this.n.registerCommand((Plugin)this, (Command)new i_0(this));
        this.n.registerCommand((Plugin)this, (Command)new o_0(this));
        this.n.registerCommand((Plugin)this, (Command)new z_0(this));
        this.n.registerCommand((Plugin)this, (Command)new aa(this));
        this.n.registerCommand((Plugin)this, (Command)new t_0(this));
        this.n.registerCommand((Plugin)this, (Command)new r_0(this));
        this.n.registerCommand((Plugin)this, (Command)new o(this));
        this.n.registerCommand((Plugin)this, (Command)new p_0(this));
        this.m.registerChannel("jpremium:state");
        new Metrics(this, 7905);
        this.l.info("JPremium has been enabled!");
    }

    public void onDisable() {
        this.l.info("JPremium is disabling...");
        if (this.u != null) {
            this.u.b();
        }
        this.p.shutdown();
        try {
            if (!this.p.awaitTermination(800L, TimeUnit.MILLISECONDS)) {
                this.p.shutdownNow();
            }
        }
        catch (InterruptedException interruptedException) {
            this.p.shutdownNow();
        }
        this.l.info("JPremium has been disabled!");
    }

    public boolean l() {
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
            this.m.stop();
            return false;
        }
        return true;
    }

    public void m() {
        this.q = Set.copyOf(Files.readAllLines(this.b("passwords.txt")));
    }

    public void n() {
        this.r = Files.readString(this.b("recovery.html"));
    }

    public Path b(String string) {
        Path path = c.resolve(string);
        Path path2 = a.resolve(string);
        if (Files.notExists(path2, new LinkOption[0])) {
            Files.createDirectories(path2.getParent(), new FileAttribute[0]);
            Files.copy(this.getResourceAsStream(path.toString().replace("\\", "/")), path2, new CopyOption[0]);
        }
        return path2;
    }

    public ProxiedPlayer a(at_0 at_02) {
        return this.m.getPlayer(at_02.getUniqueId());
    }

    private ab_0 a(ar ar2) {
        ab_0 ab_02 = new ab_0();
        ab_02.a("%s:%d".formatted(ar2.c("storageHost"), ar2.a("storagePort")));
        ab_02.b(ar2.c("storageUser"));
        ab_02.c(ar2.c("storagePassword"));
        ab_02.d(ar2.c("storageDatabase"));
        ab_02.a(ar2.a("connectionPoolSize"));
        ab_02.c(ar2.a("connectionPoolIdle"));
        ab_02.e(ar2.a("connectionPoolTimeout"));
        ab_02.b(ar2.a("connectionPoolLifetime"));
        ab_02.d(ar2.a("connectionKeepAliveTime"));
        ab_02.a(ar2.d("storageProperties").stream().map(string -> string.split("=")).collect(Collectors.toMap(stringArray -> stringArray[0], stringArray -> stringArray[1])));
        return ab_02;
    }

    private ak_0 a(ar ar2, ab_0 ab_02) {
        ax ax2 = ar2.a(ax.class, "storageType", ax.MYSQL);
        aj_0 aj_02 = switch (ax2) {
            default -> throw new IncompatibleClassChangeError();
            case ax.SQLITE -> new aj_0(new ar_0(a.resolve("database.db"), this.s));
            case ax.MYSQL -> {
                this.s.b(EnumSet.of(ac_0.HIKARI_CP, ac_0.MYSQL_DRIVER));
                yield new aj_0(new ap_0(ab_02));
            }
            case ax.MARIADB -> {
                this.s.b(EnumSet.of(ac_0.HIKARI_CP, ac_0.MARIADB_DRIVER));
                yield new aj_0(new ao_0(ab_02));
            }
            case ax.POSTGRESQL -> {
                this.s.b(Set.of(ac_0.HIKARI_CP, ac_0.POSTGRESQL_DRIVER));
                yield new aj_0(new aq_0(ab_02));
            }
        };
        aj_02.a();
        return aj_02;
    }

    @Override
    public void a(Path path) {
        try {
            this.w.a(path.toUri().toURL());
        }
        catch (MalformedURLException malformedURLException) {
            throw new RuntimeException(malformedURLException);
        }
    }
}

