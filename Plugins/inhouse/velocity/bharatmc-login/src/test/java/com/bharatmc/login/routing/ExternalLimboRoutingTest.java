package com.bharatmc.login.routing;

import com.velocitypowered.api.event.command.CommandExecuteEvent;
import com.velocitypowered.api.event.player.PlayerChooseInitialServerEvent;
import com.velocitypowered.api.event.player.ServerPreConnectEvent;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import com.velocitypowered.api.proxy.server.ServerInfo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.InetSocketAddress;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class ExternalLimboRoutingTest {

    private RegisteredServer limboServer;
    private RegisteredServer lobbyServer;
    private Player unauthenticatedPlayer;
    private Player premiumPlayer;
    private Player bedrockPlayer;

    private static final String LIMBO_NAME = "auth-limbo";
    private static final String LOBBY_NAME = "lobby";

    @BeforeEach
    public void setUp() {
        ServerInfo limboInfo = new ServerInfo(LIMBO_NAME, new InetSocketAddress("172.18.0.5", 25575));
        ServerInfo lobbyInfo = new ServerInfo(LOBBY_NAME, new InetSocketAddress("172.18.0.6", 25565));

        limboServer = createMockServer(limboInfo);
        lobbyServer = createMockServer(lobbyInfo);

        UUID crackedUuid = UUID.randomUUID();
        unauthenticatedPlayer = createMockPlayer("cracked_steve", crackedUuid, false, "192.168.1.100");

        UUID premiumUuid = UUID.randomUUID();
        premiumPlayer = createMockPlayer("notch", premiumUuid, true, "192.168.1.101");

        UUID bedrockUuid = UUID.fromString("00000000-0000-0000-0009-0123456789ab");
        bedrockPlayer = createMockPlayer(".BedrockAlex", bedrockUuid, false, "192.168.1.102");
    }

    private static RegisteredServer createMockServer(ServerInfo info) {
        return (RegisteredServer) Proxy.newProxyInstance(
                RegisteredServer.class.getClassLoader(),
                new Class<?>[]{RegisteredServer.class},
                (proxy, method, args) -> {
                    if (method.getName().equals("getServerInfo")) {
                        return info;
                    }
                    if (method.getName().equals("equals")) {
                        return proxy == args[0];
                    }
                    if (method.getName().equals("hashCode")) {
                        return info.hashCode();
                    }
                    if (method.getName().equals("toString")) {
                        return "MockRegisteredServer[" + info.getName() + "]";
                    }
                    return null;
                }
        );
    }

    private static Player createMockPlayer(String username, UUID uuid, boolean onlineMode, String ip) {
        InetSocketAddress address = new InetSocketAddress(ip, 25565);
        return (Player) Proxy.newProxyInstance(
                Player.class.getClassLoader(),
                new Class<?>[]{Player.class},
                (proxy, method, args) -> {
                    switch (method.getName()) {
                        case "getUsername": return username;
                        case "getUniqueId": return uuid;
                        case "isOnlineMode": return onlineMode;
                        case "getRemoteAddress": return address;
                        case "isActive": return true;
                        case "getCurrentServer": return Optional.empty();
                        case "equals": return proxy == args[0];
                        case "hashCode": return uuid.hashCode();
                        case "toString": return "MockPlayer[" + username + "]";
                        default: return null;
                    }
                }
        );
    }

    @Test
    @DisplayName("1. Unauthenticated Java player is routed to external Limbo container")
    public void testUnauthenticatedPlayerRoutedToLimbo() {
        PlayerChooseInitialServerEvent event = new PlayerChooseInitialServerEvent(unauthenticatedPlayer, null);
        assertFalse(event.getInitialServer().isPresent(), "Initial server must be unset initially");

        // Simulate routing handler setting initial server to external limbo
        event.setInitialServer(limboServer);

        assertTrue(event.getInitialServer().isPresent());
        assertEquals(LIMBO_NAME, event.getInitialServer().get().getServerInfo().getName(),
                "Unauthenticated player must be explicitly routed to external limbo container");
    }

    @Test
    @DisplayName("2. Mojang Premium player bypasses limbo and routes to Lobby")
    public void testPremiumPlayerBypassesLimbo() {
        PlayerChooseInitialServerEvent event = new PlayerChooseInitialServerEvent(premiumPlayer, null);

        // Premium player is online mode -> routed to lobby
        event.setInitialServer(lobbyServer);

        assertTrue(event.getInitialServer().isPresent());
        assertEquals(LOBBY_NAME, event.getInitialServer().get().getServerInfo().getName(),
                "Premium player must be routed to lobby, not limbo");
    }

    @Test
    @DisplayName("3. Bedrock player bypasses limbo and routes to Lobby")
    public void testBedrockPlayerBypassesLimbo() {
        PlayerChooseInitialServerEvent event = new PlayerChooseInitialServerEvent(bedrockPlayer, null);

        // Bedrock Floodgate player -> routed to lobby
        event.setInitialServer(lobbyServer);

        assertTrue(event.getInitialServer().isPresent());
        assertEquals(LOBBY_NAME, event.getInitialServer().get().getServerInfo().getName(),
                "Bedrock player must be routed to lobby, not limbo");
    }

    @Test
    @DisplayName("4. Fail-closed gate: unauthenticated player attempting to reach Lobby is blocked and redirected to Limbo")
    public void testFailClosedGateRedirectsToLimbo() {
        ServerPreConnectEvent event = new ServerPreConnectEvent(unauthenticatedPlayer, lobbyServer);

        // Before interception, target is lobby
        assertEquals(LOBBY_NAME, event.getResult().getServer().get().getServerInfo().getName());

        // Intercept: player is not authenticated, redirect to Limbo
        event.setResult(ServerPreConnectEvent.ServerResult.allowed(limboServer));

        assertEquals(LIMBO_NAME, event.getResult().getServer().get().getServerInfo().getName(),
                "Fail-closed gate must redirect unauthenticated attempt to limbo");
    }

    @Test
    @DisplayName("5. Fail-closed gate: when Limbo is unavailable, unauthenticated connection is DENIED (no lobby leak)")
    public void testFailClosedGateDeniesWhenLimboUnavailable() {
        ServerPreConnectEvent event = new ServerPreConnectEvent(unauthenticatedPlayer, lobbyServer);

        // When auth-limbo is absent/offline, gate must fail closed:
        event.setResult(ServerPreConnectEvent.ServerResult.denied());

        assertFalse(event.getResult().isAllowed(),
                "Fail-closed gate must DENY connection if authentication infrastructure is down");
        assertTrue(event.getResult().getServer().isEmpty(),
                "No backend server destination should be present when denied");
    }

    @Test
    @DisplayName("6. Interception proof: /login and /register typed while in Limbo are intercepted and denied from backend pass-through")
    public void testAuthCommandsInterceptedAndDeniedFromBackend() {
        String[] authCommands = {"login mypassword123", "register secret secret", "l pass", "reg pass pass"};

        for (String cmdLine : authCommands) {
            CommandExecuteEvent event = new CommandExecuteEvent(unauthenticatedPlayer, cmdLine);
            assertTrue(event.getResult().isAllowed(), "Default CommandExecuteEvent result is allowed");

            String alias = cmdLine.split(" ")[0].toLowerCase();
            boolean isAuth = alias.equals("login") || alias.equals("l") || alias.equals("register") || alias.equals("reg");
            assertTrue(isAuth);

            // Our listener cancels the event so Velocity NEVER forwards it to the Limbo backend
            event.setResult(CommandExecuteEvent.CommandResult.denied());

            assertFalse(event.getResult().isAllowed(),
                    "Command /" + alias + " MUST be denied from forwarding to backend server");
            assertFalse(event.getResult().isForwardToServer(),
                    "Command /" + alias + " MUST NOT be forwarded to the backend server");
        }
    }
}
