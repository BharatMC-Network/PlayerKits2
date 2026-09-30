package com.bharatmc.login.embedded;

import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.BharatLogin.ConnectionContext;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import io.netty.channel.Channel;
import io.netty.channel.embedded.EmbeddedChannel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import static org.junit.jupiter.api.Assertions.*;

public class EmbeddedAuthCoordinatorTest {

    private BharatLogin plugin;
    private ProxyServer proxyServer;
    private EmbeddedAuthServer authServer;
    private EmbeddedAuthCoordinator coordinator;

    private final Map<UUID, Player> proxyPlayers = new ConcurrentHashMap<>();

    @BeforeEach
    public void setup() {
        proxyPlayers.clear();

        // Create standard JDK dynamic proxy for ProxyServer to avoid stubbing 50+ methods
        this.proxyServer = (ProxyServer) Proxy.newProxyInstance(
                ProxyServer.class.getClassLoader(),
                new Class<?>[]{ProxyServer.class},
                (proxy, method, args) -> {
                    if ("getPlayer".equals(method.getName()) && args != null && args.length == 1 && args[0] instanceof UUID uuid) {
                        return Optional.ofNullable(proxyPlayers.get(uuid));
                    }
                    if ("isQueueEnabled".equals(method.getName())) return false;
                    return null;
                }
        );

        this.authServer = new EmbeddedAuthServer(proxyServer);

        // Minimal test BharatLogin subclass for testing state bridge
        this.plugin = new BharatLogin(proxyServer, org.slf4j.LoggerFactory.getLogger("TestLogger"), java.nio.file.Path.of(".")) {
            private final Map<UUID, ConnectionContext> contexts = new ConcurrentHashMap<>();
            private final java.util.Set<UUID> authenticatedUuids = ConcurrentHashMap.newKeySet();

            public void setAuth(UUID uuid, boolean auth) {
                if (auth) authenticatedUuids.add(uuid);
                else authenticatedUuids.remove(uuid);
            }

            public void putContext(UUID uuid, ConnectionContext ctx) {
                contexts.put(uuid, ctx);
            }

            @Override
            public boolean isAuthenticated(Player player) {
                return player != null && authenticatedUuids.contains(player.getUniqueId());
            }

            @Override
            public ConnectionContext getConnectionContext(UUID uuid) {
                return contexts.get(uuid);
            }
        };

        this.coordinator = new EmbeddedAuthCoordinator(plugin, authServer);
        this.authServer.setCoordinator(coordinator);
    }

    private Player createDynamicPlayer(UUID uuid, String username) {
        return (Player) Proxy.newProxyInstance(
                Player.class.getClassLoader(),
                new Class<?>[]{Player.class},
                (proxy, method, args) -> {
                    if ("getUniqueId".equals(method.getName())) return uuid;
                    if ("getUsername".equals(method.getName())) return username;
                    if ("isActive".equals(method.getName())) return true;
                    return null;
                }
        );
    }

    private EmbeddedAuthSession createMockSession(UUID uuid, String username, Channel channel) {
        EmbeddedAuthSession session = new EmbeddedAuthSession(channel, authServer);
        try {
            Field uuidField = EmbeddedAuthSession.class.getDeclaredField("uuid");
            uuidField.setAccessible(true);
            uuidField.set(session, uuid);

            Field userField = EmbeddedAuthSession.class.getDeclaredField("username");
            userField.setAccessible(true);
            userField.set(session, username);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return session;
    }

    @Test
    @DisplayName("1. Session attach and lookup")
    public void testSessionAttachAndLookup() {
        UUID uuid = UUID.randomUUID();
        String username = "TestPlayer1";
        EmbeddedChannel ch = new EmbeddedChannel();
        EmbeddedAuthSession session = createMockSession(uuid, username, ch);

        coordinator.attachSession(session);

        assertTrue(coordinator.isInLimbo(uuid));
        Optional<EmbeddedAuthSession> resolved = coordinator.getSession(uuid);
        assertTrue(resolved.isPresent());
        assertSame(session, resolved.get());

        ch.close();
    }

    @Test
    @DisplayName("2. Session replacement closes stale session")
    public void testSessionReplacement() {
        UUID uuid = UUID.randomUUID();
        String username = "TestPlayer1";

        EmbeddedChannel ch1 = new EmbeddedChannel();
        EmbeddedAuthSession session1 = createMockSession(uuid, username, ch1);
        coordinator.attachSession(session1);

        assertTrue(ch1.isActive());

        EmbeddedChannel ch2 = new EmbeddedChannel();
        EmbeddedAuthSession session2 = createMockSession(uuid, username, ch2);
        coordinator.attachSession(session2);

        // ch1 should have been closed when replaced
        assertFalse(ch1.isActive(), "Stale channel should be closed upon replacement");
        assertTrue(ch2.isActive());

        Optional<EmbeddedAuthSession> resolved = coordinator.getSession(uuid);
        assertTrue(resolved.isPresent());
        assertSame(session2, resolved.get());

        ch2.close();
    }

    @Test
    @DisplayName("3. Detach removes session cleanly")
    public void testDetach() {
        UUID uuid = UUID.randomUUID();
        EmbeddedChannel ch = new EmbeddedChannel();
        EmbeddedAuthSession session = createMockSession(uuid, "Player3", ch);

        coordinator.attachSession(session);
        assertTrue(coordinator.isInLimbo(uuid));

        coordinator.detachSession(session);
        assertFalse(coordinator.isInLimbo(uuid));
        assertTrue(coordinator.getSession(uuid).isEmpty());

        ch.close();
    }

    @Test
    @DisplayName("4. Stale session protection: detaching old session does not detach current active session")
    public void testStaleSessionProtection() {
        UUID uuid = UUID.randomUUID();
        EmbeddedChannel ch1 = new EmbeddedChannel();
        EmbeddedAuthSession oldSession = createMockSession(uuid, "Player4", ch1);
        coordinator.attachSession(oldSession);

        EmbeddedChannel ch2 = new EmbeddedChannel();
        EmbeddedAuthSession newSession = createMockSession(uuid, "Player4", ch2);
        coordinator.attachSession(newSession);

        // Attempting to detach oldSession must NOT remove newSession
        coordinator.detachSession(oldSession);
        assertTrue(coordinator.isInLimbo(uuid));
        assertSame(newSession, coordinator.getSession(uuid).get());

        ch1.close();
        ch2.close();
    }

    @Test
    @DisplayName("5. Player to session association using public Velocity API")
    public void testPlayerAssociation() {
        UUID uuid = UUID.randomUUID();
        Player player = createDynamicPlayer(uuid, "Player5");
        proxyPlayers.put(uuid, player);

        EmbeddedChannel ch = new EmbeddedChannel();
        EmbeddedAuthSession session = createMockSession(uuid, "Player5", ch);

        Optional<Player> resolvedPlayer = coordinator.resolvePlayer(session);
        assertTrue(resolvedPlayer.isPresent());
        assertSame(player, resolvedPlayer.get());

        ch.close();
    }

    @Test
    @DisplayName("6. Authenticated vs unauthenticated state bridge delegates to BharatLogin")
    public void testAuthBridgeDelegates() throws Exception {
        UUID uuid = UUID.randomUUID();
        Player player = createDynamicPlayer(uuid, "Player6");

        Method setAuth = plugin.getClass().getMethod("setAuth", UUID.class, boolean.class);
        Method putContext = plugin.getClass().getMethod("putContext", UUID.class, ConnectionContext.class);

        setAuth.invoke(plugin, uuid, false);
        assertFalse(coordinator.isAuthenticated(player));

        setAuth.invoke(plugin, uuid, true);
        assertTrue(coordinator.isAuthenticated(player));

        ConnectionContext ctx = new ConnectionContext("conn1", 1L, "127.0.0.1", uuid, System.currentTimeMillis());
        putContext.invoke(plugin, uuid, ctx);

        assertEquals("conn1", ctx.connId());
        assertEquals(1L, ctx.generation());
        coordinator.markAuthenticated(player);
        assertTrue(coordinator.isAuthenticated(player));
    }

    @Test
    @DisplayName("7. Cleanup idempotency")
    public void testCleanupIdempotency() {
        UUID uuid = UUID.randomUUID();
        Player player = createDynamicPlayer(uuid, "Player7");

        EmbeddedChannel ch = new EmbeddedChannel();
        EmbeddedAuthSession session = createMockSession(uuid, "Player7", ch);
        coordinator.attachSession(session);

        assertTrue(coordinator.isInLimbo(uuid));

        // First cleanup
        coordinator.cleanup(player);
        assertFalse(coordinator.isInLimbo(uuid));
        assertFalse(ch.isActive());

        // Subsequent cleanup calls must be safe and idempotent
        assertDoesNotThrow(() -> coordinator.cleanup(player));
        assertDoesNotThrow(() -> coordinator.cleanup(null));
    }
}
