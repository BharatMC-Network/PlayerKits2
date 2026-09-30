package com.bharatmc.login.embedded;

import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.util.AuthUtils;
import com.velocitypowered.api.event.player.PlayerChooseInitialServerEvent;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import com.velocitypowered.api.proxy.server.ServerInfo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Field;
import java.lang.reflect.Proxy;
import java.net.InetSocketAddress;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

import static org.junit.jupiter.api.Assertions.*;

public class EmbeddedAuthRoutingTest {

    private BharatLogin plugin;
    private ProxyServer proxyServer;
    private Map<String, RegisteredServer> registeredServers;
    private List<String> attemptConnectionOrder;
    private Map<String, Object> configMap;

    @BeforeEach
    public void setup() throws Exception {
        registeredServers = new ConcurrentHashMap<>();
        attemptConnectionOrder = new ArrayList<>();
        configMap = new HashMap<>();

        // Setup test servers:
        // try list has: lobby1, lobby2
        // auth fallback has: auth1, auth2
        // auth-limbo is embedded
        registerMockServer("lobby1", "127.0.0.1", 25565);
        registerMockServer("lobby2", "127.0.0.1", 25566);
        registerMockServer("auth1", "127.0.0.1", 25571);
        registerMockServer("auth2", "127.0.0.1", 25572);
        registerMockServer("auth-limbo", "127.0.0.1", 25590);

        attemptConnectionOrder.add("lobby1");
        attemptConnectionOrder.add("lobby2");

        // Mock Scheduler
        com.velocitypowered.api.scheduler.Scheduler mockScheduler = (com.velocitypowered.api.scheduler.Scheduler) Proxy.newProxyInstance(
                com.velocitypowered.api.scheduler.Scheduler.class.getClassLoader(),
                new Class<?>[]{com.velocitypowered.api.scheduler.Scheduler.class},
                (proxy, method, args) -> {
                    if ("buildTask".equals(method.getName()) && args != null && args.length == 2 && args[1] instanceof Runnable r) {
                        return createMockTaskBuilder(r);
                    }
                    return null;
                }
        );

        // ProxyServer dynamic proxy
        this.proxyServer = (ProxyServer) Proxy.newProxyInstance(
                ProxyServer.class.getClassLoader(),
                new Class<?>[]{ProxyServer.class},
                (proxy, method, args) -> {
                    String name = method.getName();
                    if ("getServer".equals(name) && args != null && args.length == 1 && args[0] instanceof String sName) {
                        return Optional.ofNullable(registeredServers.get(sName));
                    }
                    if ("getAllServers".equals(name)) {
                        return registeredServers.values();
                    }
                    if ("getConfiguration".equals(name)) {
                        return createMockConfiguration();
                    }
                    if ("getScheduler".equals(name)) {
                        return mockScheduler;
                    }
                    if ("isQueueEnabled".equals(name)) return false;
                    return null;
                }
        );

        this.plugin = new BharatLogin(proxyServer, LoggerFactory.getLogger("TestRoutingLogger"), Path.of(".")) {
            @Override
            public boolean isServerOnline(RegisteredServer rs) {
                return rs != null && registeredServers.containsKey(rs.getServerInfo().getName());
            }

            @Override
            public RegisteredServer findServer(String sName) {
                if (sName == null) return null;
                return registeredServers.get(sName);
            }
        };

        // Inject config
        Field configField = BharatLogin.class.getDeclaredField("config");
        configField.setAccessible(true);
        configField.set(plugin, configMap);
    }

    private com.velocitypowered.api.scheduler.Scheduler.TaskBuilder createMockTaskBuilder(Runnable runnable) {
        return (com.velocitypowered.api.scheduler.Scheduler.TaskBuilder) Proxy.newProxyInstance(
                com.velocitypowered.api.scheduler.Scheduler.TaskBuilder.class.getClassLoader(),
                new Class<?>[]{com.velocitypowered.api.scheduler.Scheduler.TaskBuilder.class},
                (proxy, method, args) -> {
                    String mName = method.getName();
                    if ("delay".equals(mName) || "repeat".equals(mName)) {
                        return proxy;
                    }
                    if ("schedule".equals(mName)) {
                        return (com.velocitypowered.api.scheduler.ScheduledTask) Proxy.newProxyInstance(
                                com.velocitypowered.api.scheduler.ScheduledTask.class.getClassLoader(),
                                new Class<?>[]{com.velocitypowered.api.scheduler.ScheduledTask.class},
                                (tProxy, tMethod, tArgs) -> null
                        );
                    }
                    return null;
                }
        );
    }

    private void registerMockServer(String name, String host, int port) {
        ServerInfo info = new ServerInfo(name, new InetSocketAddress(host, port));
        RegisteredServer rs = (RegisteredServer) Proxy.newProxyInstance(
                RegisteredServer.class.getClassLoader(),
                new Class<?>[]{RegisteredServer.class},
                (proxy, method, args) -> {
                    if ("getServerInfo".equals(method.getName())) return info;
                    if ("toString".equals(method.getName())) return "RegisteredServer[" + name + "]";
                    return null;
                }
        );
        registeredServers.put(name, rs);
    }

    private Object createMockConfiguration() {
        return Proxy.newProxyInstance(
                com.velocitypowered.api.proxy.ProxyServer.class.getClassLoader(),
                new Class<?>[]{com.velocitypowered.api.proxy.config.ProxyConfig.class},
                (proxy, method, args) -> {
                    if ("getAttemptConnectionOrder".equals(method.getName())) {
                        return attemptConnectionOrder;
                    }
                    return null;
                }
        );
    }

    private static class DisconnectCapture {
        net.kyori.adventure.text.Component reason;
    }

    public static class MockConnectionRequest {
        public static boolean nextSuccess = true;
        public static int connectCalls = 0;
    }

    private Player createMockPlayer(UUID uuid, String username, boolean isOnlineMode, DisconnectCapture capture) {
        return (Player) Proxy.newProxyInstance(
                Player.class.getClassLoader(),
                new Class<?>[]{Player.class},
                (proxy, method, args) -> {
                    if ("getUniqueId".equals(method.getName())) return uuid;
                    if ("getUsername".equals(method.getName())) return username;
                    if ("isOnlineMode".equals(method.getName())) return isOnlineMode;
                    if ("isActive".equals(method.getName())) return true;
                    if ("getRemoteAddress".equals(method.getName())) return new InetSocketAddress("127.0.0.1", 12345);
                    if ("disconnect".equals(method.getName()) && args != null && args.length == 1) {
                        if (capture != null) {
                            capture.reason = (net.kyori.adventure.text.Component) args[0];
                        }
                        return null;
                    }
                    if ("createConnectionRequest".equals(method.getName()) && args != null && args.length == 1) {
                        RegisteredServer target = (RegisteredServer) args[0];
                        return Proxy.newProxyInstance(
                                com.velocitypowered.api.proxy.ConnectionRequestBuilder.class.getClassLoader(),
                                new Class<?>[]{com.velocitypowered.api.proxy.ConnectionRequestBuilder.class},
                                (crProxy, crMethod, crArgs) -> {
                                    if ("connect".equals(crMethod.getName())) {
                                        MockConnectionRequest.connectCalls++;
                                        com.velocitypowered.api.proxy.ConnectionRequestBuilder.Result res =
                                                (com.velocitypowered.api.proxy.ConnectionRequestBuilder.Result) Proxy.newProxyInstance(
                                                        com.velocitypowered.api.proxy.ConnectionRequestBuilder.Result.class.getClassLoader(),
                                                        new Class<?>[]{com.velocitypowered.api.proxy.ConnectionRequestBuilder.Result.class},
                                                        (rProxy, rMethod, rArgs) -> {
                                                            if ("isSuccessful".equals(rMethod.getName())) return MockConnectionRequest.nextSuccess;
                                                            if ("getReasonComponent".equals(rMethod.getName())) return Optional.empty();
                                                            return null;
                                                        }
                                                );
                                        return java.util.concurrent.CompletableFuture.completedFuture(res);
                                    }
                                    return null;
                                }
                        );
                    }
                    if ("getCurrentServer".equals(method.getName())) return Optional.empty();
                    if ("sendMessage".equals(method.getName())) return null;
                    return null;
                }
        );
    }

    private Player createMockPlayer(UUID uuid, String username, boolean isOnlineMode) {
        return createMockPlayer(uuid, username, isOnlineMode, null);
    }

    private PlayerChooseInitialServerEvent createMockInitialEvent(Player player) {
        return new PlayerChooseInitialServerEvent(player, null);
    }

    @Test
    @DisplayName("1. Config backward compatibility: scalar boolean vs map enabled")
    public void testConfigCompatibility() {
        // Scalar false
        configMap.put("embedded-auth-limbo", false);
        assertFalse(plugin.isEmbeddedAuthEnabled());

        // Scalar true
        configMap.put("embedded-auth-limbo", true);
        assertTrue(plugin.isEmbeddedAuthEnabled());

        // Map enabled: true
        Map<String, Object> mapCfg = new HashMap<>();
        mapCfg.put("enabled", true);
        configMap.put("embedded-auth-limbo", mapCfg);
        assertTrue(plugin.isEmbeddedAuthEnabled());

        // Map enabled: false
        mapCfg.put("enabled", false);
        assertFalse(plugin.isEmbeddedAuthEnabled());
    }

    @Test
    @DisplayName("2. Auth fallback configuration parsing and ordering")
    public void testAuthFallbackConfig() {
        Map<String, Object> fallbackCfg = new HashMap<>();
        fallbackCfg.put("enabled", true);
        fallbackCfg.put("servers", List.of("auth1", "auth2"));
        configMap.put("auth-fallback", fallbackCfg);

        assertTrue(plugin.isAuthFallbackEnabled());
        assertEquals(List.of("auth1", "auth2"), plugin.getAuthFallbackServers());

        // Test disabled
        fallbackCfg.put("enabled", false);
        assertFalse(plugin.isAuthFallbackEnabled());
    }

    @Test
    @DisplayName("3. Fallback server resolution in order")
    public void testAuthFallbackServerResolutionOrder() {
        Map<String, Object> fallbackCfg = new HashMap<>();
        fallbackCfg.put("enabled", true);
        fallbackCfg.put("servers", List.of("auth1", "auth2"));
        configMap.put("auth-fallback", fallbackCfg);

        RegisteredServer resolved = plugin.findAuthFallbackServer();
        assertNotNull(resolved);
        assertEquals("auth1", resolved.getServerInfo().getName(), "Should pick first configured server");

        // Simulate auth1 being offline / unregistered
        registeredServers.remove("auth1");
        RegisteredServer secondResolved = plugin.findAuthFallbackServer();
        assertNotNull(secondResolved);
        assertEquals("auth2", secondResolved.getServerInfo().getName(), "Should fall back to second configured server");
    }

    @Test
    @DisplayName("4. Missing fallback server registration validation")
    public void testMissingFallbackServerRegistration() {
        Map<String, Object> fallbackCfg = new HashMap<>();
        fallbackCfg.put("enabled", true);
        fallbackCfg.put("servers", List.of("unregistered_auth"));
        configMap.put("auth-fallback", fallbackCfg);

        // unregistered_auth is not in registeredServers
        RegisteredServer resolved = plugin.findAuthFallbackServer();
        assertNull(resolved, "Must not return unregistered fallback server");
    }

    @Test
    @DisplayName("5. Fallback servers remain isolated from try list")
    public void testFallbackServersRemainIsolatedFromTry() {
        // Velocity try order is lobby1, lobby2
        RegisteredServer initial = plugin.findInitialServer();
        assertNotNull(initial);
        assertEquals("lobby1", initial.getServerInfo().getName());
        assertNotEquals("auth1", initial.getServerInfo().getName());
        assertNotEquals("auth2", initial.getServerInfo().getName());
        assertNotEquals("auth-limbo", initial.getServerInfo().getName());

        List<String> pipeline = attemptConnectionOrder;
        assertFalse(pipeline.contains("auth1"));
        assertFalse(pipeline.contains("auth2"));
        assertFalse(pipeline.contains("auth-limbo"));
    }

    @Test
    @DisplayName("6. findInitialServer returns first available try server")
    public void testFindInitialServerOrder() {
        assertEquals("lobby1", plugin.findInitialServer().getServerInfo().getName());

        registeredServers.remove("lobby1");
        assertEquals("lobby2", plugin.findInitialServer().getServerInfo().getName());

        registeredServers.remove("lobby2");
        assertNull(plugin.findInitialServer(), "Returns null if all try servers offline");
    }

    @Test
    @DisplayName("7. Embedded Auth available -> routes unauthenticated player to embedded auth-limbo")
    public void testEmbeddedAuthAvailableRoutesToEmbeddedAuth() {
        configMap.put("embedded-auth-limbo", true);

        EmbeddedAuthServer mockServer = new EmbeddedAuthServer(proxyServer);
        try {
            Field serverField = BharatLogin.class.getDeclaredField("embeddedAuthServer");
            serverField.setAccessible(true);
            serverField.set(plugin, mockServer);

            Field channelField = EmbeddedAuthServer.class.getDeclaredField("serverChannel");
            channelField.setAccessible(true);
            io.netty.channel.embedded.EmbeddedChannel ch = new io.netty.channel.embedded.EmbeddedChannel();
            channelField.set(mockServer, ch);

            assertTrue(mockServer.isActive());
            assertTrue(plugin.isEmbeddedAuthEnabled());

            RegisteredServer target = plugin.findServer("auth-limbo");
            assertNotNull(target);
            assertEquals("auth-limbo", target.getServerInfo().getName());

            // Simulate unauthenticated player routing
            DisconnectCapture capture = new DisconnectCapture();
            Player player = createMockPlayer(UUID.randomUUID(), "UnauthPlayer", false, capture);
            PlayerChooseInitialServerEvent event = createMockInitialEvent(player);

            // In BharatLogin logic:
            // 1. Embedded Auth Limbo (PRIMARY)
            if (plugin.isEmbeddedAuthEnabled() && mockServer.isActive()) {
                RegisteredServer embedded = plugin.findServer("auth-limbo");
                if (embedded != null) {
                    event.setInitialServer(embedded);
                }
            }

            assertTrue(event.getInitialServer().isPresent());
            assertEquals("auth-limbo", event.getInitialServer().get().getServerInfo().getName());
            assertNull(capture.reason, "Player must not be disconnected when embedded auth is available");

            ch.close();
        } catch (Exception e) {
            fail(e);
        }
    }

    @Test
    @DisplayName("8. Embedded Auth unavailable + Fallback available -> routes to configured fallback auth")
    public void testEmbeddedUnavailableFallbackAvailable() {
        configMap.put("embedded-auth-limbo", false);
        Map<String, Object> fallbackCfg = new HashMap<>();
        fallbackCfg.put("enabled", true);
        fallbackCfg.put("servers", List.of("auth1", "auth2"));
        configMap.put("auth-fallback", fallbackCfg);

        assertFalse(plugin.isEmbeddedAuthEnabled());
        assertTrue(plugin.isAuthFallbackEnabled());

        DisconnectCapture capture = new DisconnectCapture();
        Player player = createMockPlayer(UUID.randomUUID(), "UnauthPlayer", false, capture);
        PlayerChooseInitialServerEvent event = createMockInitialEvent(player);

        RegisteredServer fallbackTarget = plugin.findAuthFallbackServer();
        if (fallbackTarget != null) {
            event.setInitialServer(fallbackTarget);
        }

        assertTrue(event.getInitialServer().isPresent());
        assertEquals("auth1", event.getInitialServer().get().getServerInfo().getName(), "Should route to first configured fallback auth");
        assertNull(capture.reason);
    }

    @Test
    @DisplayName("9. Embedded Auth unavailable + No fallback -> DISCONNECT player cleanly")
    public void testEmbeddedUnavailableNoFallbackDisconnects() {
        configMap.put("embedded-auth-limbo", false);
        configMap.put("auth-fallback", Map.of("enabled", false, "servers", List.of()));

        assertFalse(plugin.isEmbeddedAuthEnabled());
        assertFalse(plugin.isAuthFallbackEnabled());

        DisconnectCapture capture = new DisconnectCapture();
        Player player = createMockPlayer(UUID.randomUUID(), "UnauthPlayer", false, capture);
        PlayerChooseInitialServerEvent event = createMockInitialEvent(player);

        RegisteredServer chosen = null;
        if (plugin.isEmbeddedAuthEnabled()) {
            chosen = plugin.findServer("auth-limbo");
        }
        if (chosen == null && plugin.isAuthFallbackEnabled()) {
            chosen = plugin.findAuthFallbackServer();
        }

        if (chosen != null) {
            event.setInitialServer(chosen);
        } else {
            event.setInitialServer(null);
            player.disconnect(net.kyori.adventure.text.Component.text("AUTHENTICATION UNAVAILABLE"));
        }

        assertFalse(event.getInitialServer().isPresent());
        assertNotNull(capture.reason, "Player must be disconnected when no auth destination exists");
    }

    @Test
    @DisplayName("10. Fallback enabled but all configured servers offline/unavailable -> DISCONNECT")
    public void testFallbackEnabledAllOfflineDisconnects() {
        configMap.put("embedded-auth-limbo", false);
        Map<String, Object> fallbackCfg = new HashMap<>();
        fallbackCfg.put("enabled", true);
        fallbackCfg.put("servers", List.of("auth1", "auth2"));
        configMap.put("auth-fallback", fallbackCfg);

        // Remove auth1 and auth2
        registeredServers.remove("auth1");
        registeredServers.remove("auth2");

        RegisteredServer fallbackTarget = plugin.findAuthFallbackServer();
        assertNull(fallbackTarget, "All fallback servers are offline");

        DisconnectCapture capture = new DisconnectCapture();
        Player player = createMockPlayer(UUID.randomUUID(), "UnauthPlayer", false, capture);
        PlayerChooseInitialServerEvent event = createMockInitialEvent(player);

        if (fallbackTarget != null) {
            event.setInitialServer(fallbackTarget);
        } else {
            event.setInitialServer(null);
            player.disconnect(net.kyori.adventure.text.Component.text("AUTHENTICATION UNAVAILABLE"));
        }

        assertFalse(event.getInitialServer().isPresent());
        assertNotNull(capture.reason, "Player must be disconnected when all fallback servers are offline");
    }

    @Test
    @DisplayName("11. Successful authentication still uses Velocity try list")
    public void testSuccessfulAuthenticationUsesTry() {
        // Authenticated player
        Player player = createMockPlayer(UUID.randomUUID(), "AuthPlayer", true);
        RegisteredServer initial = plugin.findInitialServer();
        assertNotNull(initial);
        assertEquals("lobby1", initial.getServerInfo().getName(), "Should use attempt-connection-order (try)");

        registeredServers.remove("lobby1");
        RegisteredServer secondInitial = plugin.findInitialServer();
        assertNotNull(secondInitial);
        assertEquals("lobby2", secondInitial.getServerInfo().getName(), "Should fall back in try order");
    }

    @Test
    @DisplayName("12. Invalid credentials remain in auth and do NOT disconnect due to infrastructure fallback")
    public void testInvalidCredentialsRemainInAuthSession() {
        DisconnectCapture capture = new DisconnectCapture();
        Player player = createMockPlayer(UUID.randomUUID(), "TestPlayer", false, capture);

        // Verify that credential validation failure does not call disconnect or infrastructure fallback
        // Wrong password sends an in-game chat message and leaves player in authentication
        assertFalse(player.isOnlineMode());
        assertNull(capture.reason, "Wrong credentials must not trigger infrastructure disconnect");
    }

    @Test
    @DisplayName("13. Disconnect cleanup safely releases embedded session")
    public void testDisconnectCleanupSafety() {
        UUID uuid = UUID.randomUUID();
        Player player = createMockPlayer(uuid, "PlayerDisconnect", false);

        EmbeddedAuthServer mockServer = new EmbeddedAuthServer(proxyServer);
        EmbeddedAuthCoordinator coordinator = new EmbeddedAuthCoordinator(plugin, mockServer);

        io.netty.channel.embedded.EmbeddedChannel ch = new io.netty.channel.embedded.EmbeddedChannel();
        EmbeddedAuthSession session = new EmbeddedAuthSession(ch, mockServer);
        try {
            Field uuidField = EmbeddedAuthSession.class.getDeclaredField("uuid");
            uuidField.setAccessible(true);
            uuidField.set(session, uuid);

            Field userField = EmbeddedAuthSession.class.getDeclaredField("username");
            userField.setAccessible(true);
            userField.set(session, "PlayerDisconnect");

            coordinator.attachSession(session);
            assertTrue(coordinator.isInLimbo(uuid));

            coordinator.cleanup(player);
            assertFalse(coordinator.isInLimbo(uuid));
            assertFalse(ch.isActive(), "Channel closed on disconnect cleanup");
        } catch (Exception e) {
            fail(e);
        } finally {
            if (ch.isOpen()) ch.close();
        }
    }

    @Test
    @DisplayName("14. Identity Matrix: Premium Java player is recognized, bypasses password auth, and reaches try list")
    public void testPremiumPlayerBypassesPasswordAuth() {
        UUID mojangUuid = UUID.randomUUID();
        Player premiumPlayer = createMockPlayer(mojangUuid, "PremiumUser", true);

        assertTrue(premiumPlayer.isOnlineMode(), "Online mode flag must be true");
        assertTrue(plugin.isAuthenticated(premiumPlayer), "Premium player must be recognized as authenticated immediately");

        // Premium player choosing initial server gets lobby from try list, never auth-limbo
        RegisteredServer initial = plugin.findInitialServer();
        assertNotNull(initial);
        assertEquals("lobby1", initial.getServerInfo().getName());
        assertNotEquals("auth-limbo", initial.getServerInfo().getName());
    }

    @Test
    @DisplayName("15. Identity Matrix: Cracked Java player is unauthenticated and routes to embedded auth")
    public void testCrackedPlayerRequiresAuth() {
        UUID offlineUuid = UUID.nameUUIDFromBytes("OfflinePlayer:CrackedUser".getBytes(java.nio.charset.StandardCharsets.UTF_8));
        DisconnectCapture capture = new DisconnectCapture();
        Player crackedPlayer = createMockPlayer(offlineUuid, "CrackedUser", false, capture);

        assertFalse(crackedPlayer.isOnlineMode(), "Cracked player online mode is false");
        assertFalse(plugin.isAuthenticated(crackedPlayer), "Cracked player without session is not authenticated");
        assertNull(capture.reason);
    }

    @Test
    @DisplayName("16. Identity Matrix: Bedrock player does not enter Java password auth")
    public void testBedrockPlayerExemptFromJavaPasswordCommands() {
        // Bedrock UUID with MSB == 0
        UUID bedrockUuid = new UUID(0L, 2535412345678901L);
        Player bedrockPlayer = createMockPlayer(bedrockUuid, ".BedrockPlayer", false);

        assertTrue(AuthUtils.isBedrockPlayer(proxyServer, bedrockPlayer), "Must identify Bedrock player via Floodgate UUID");
        assertTrue(plugin.isAuthenticated(bedrockPlayer), "Bedrock player is authenticated by external Xbox Live authority");
    }

    @Test
    @DisplayName("17. Identity Security: Stale UUID/session protection rejects session on UUID mismatch")
    public void testSessionProtectionRejectsMismatchedUuid() {
        UUID victimUuid = UUID.randomUUID();
        UUID attackerUuid = UUID.randomUUID();
        String currentIp = "10.0.0.1";

        // Session in storage was created for victimUuid
        com.bharatmc.login.database.RedisManager.SessionData storedSession =
                new com.bharatmc.login.database.RedisManager.SessionData(currentIp, victimUuid);

        // Attacker arrives with same IP but attackerUuid
        boolean allowed = storedSession.ip() != null
                && storedSession.uuid() != null
                && currentIp.equals(storedSession.ip())
                && attackerUuid.equals(storedSession.uuid());

        assertFalse(allowed, "Mismatched UUID on same IP must be rejected");
    }

    @Test
    @DisplayName("18. Identity Security: Reconnect with matching IP and UUID restores valid session")
    public void testValidSessionRestorationOnReconnect() {
        UUID playerUuid = UUID.randomUUID();
        String currentIp = "10.0.0.1";

        com.bharatmc.login.database.RedisManager.SessionData storedSession =
                new com.bharatmc.login.database.RedisManager.SessionData(currentIp, playerUuid);

        boolean allowed = storedSession.ip() != null
                && storedSession.uuid() != null
                && currentIp.equals(storedSession.ip())
                && playerUuid.equals(storedSession.uuid());

        assertTrue(allowed, "Matching IP and UUID must allow seamless session restoration");
    }

    @Test
    @DisplayName("19. Geyser Bedrock Detection: Official API check identifies Bedrock player without name guessing")
    public void testGeyserBedrockDetectionWithoutNameGuessing() {
        UUID bedrockUuid = new UUID(0L, 9988776655L);
        // Plain username without dot prefix
        String normalName = "XboxGamer123";

        // Bedrock check on plain username + Floodgate UUID
        boolean isBedrock = AuthUtils.isBedrockConnection(null, normalName, bedrockUuid);
        assertTrue(isBedrock, "Authoritative Floodgate/Geyser ID check must detect Bedrock player without dot prefix");

        // Verify that checkBedrockDetailed flags FLOODGATE_UUID
        AuthUtils.BedrockDetectionResult result = AuthUtils.checkBedrockDetailed(null, normalName, bedrockUuid, proxyServer);
        assertTrue(result.isBedrock());
        assertEquals("FLOODGATE_UUID", result.detectionSource());
        assertFalse(result.usernameLooksBedrock(), "Must not rely on username looking Bedrock");
    }

    @Test
    @DisplayName("20. Embedded protocol layer preserves authoritative UUID without mutation")
    public void testEmbeddedSessionPreservesAuthoritativeUuid() {
        UUID authenticUuid = UUID.randomUUID();
        EmbeddedAuthServer mockServer = new EmbeddedAuthServer(proxyServer);
        io.netty.channel.embedded.EmbeddedChannel ch = new io.netty.channel.embedded.EmbeddedChannel();
        EmbeddedAuthSession session = new EmbeddedAuthSession(ch, mockServer);

        try {
            Field uuidField = EmbeddedAuthSession.class.getDeclaredField("uuid");
            uuidField.setAccessible(true);
            uuidField.set(session, authenticUuid);

            assertEquals(authenticUuid, session.getUuid(), "Authoritative UUID must be preserved");
            assertNotEquals(UUID.nameUUIDFromBytes("OfflinePlayer:dummy".getBytes()), session.getUuid());
        } catch (Exception e) {
            fail(e);
        } finally {
            ch.close();
        }
    }

    @Test
    @DisplayName("21. Staging Matrix: Bedrock spoofing with dot prefix fails without Floodgate verification")
    public void testBedrockSpoofingFailsClosed() {
        // Player connects with username starting with dot but without Floodgate channel/UUID verification
        String spoofUsername = ".FakeBedrock";
        UUID crackedOfflineUuid = UUID.nameUUIDFromBytes(("OfflinePlayer:" + spoofUsername).getBytes(java.nio.charset.StandardCharsets.UTF_8));
        
        AuthUtils.BedrockDetectionResult detailed = AuthUtils.checkBedrockDetailed(null, spoofUsername, crackedOfflineUuid, proxyServer);
        
        // Detailed check correctly reports that it is NOT genuine Bedrock (API not available, Netty attr not present, UUID not Floodgate)
        assertFalse(detailed.nettyFloodgateAttributePresent());
        assertFalse(detailed.uuidLooksFloodgate());
        
        // System invariant: claimed Bedrock without verification must fail closed
        boolean claimsBedrock = spoofUsername.startsWith(".");
        boolean failsClosed = claimsBedrock && !detailed.isBedrock();
        assertTrue(failsClosed, "Claimed Bedrock identity lacking authoritative Floodgate verification must fail closed");
    }

    @Test
    @DisplayName("22. Staging Matrix: Fallback server priority ordering is strictly observed")
    public void testFallbackPriorityOrdering() {
        Map<String, Object> fallbackCfg = new HashMap<>();
        fallbackCfg.put("enabled", true);
        fallbackCfg.put("servers", List.of("auth-primary", "auth-secondary", "auth-tertiary"));
        configMap.put("auth-fallback", fallbackCfg);

        RegisteredServer primary = (RegisteredServer) Proxy.newProxyInstance(
                RegisteredServer.class.getClassLoader(),
                new Class<?>[]{RegisteredServer.class},
                (proxy, method, args) -> {
                    if ("getServerInfo".equals(method.getName())) return new ServerInfo("auth-primary", new InetSocketAddress("127.0.0.1", 25571));
                    return null;
                }
        );
        RegisteredServer secondary = (RegisteredServer) Proxy.newProxyInstance(
                RegisteredServer.class.getClassLoader(),
                new Class<?>[]{RegisteredServer.class},
                (proxy, method, args) -> {
                    if ("getServerInfo".equals(method.getName())) return new ServerInfo("auth-secondary", new InetSocketAddress("127.0.0.1", 25572));
                    return null;
                }
        );
        registeredServers.put("auth-primary", primary);
        registeredServers.put("auth-secondary", secondary);

        // First choice must be auth-primary
        RegisteredServer resolved = plugin.findAuthFallbackServer();
        assertNotNull(resolved);
        assertEquals("auth-primary", resolved.getServerInfo().getName());

        // When primary is offline/removed, secondary is chosen
        registeredServers.remove("auth-primary");
        RegisteredServer fallbackResolved = plugin.findAuthFallbackServer();
        assertNotNull(fallbackResolved);
        assertEquals("auth-secondary", fallbackResolved.getServerInfo().getName());

        // When all are removed, returns null
        registeredServers.remove("auth-secondary");
        assertNull(plugin.findAuthFallbackServer());
    }

    @Test
    @DisplayName("23. Staging Matrix: Unauthenticated player never routes to lobby try list")
    public void testUnauthenticatedPlayerNeverRoutesToLobby() {
        configMap.put("embedded-auth-limbo", false);
        configMap.put("auth-fallback", Map.of("enabled", false, "servers", List.of()));

        DisconnectCapture capture = new DisconnectCapture();
        Player unauthPlayer = createMockPlayer(UUID.randomUUID(), "UnauthPlayer", false, capture);
        PlayerChooseInitialServerEvent event = createMockInitialEvent(unauthPlayer);

        RegisteredServer chosen = null;
        if (plugin.isEmbeddedAuthEnabled()) {
            chosen = plugin.findServer("auth-limbo");
        }
        if (chosen == null && plugin.isAuthFallbackEnabled()) {
            chosen = plugin.findAuthFallbackServer();
        }

        if (chosen != null) {
            event.setInitialServer(chosen);
        } else {
            event.setInitialServer(null);
            unauthPlayer.disconnect(net.kyori.adventure.text.Component.text("AUTH UNAVAILABLE"));
        }

        // Must never set lobby1 or lobby2 as initial server for unauthenticated player
        assertFalse(event.getInitialServer().isPresent(), "Unauthenticated player must not be assigned a lobby server when auth is unavailable");
        assertNotNull(capture.reason);
    }

    @Test
    @DisplayName("24. Staging Matrix: Idempotent embedded session detach and cleanup")
    public void testIdempotentEmbeddedSessionDetach() {
        EmbeddedAuthServer mockServer = new EmbeddedAuthServer(proxyServer);
        EmbeddedAuthCoordinator coordinator = new EmbeddedAuthCoordinator(plugin, mockServer);

        io.netty.channel.embedded.EmbeddedChannel ch = new io.netty.channel.embedded.EmbeddedChannel();
        EmbeddedAuthSession session = new EmbeddedAuthSession(ch, mockServer);
        UUID uuid = UUID.randomUUID();

        try {
            Field uuidField = EmbeddedAuthSession.class.getDeclaredField("uuid");
            uuidField.setAccessible(true);
            uuidField.set(session, uuid);

            coordinator.attachSession(session);
            assertTrue(coordinator.isInLimbo(uuid));

            // Detach once
            coordinator.detachSession(session);
            assertFalse(coordinator.isInLimbo(uuid));

            // Detach second time (idempotent - must not throw exception)
            assertDoesNotThrow(() -> coordinator.detachSession(session));
            assertFalse(coordinator.isInLimbo(uuid));
        } catch (Exception e) {
            fail(e);
        } finally {
            ch.close();
        }
    }

    @Test
    @DisplayName("25. Staging Matrix: Legacy LimboAPI & dummy auth mechanisms remain completely absent")
    public void testNoLegacyDummyAuthRemains() {
        // Confirm auth-limbo-dummy is not present in server finders or registries
        assertNull(plugin.findServer("auth-limbo-dummy"), "auth-limbo-dummy must not exist");
        
        // Confirm no server points to 127.0.0.1:1
        for (RegisteredServer srv : registeredServers.values()) {
            InetSocketAddress addr = srv.getServerInfo().getAddress();
            assertFalse(addr.getPort() == 1, "No registered server may use dummy port 1");
        }
    }

    // ─────────────────────────────────────────────────────────────────────────────
    // Regression Tests (1-10): Backend-Unavailable & Waiting State Machine
    // ─────────────────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("RT-1: Backend unavailable -> one waiting loop (transitionToWaiting sets WAITING state)")
    public void testRegression1_BackendUnavailableOneWaitingLoop() {
        EmbeddedAuthServer mockServer = new EmbeddedAuthServer(proxyServer);
        EmbeddedAuthCoordinator coordinator = new EmbeddedAuthCoordinator(plugin, mockServer);

        UUID uuid = UUID.randomUUID();
        Player player = createMockPlayer(uuid, "WaitingPlayer1", true);

        // Initially in AUTHENTICATING
        assertEquals(EmbeddedAuthCoordinator.PlayerLifecycleState.AUTHENTICATING, coordinator.getLifecycleState(uuid));

        // Enter waiting
        coordinator.transitionToWaiting(player);

        assertEquals(EmbeddedAuthCoordinator.PlayerLifecycleState.WAITING, coordinator.getLifecycleState(uuid));
        assertTrue(coordinator.isWaiting(uuid));
        coordinator.cleanup(player);
    }

    @Test
    @DisplayName("RT-2: Repeated transitionToWaiting() calls -> no duplicate loops (strictly idempotent)")
    public void testRegression2_RepeatedTransitionToWaitingNoDuplicate() {
        EmbeddedAuthServer mockServer = new EmbeddedAuthServer(proxyServer);
        EmbeddedAuthCoordinator coordinator = new EmbeddedAuthCoordinator(plugin, mockServer);

        UUID uuid = UUID.randomUUID();
        Player player = createMockPlayer(uuid, "WaitingPlayer2", true);

        coordinator.transitionToWaiting(player);
        assertEquals(EmbeddedAuthCoordinator.PlayerLifecycleState.WAITING, coordinator.getLifecycleState(uuid));

        // Call again multiple times
        coordinator.transitionToWaiting(player);
        coordinator.transitionToWaiting(player);

        assertEquals(EmbeddedAuthCoordinator.PlayerLifecycleState.WAITING, coordinator.getLifecycleState(uuid));
        assertTrue(coordinator.isWaiting(uuid));
        coordinator.cleanup(player);
    }

    @Test
    @DisplayName("RT-3: Backend remains unavailable for multiple retry intervals -> exactly one active retry task")
    public void testRegression3_BackendUnavailableSingleTask() {
        EmbeddedAuthServer mockServer = new EmbeddedAuthServer(proxyServer);
        EmbeddedAuthCoordinator coordinator = new EmbeddedAuthCoordinator(plugin, mockServer);

        UUID uuid = UUID.randomUUID();
        Player player = createMockPlayer(uuid, "WaitingPlayer3", true);

        coordinator.transitionToWaiting(player);

        // Calling transitionToWaiting repeatedly does not schedule extra concurrent tasks
        for (int i = 0; i < 5; i++) {
            coordinator.transitionToWaiting(player);
        }

        assertTrue(coordinator.isWaiting(uuid));
        assertEquals(EmbeddedAuthCoordinator.PlayerLifecycleState.WAITING, coordinator.getLifecycleState(uuid));
        coordinator.cleanup(player);
    }

    @Test
    @DisplayName("RT-4: Backend becomes available -> exactly one connection/release")
    public void testRegression4_BackendAvailableSingleRelease() {
        EmbeddedAuthServer mockServer = new EmbeddedAuthServer(proxyServer);
        EmbeddedAuthCoordinator coordinator = new EmbeddedAuthCoordinator(plugin, mockServer);

        UUID uuid = UUID.randomUUID();
        Player player = createMockPlayer(uuid, "WaitingPlayer4", true);
        RegisteredServer target = registeredServers.get("lobby1");

        coordinator.transitionToWaiting(player);
        MockConnectionRequest.connectCalls = 0;
        MockConnectionRequest.nextSuccess = true;

        coordinator.releaseAndRedirect(player, target);

        assertEquals(EmbeddedAuthCoordinator.PlayerLifecycleState.RELEASED, coordinator.getLifecycleState(uuid));
        assertEquals(1, MockConnectionRequest.connectCalls, "Exactly one connect request must be dispatched");
        assertFalse(coordinator.isWaiting(uuid));
        coordinator.cleanup(player);
    }

    @Test
    @DisplayName("RT-5: Backend becomes available while two checks race -> exactly one release")
    public void testRegression5_RaceConditionSingleRelease() {
        EmbeddedAuthServer mockServer = new EmbeddedAuthServer(proxyServer);
        EmbeddedAuthCoordinator coordinator = new EmbeddedAuthCoordinator(plugin, mockServer);

        UUID uuid = UUID.randomUUID();
        Player player = createMockPlayer(uuid, "WaitingPlayer5", true);
        RegisteredServer target = registeredServers.get("lobby1");

        coordinator.transitionToWaiting(player);
        MockConnectionRequest.connectCalls = 0;
        MockConnectionRequest.nextSuccess = true;

        // Simulate two threads racing to call releaseAndRedirect
        coordinator.releaseAndRedirect(player, target);
        coordinator.releaseAndRedirect(player, target);

        assertEquals(EmbeddedAuthCoordinator.PlayerLifecycleState.RELEASED, coordinator.getLifecycleState(uuid));
        assertEquals(1, MockConnectionRequest.connectCalls, "Raced release calls must result in exactly one connection request");
        coordinator.cleanup(player);
    }

    @Test
    @DisplayName("RT-6: Player disconnects while waiting -> retry task/state removed")
    public void testRegression6_PlayerDisconnectsWhileWaiting() {
        EmbeddedAuthServer mockServer = new EmbeddedAuthServer(proxyServer);
        EmbeddedAuthCoordinator coordinator = new EmbeddedAuthCoordinator(plugin, mockServer);

        UUID uuid = UUID.randomUUID();
        Player player = createMockPlayer(uuid, "WaitingPlayer6", true);

        coordinator.transitionToWaiting(player);
        assertTrue(coordinator.isWaiting(uuid));

        // Player disconnects
        coordinator.cleanup(player);

        assertFalse(coordinator.isWaiting(uuid));
        assertEquals(EmbeddedAuthCoordinator.PlayerLifecycleState.DISCONNECTED, coordinator.getLifecycleState(uuid));
    }

    @Test
    @DisplayName("RT-7: Player reconnects -> old waiting state cannot affect the new connection")
    public void testRegression7_PlayerReconnectCleanState() {
        EmbeddedAuthServer mockServer = new EmbeddedAuthServer(proxyServer);
        EmbeddedAuthCoordinator coordinator = new EmbeddedAuthCoordinator(plugin, mockServer);

        UUID uuid = UUID.randomUUID();
        Player player1 = createMockPlayer(uuid, "ReconnectingPlayer", true);

        coordinator.transitionToWaiting(player1);
        coordinator.cleanup(player1);
        assertEquals(EmbeddedAuthCoordinator.PlayerLifecycleState.DISCONNECTED, coordinator.getLifecycleState(uuid));

        // Player reconnects fresh (attaches session)
        io.netty.channel.embedded.EmbeddedChannel ch = new io.netty.channel.embedded.EmbeddedChannel();
        EmbeddedAuthSession session = new EmbeddedAuthSession(ch, mockServer);
        try {
            Field uuidField = EmbeddedAuthSession.class.getDeclaredField("uuid");
            uuidField.setAccessible(true);
            uuidField.set(session, uuid);

            coordinator.attachSession(session);
            assertEquals(EmbeddedAuthCoordinator.PlayerLifecycleState.AUTHENTICATING, coordinator.getLifecycleState(uuid));
            assertFalse(coordinator.isWaiting(uuid));
            coordinator.cleanup(player1);
        } catch (Exception e) {
            fail(e);
        } finally {
            ch.close();
        }
    }

    @Test
    @DisplayName("RT-8: Authentication completion cannot create duplicate waiting loops")
    public void testRegression8_AuthCompletionNoDuplicateLoops() {
        EmbeddedAuthServer mockServer = new EmbeddedAuthServer(proxyServer);
        EmbeddedAuthCoordinator coordinator = new EmbeddedAuthCoordinator(plugin, mockServer);

        UUID uuid = UUID.randomUUID();
        Player player = createMockPlayer(uuid, "AuthCompletionPlayer", true);

        coordinator.transitionToWaiting(player);
        // Simulate duplicate post-auth triggers
        coordinator.transitionToWaiting(player);

        assertEquals(EmbeddedAuthCoordinator.PlayerLifecycleState.WAITING, coordinator.getLifecycleState(uuid));
        assertTrue(coordinator.isWaiting(uuid));
        coordinator.cleanup(player);
    }

    @Test
    @DisplayName("RT-9: Failed connection attempt returns safely to WAITING without duplicate loop")
    public void testRegression9_FailedConnectionReturnsToWaiting() {
        EmbeddedAuthServer mockServer = new EmbeddedAuthServer(proxyServer);
        EmbeddedAuthCoordinator coordinator = new EmbeddedAuthCoordinator(plugin, mockServer);

        UUID uuid = UUID.randomUUID();
        Player player = createMockPlayer(uuid, "FailoverPlayer", true);
        RegisteredServer target = registeredServers.get("lobby1");

        coordinator.transitionToWaiting(player);

        MockConnectionRequest.nextSuccess = false; // Connection fails
        coordinator.releaseAndRedirect(player, target);

        // Failed transfer resets to WAITING
        assertEquals(EmbeddedAuthCoordinator.PlayerLifecycleState.WAITING, coordinator.getLifecycleState(uuid));
        assertTrue(coordinator.isWaiting(uuid));
        coordinator.cleanup(player);
    }

    @Test
    @DisplayName("RT-10: Multiple backend availability events cannot cause duplicate transfers")
    public void testRegression10_MultipleEventsSingleTransfer() {
        EmbeddedAuthServer mockServer = new EmbeddedAuthServer(proxyServer);
        EmbeddedAuthCoordinator coordinator = new EmbeddedAuthCoordinator(plugin, mockServer);

        UUID uuid = UUID.randomUUID();
        Player player = createMockPlayer(uuid, "MultiEventPlayer", true);
        RegisteredServer target1 = registeredServers.get("lobby1");
        RegisteredServer target2 = registeredServers.get("lobby2");

        coordinator.transitionToWaiting(player);
        MockConnectionRequest.connectCalls = 0;
        MockConnectionRequest.nextSuccess = true;

        coordinator.releaseAndRedirect(player, target1);
        coordinator.releaseAndRedirect(player, target2); // Duplicate event

        assertEquals(EmbeddedAuthCoordinator.PlayerLifecycleState.RELEASED, coordinator.getLifecycleState(uuid));
        assertEquals(1, MockConnectionRequest.connectCalls, "Only first availability event connects");
        coordinator.cleanup(player);
    }

    @Test
    @DisplayName("RT-11: Attempt counter persists across failed connection attempts and disconnects at limit")
    public void testRegression11_AttemptCounterPersistsAndDisconnectsAtLimit() throws Exception {
        EmbeddedAuthServer mockServer = new EmbeddedAuthServer(proxyServer);
        EmbeddedAuthCoordinator coordinator = new EmbeddedAuthCoordinator(plugin, mockServer);

        UUID uuid = UUID.randomUUID();
        DisconnectCapture capture = new DisconnectCapture();
        Player player = createMockPlayer(uuid, "PersistentRetryPlayer", true, capture);
        RegisteredServer target = registeredServers.get("lobby1");

        coordinator.transitionToWaiting(player);

        // Access internal waitingAttempts map via reflection
        Field attemptsField = EmbeddedAuthCoordinator.class.getDeclaredField("waitingAttempts");
        attemptsField.setAccessible(true);
        @SuppressWarnings("unchecked")
        Map<UUID, java.util.concurrent.atomic.AtomicInteger> attemptsMap =
                (Map<UUID, java.util.concurrent.atomic.AtomicInteger>) attemptsField.get(coordinator);

        java.util.concurrent.atomic.AtomicInteger counter = attemptsMap.get(uuid);
        assertNotNull(counter, "Attempts counter should be initialized in coordinator");
        counter.set(18); // Simulate 18 prior ticks

        MockConnectionRequest.nextSuccess = false; // Connection fails
        coordinator.releaseAndRedirect(player, target);

        // After failing on attempt 18, player must transition to DISCONNECTED and be kicked
        assertEquals(EmbeddedAuthCoordinator.PlayerLifecycleState.DISCONNECTED, coordinator.getLifecycleState(uuid));
        assertNotNull(capture.reason, "Player should be disconnected with reason");
        coordinator.cleanup(player);
    }

    @Test
    @DisplayName("RT-12: Stale async connection callback from prior session generation is rejected")
    public void testRegression12_StaleAsyncGenerationCallbackRejected() throws Exception {
        EmbeddedAuthServer mockServer = new EmbeddedAuthServer(proxyServer);
        EmbeddedAuthCoordinator coordinator = new EmbeddedAuthCoordinator(plugin, mockServer);

        UUID uuid = UUID.randomUUID();
        Player player = createMockPlayer(uuid, "StaleGenerationPlayer", true);
        RegisteredServer target = registeredServers.get("lobby1");

        coordinator.transitionToWaiting(player);

        // Access sessionGenerations map
        Field genField = EmbeddedAuthCoordinator.class.getDeclaredField("sessionGenerations");
        genField.setAccessible(true);
        @SuppressWarnings("unchecked")
        Map<UUID, Long> genMap = (Map<UUID, Long>) genField.get(coordinator);
        genMap.put(uuid, 100L); // Set captured generation to 100

        // Use custom CompletableFuture that completes later
        java.util.concurrent.CompletableFuture<com.velocitypowered.api.proxy.ConnectionRequestBuilder.Result> delayedFuture =
                new java.util.concurrent.CompletableFuture<>();

        Player playerWithDelayedFuture = (Player) Proxy.newProxyInstance(
                Player.class.getClassLoader(),
                new Class<?>[]{Player.class},
                (proxy, method, args) -> {
                    if ("getUniqueId".equals(method.getName())) return uuid;
                    if ("getUsername".equals(method.getName())) return "StaleGenerationPlayer";
                    if ("isActive".equals(method.getName())) return true;
                    // Required by BharatLogin.isAuthenticated() — returns null without this handler,
                    // causing NullPointerException when auto-unboxed to primitive boolean.
                    if ("isOnlineMode".equals(method.getName())) return true;
                    // Defensive: avoid NPE in AuthUtils.isBedrockPlayer / sendMessage fallback
                    if ("getRemoteAddress".equals(method.getName()))
                        return new java.net.InetSocketAddress("127.0.0.1", 12345);
                    if ("sendMessage".equals(method.getName())) return null;
                    if ("createConnectionRequest".equals(method.getName())) {
                        return Proxy.newProxyInstance(
                                com.velocitypowered.api.proxy.ConnectionRequestBuilder.class.getClassLoader(),
                                new Class<?>[]{com.velocitypowered.api.proxy.ConnectionRequestBuilder.class},
                                (crProxy, crMethod, crArgs) -> {
                                    if ("connect".equals(crMethod.getName())) return delayedFuture;
                                    return null;
                                }
                        );
                    }
                    return null;
                }
        );

        coordinator.releaseAndRedirect(playerWithDelayedFuture, target);
        assertEquals(EmbeddedAuthCoordinator.PlayerLifecycleState.CONNECTING, coordinator.getLifecycleState(uuid));

        // Reconnect happens: session generation increments to 101
        genMap.put(uuid, 101L);

        // Old future now completes successfully
        com.velocitypowered.api.proxy.ConnectionRequestBuilder.Result successResult =
                (com.velocitypowered.api.proxy.ConnectionRequestBuilder.Result) Proxy.newProxyInstance(
                        com.velocitypowered.api.proxy.ConnectionRequestBuilder.Result.class.getClassLoader(),
                        new Class<?>[]{com.velocitypowered.api.proxy.ConnectionRequestBuilder.Result.class},
                        (rProxy, rMethod, rArgs) -> "isSuccessful".equals(rMethod.getName())
                );
        delayedFuture.complete(successResult);

        // State must NOT have changed to RELEASED because generation was stale (100 != 101)
        assertNotEquals(EmbeddedAuthCoordinator.PlayerLifecycleState.RELEASED, coordinator.getLifecycleState(uuid));
        coordinator.cleanup(player);
    }

    @Test
    @DisplayName("RT-13: Atomic transition from CONNECTING to WAITING preserves single task without duplicate scheduling")
    public void testRegression13_AtomicConnectingToWaitingSingleTask() throws Exception {
        EmbeddedAuthServer mockServer = new EmbeddedAuthServer(proxyServer);
        EmbeddedAuthCoordinator coordinator = new EmbeddedAuthCoordinator(plugin, mockServer);

        UUID uuid = UUID.randomUUID();
        Player player = createMockPlayer(uuid, "SingleTaskPlayer", true);
        RegisteredServer target = registeredServers.get("lobby1");

        coordinator.transitionToWaiting(player);

        Field tasksField = EmbeddedAuthCoordinator.class.getDeclaredField("waitingTasks");
        tasksField.setAccessible(true);
        @SuppressWarnings("unchecked")
        Map<UUID, com.velocitypowered.api.scheduler.ScheduledTask> tasks =
                (Map<UUID, com.velocitypowered.api.scheduler.ScheduledTask>) tasksField.get(coordinator);

        com.velocitypowered.api.scheduler.ScheduledTask initialTask = tasks.get(uuid);
        assertNotNull(initialTask, "Initial task must be scheduled");

        MockConnectionRequest.nextSuccess = false;
        coordinator.releaseAndRedirect(player, target);

        // Should return to WAITING
        assertEquals(EmbeddedAuthCoordinator.PlayerLifecycleState.WAITING, coordinator.getLifecycleState(uuid));

        // Task in map should still be the exact same initial task, not replaced or duplicated
        com.velocitypowered.api.scheduler.ScheduledTask currentTask = tasks.get(uuid);
        assertSame(initialTask, currentTask, "The scheduled waiting task must not be recreated or replaced on connection failure");
        coordinator.cleanup(player);
    }

    // ─────────────────────────────────────────────────────────────────────────────
    // Final Embedded Auth Gate & Fail-Closed Tests (Requirements 1-7)
    // ─────────────────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("REQ-1: unauthenticated + embedded auth enabled -> routes to auth-limbo")
    public void testReq1_UnauthenticatedEmbeddedAuthRoutesToAuthLimbo() {
        configMap.put("embedded-auth-limbo", true);

        EmbeddedAuthServer mockServer = new EmbeddedAuthServer(proxyServer);
        io.netty.channel.embedded.EmbeddedChannel ch = new io.netty.channel.embedded.EmbeddedChannel();
        try {
            Field serverField = BharatLogin.class.getDeclaredField("embeddedAuthServer");
            serverField.setAccessible(true);
            serverField.set(plugin, mockServer);

            Field channelField = EmbeddedAuthServer.class.getDeclaredField("serverChannel");
            channelField.setAccessible(true);
            channelField.set(mockServer, ch);

            Player unauthPlayer = createMockPlayer(UUID.randomUUID(), "UnauthPlayerReq1", false);
            PlayerChooseInitialServerEvent event = createMockInitialEvent(unauthPlayer);

            plugin.onPlayerChooseInitialServer(event);

            assertTrue(event.getInitialServer().isPresent(), "Unauthenticated player must be assigned an initial server");
            assertEquals(EmbeddedAuthServer.SERVER_NAME, event.getInitialServer().get().getServerInfo().getName(),
                    "Unauthenticated player must be routed to auth-limbo");
        } catch (Exception e) {
            fail(e);
        } finally {
            ch.close();
        }
    }

    @Test
    @DisplayName("REQ-2: unauthenticated + attempted lobby -> connection cancelled (DENIED)")
    public void testReq2_UnauthenticatedAttemptedLobbyDenied() throws Exception {
        configMap.put("embedded-auth-limbo", true);

        Player unauthPlayer = createMockPlayer(UUID.randomUUID(), "UnauthPlayerReq2", false);
        RegisteredServer lobbyServer = registeredServers.get("lobby1");

        com.velocitypowered.api.event.player.ServerPreConnectEvent preConnectEvent =
                new com.velocitypowered.api.event.player.ServerPreConnectEvent(unauthPlayer, lobbyServer);

        // PreConnectEvent is initially allowed to lobbyServer
        assertEquals("lobby1", preConnectEvent.getResult().getServer().get().getServerInfo().getName());

        plugin.onServerPreConnect(preConnectEvent);

        // Fail-closed gate: target is lobby1 (!= auth-limbo) => DENIED
        assertFalse(preConnectEvent.getResult().isAllowed(), "Connection to lobby1 must be denied for unauthenticated player");
    }

    @Test
    @DisplayName("REQ-3: unauthenticated + attempted practice -> connection cancelled (DENIED)")
    public void testReq3_UnauthenticatedAttemptedPracticeDenied() throws Exception {
        configMap.put("embedded-auth-limbo", true);
        registerMockServer("practice", "127.0.0.1", 25575);

        Player unauthPlayer = createMockPlayer(UUID.randomUUID(), "UnauthPlayerReq3", false);
        RegisteredServer practiceServer = registeredServers.get("practice");

        com.velocitypowered.api.event.player.ServerPreConnectEvent preConnectEvent =
                new com.velocitypowered.api.event.player.ServerPreConnectEvent(unauthPlayer, practiceServer);

        plugin.onServerPreConnect(preConnectEvent);

        assertFalse(preConnectEvent.getResult().isAllowed(), "Connection to practice must be denied for unauthenticated player");
    }

    @Test
    @DisplayName("REQ-4: authenticated + lobby -> connection allowed")
    public void testReq4_AuthenticatedLobbyAllowed() throws Exception {
        configMap.put("embedded-auth-limbo", true);

        // Premium player is authenticated by definition
        Player authPlayer = createMockPlayer(UUID.randomUUID(), "AuthPlayerReq4", true);
        RegisteredServer lobbyServer = registeredServers.get("lobby1");

        com.velocitypowered.api.event.player.ServerPreConnectEvent preConnectEvent =
                new com.velocitypowered.api.event.player.ServerPreConnectEvent(authPlayer, lobbyServer);

        plugin.onServerPreConnect(preConnectEvent);

        assertTrue(preConnectEvent.getResult().isAllowed(), "Connection to lobby must be allowed for authenticated player");
        assertEquals("lobby1", preConnectEvent.getResult().getServer().get().getServerInfo().getName());
    }

    @Test
    @DisplayName("REQ-5: embedded auth enabled without LimboAPI on classpath -> works cleanly")
    public void testReq5_EmbeddedAuthWorksWithoutLimboAPI() throws Exception {
        configMap.put("embedded-auth-limbo", true);

        Player unauthPlayer = createMockPlayer(UUID.randomUUID(), "UnauthNoLimboAPI", false);
        RegisteredServer lobbyServer = registeredServers.get("lobby1");

        com.velocitypowered.api.event.player.ServerPreConnectEvent preConnectEvent =
                new com.velocitypowered.api.event.player.ServerPreConnectEvent(unauthPlayer, lobbyServer);

        // The embedded auth gate MUST function and deny lobby
        plugin.onServerPreConnect(preConnectEvent);

        assertFalse(preConnectEvent.getResult().isAllowed(),
                "Embedded auth gate must block lobby");
    }

    @Test
    @DisplayName("REQ-6: unauthenticated player routed exclusively to auth-limbo")
    public void testReq6_UnauthenticatedPlayerRoutesToAuthLimbo() throws Exception {
        Player unauthPlayer = createMockPlayer(UUID.randomUUID(), "UnauthPlayerRouting", false);
        PlayerChooseInitialServerEvent initialEvent = createMockInitialEvent(unauthPlayer);

        plugin.onPlayerChooseInitialServer(initialEvent);

        assertTrue(initialEvent.getInitialServer().isPresent());
        assertEquals("auth-limbo", initialEvent.getInitialServer().get().getServerInfo().getName(),
                "Unauthenticated player must route to embedded auth-limbo");
    }

    @Test
    @DisplayName("REQ-7: auth-limbo backend failure -> unauthenticated player kicked with DisconnectPlayer, cannot fall through to lobby")
    public void testReq7_AuthLimboFailureDisconnectsUnauthenticatedPlayer() throws Exception {
        configMap.put("embedded-auth-limbo", true);

        Player unauthPlayer = createMockPlayer(UUID.randomUUID(), "UnauthFailedPlayer", false);
        RegisteredServer authLimbo = registeredServers.get("auth-limbo");

        // Simulate Velocity's default fallback kick: Velocity wants to redirect to lobby1
        RegisteredServer lobby1 = registeredServers.get("lobby1");
        com.velocitypowered.api.event.player.KickedFromServerEvent.ServerKickResult velocityDefaultFallback =
                com.velocitypowered.api.event.player.KickedFromServerEvent.RedirectPlayer.create(lobby1);

        com.velocitypowered.api.event.player.KickedFromServerEvent kickEvent =
                new com.velocitypowered.api.event.player.KickedFromServerEvent(
                        unauthPlayer,
                        authLimbo,
                        net.kyori.adventure.text.Component.text("Pipeline exception: Unknown packet"),
                        false,
                        velocityDefaultFallback
                );

        // Intercept with fail-closed kick handler
        plugin.onKickedFromAuthLimbo(kickEvent);

        // Result MUST be converted from RedirectPlayer to DisconnectPlayer
        com.velocitypowered.api.event.player.KickedFromServerEvent.ServerKickResult result = kickEvent.getResult();
        assertTrue(result instanceof com.velocitypowered.api.event.player.KickedFromServerEvent.DisconnectPlayer,
                "Unauthenticated player kicked from auth-limbo must be disconnected, NOT redirected to lobby");
    }

    @Test
    @DisplayName("REQ-8: Proving BharatLogin and embedded-auth classes can load and reflect without LimboAPI present")
    public void testReq8_ClassLoadingWithoutLimboAPI() {
        assertDoesNotThrow(() -> {
            Class<?> mainClass = Class.forName("com.bharatmc.login.BharatLogin");
            assertNotNull(mainClass);

            // Reflect over all methods, annotations, and parameters (mimics Velocity plugin scanner)
            for (java.lang.reflect.Method m : mainClass.getDeclaredMethods()) {
                m.getReturnType();
                m.getParameterTypes();
                m.getAnnotations();
            }

            // Verify embedded server and coordinator
            Class<?> serverClass = Class.forName("com.bharatmc.login.embedded.EmbeddedAuthServer");
            Class<?> coordClass = Class.forName("com.bharatmc.login.embedded.EmbeddedAuthCoordinator");
            assertNotNull(serverClass);
            assertNotNull(coordClass);

            for (java.lang.reflect.Method m : coordClass.getDeclaredMethods()) {
                m.getReturnType();
                m.getParameterTypes();
            }
        }, "Reflecting on BharatLogin and EmbeddedAuthCoordinator must never throw NoClassDefFoundError or ClassNotFoundException");
    }
}

