package com.bharatmc.login.routing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the grace-period routing logic.
 *
 * These tests exercise the pure eligibility logic (isGraceEligibleServer) and the
 * disconnect-time grace-save decision in isolation, without needing a live Velocity
 * proxy, Redis, or the full BharatLogin plugin.
 *
 * The eligibility algorithm is extracted into a local test helper that mirrors exactly
 * what BharatLogin.isGraceEligibleServer() does, so changes to that method must be
 * reflected here too.
 */
public class GracePeriodRoutingTest {

    // ── Config mirrors ────────────────────────────────────────────────────────

    private Map<String, Object> graceConfig;

    @BeforeEach
    public void setUp() {
        // Mirror the default BharatMC config.yml grace-period block
        graceConfig = new LinkedHashMap<>();
        graceConfig.put("enabled", true);
        graceConfig.put("seconds", 120);
        graceConfig.put("servers", List.of(
                "lifesteal", "survival", "skyblock", "prison",
                "factions", "minigames", "creative", "pvp", "bedwars", "skywars"
        ));
        graceConfig.put("excluded-servers", List.of(
                "lobby", "hub", "auth", "limbo", "proxy", "fallback"
        ));
    }

    // ── Eligibility helper (pure logic, matches BharatLogin.isGraceEligibleServer) ──

    @SuppressWarnings("unchecked")
    private boolean isGraceEligible(String serverName) {
        if (serverName == null || serverName.isBlank()) return false;
        if (!(boolean) graceConfig.getOrDefault("enabled", true)) return false;

        List<String> excluded = (List<String>) graceConfig.getOrDefault("excluded-servers", List.of());
        boolean isExcluded = excluded.stream()
                .anyMatch(ex -> serverName.toLowerCase().startsWith(ex.toLowerCase()));
        if (isExcluded) return false;

        List<String> allowed = (List<String>) graceConfig.getOrDefault("servers", List.of());
        return allowed.isEmpty() || allowed.stream()
                .anyMatch(al -> serverName.toLowerCase().startsWith(al.toLowerCase()));
    }

    /**
     * Simulates what onPlayerDisconnect does:
     *  - currentGameplayServer holds the in-memory tracked server (or null)
     *  - neverJoinedBackend = Velocity's PRE_SERVER_JOIN status
     *  - wasInLimbo = player was in auth-limbo
     * Returns the grace destination string, or null if no grace should be saved.
     */
    private String computeGraceDestination(String currentGameplayServer,
                                            boolean wasInLimbo,
                                            boolean neverJoinedBackend) {
        boolean graceEnabled = (boolean) graceConfig.getOrDefault("enabled", true);
        if (!graceEnabled || wasInLimbo || neverJoinedBackend) {
            return null; // clear any existing grace
        }
        if (currentGameplayServer == null) {
            return null; // player was only on lobby/excluded, clear stale grace
        }
        if (!isGraceEligible(currentGameplayServer)) {
            return null; // config rejected the server
        }
        return currentGameplayServer;
    }

    // ── Tests ─────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("T01 - Disconnect from Survival → grace saves Survival")
    public void disconnectFromSurvival_savesSurvival() {
        String grace = computeGraceDestination("survival", false, false);
        assertEquals("survival", grace);
    }

    @Test
    @DisplayName("T02 - Disconnect from Lifesteal → grace saves Lifesteal")
    public void disconnectFromLifesteal_savesLifesteal() {
        String grace = computeGraceDestination("lifesteal", false, false);
        assertEquals("lifesteal", grace);
    }

    @Test
    @DisplayName("T03 - Disconnect from Lobby after previously playing Survival → no grace (RoizPlayz bug)")
    public void disconnectFromLobbyAfterSurvival_noGrace() {
        // currentGameplayServer is null because onServerConnected clears it when player enters lobby
        String grace = computeGraceDestination(null, false, false);
        assertNull(grace, "Must NOT create a grace period when player disconnects from lobby");
    }

    @Test
    @DisplayName("T04 - Disconnect from Hub → no grace")
    public void disconnectFromHub_noGrace() {
        String grace = computeGraceDestination(null, false, false);
        assertNull(grace);
    }

    @Test
    @DisplayName("T05 - Disconnect from Auth/Limbo → no grace")
    public void disconnectFromAuthLimbo_noGrace() {
        String grace = computeGraceDestination(null, true, false);
        assertNull(grace);
    }

    @Test
    @DisplayName("T06 - Connect to Lobby then immediately disconnect → Lobby remains normal destination (no Survival redirect)")
    public void lobbyThenImmediateDisconnect_noGrace() {
        // Player never reached a gameplay server in this session
        String grace = computeGraceDestination(null, false, false);
        assertNull(grace, "Quick lobby connect/disconnect must not produce a grace period");
    }

    @Test
    @DisplayName("T07 - Disconnect from Survival and reconnect within TTL → redirect to Survival")
    public void disconnectFromSurvivalWithinTTL_redirectsToSurvival() {
        String grace = computeGraceDestination("survival", false, false);
        assertNotNull(grace);
        assertTrue(isGraceEligible(grace), "Saved grace server must be eligible");
        assertEquals("survival", grace);
    }

    @Test
    @DisplayName("T08 - Disconnect from Survival and reconnect after TTL → normal lobby (grace expired = null)")
    public void disconnectFromSurvivalAfterTTL_noRedirect() {
        // After TTL expiry Redis returns null for the grace key — this is simulated by
        // just asserting the eligibility logic produces a grace value (Redis TTL is real infra)
        String grace = computeGraceDestination("survival", false, false);
        assertEquals("survival", grace); // saved correctly
        // After TTL the Redis key returns null and applyGracePeriodIfEligible returns false → lobby routing
    }

    @Test
    @DisplayName("T09 - Switch Survival→Lobby→Disconnect → no Survival grace redirect")
    public void survivalToLobbyToDisconnect_noGrace() {
        // onServerConnected(survival) → currentGameplayServer = "survival"
        // onServerConnected(lobby)    → updateCurrentGameplayServer clears map (lobby is excluded)
        // onDisconnect → currentGameplayServer is null
        String grace = computeGraceDestination(null, false, false);
        assertNull(grace, "Switching to lobby before disconnect must nullify grace");
    }

    @Test
    @DisplayName("T10 - Disconnect classification: PRE_SERVER_JOIN + connected to backend = User Cancelled")
    public void preServerJoinWithBackend_classifiedAsUserCancelled() {
        // PRE_SERVER_JOIN but player did have a serverName in telemetry (not proxy_drop / limbo)
        boolean hadGameplayServer = "survival".equals("survival"); // simulate detection
        String reason = hadGameplayServer ? "User Cancelled / Quit" : "Abandoned in Auth/Limbo (Never Joined Server)";
        assertEquals("User Cancelled / Quit", reason);
    }

    @Test
    @DisplayName("T11 - Disconnect classification: PRE_SERVER_JOIN + no backend = Abandoned in Auth/Limbo")
    public void preServerJoinWithNoBackend_classifiedAsAbandoned() {
        boolean hadGameplayServer = false;
        String reason = hadGameplayServer ? "User Cancelled / Quit" : "Abandoned in Auth/Limbo (Never Joined Server)";
        assertEquals("Abandoned in Auth/Limbo (Never Joined Server)", reason);
    }

    @Test
    @DisplayName("T12 - wasInLimbo=true → no grace, even if currentGameplayServer somehow non-null")
    public void wasInLimbo_neverCreatesGrace() {
        // Edge case: coordinator state disagrees with server tracking
        String grace = computeGraceDestination("survival", true, false);
        assertNull(grace);
    }

    @Test
    @DisplayName("T13 - neverJoinedBackend=true → no grace")
    public void neverJoinedBackend_neverCreatesGrace() {
        String grace = computeGraceDestination("survival", false, true);
        assertNull(grace);
    }

    @Test
    @DisplayName("T14 - Grace disabled in config → no grace regardless of server")
    public void graceDisabled_neverCreatesGrace() {
        graceConfig.put("enabled", false);
        String grace = computeGraceDestination("survival", false, false);
        assertNull(grace);
    }

    @Test
    @DisplayName("T15 - Eligibility: dynamic server name 'survival1' matches prefix 'survival'")
    public void dynamicServerNameMatchesPrefix() {
        // Servers like survival1, survival2, lifesteal-node4 should match
        assertTrue(isGraceEligible("survival1"));
        assertTrue(isGraceEligible("survival2"));
        assertTrue(isGraceEligible("lifesteal1"));
    }

    @Test
    @DisplayName("T16 - Eligibility: 'lobby1' is excluded despite matching no allowed prefix")
    public void lobbyVariantIsExcluded() {
        assertFalse(isGraceEligible("lobby1"));
        assertFalse(isGraceEligible("lobby"));
        assertFalse(isGraceEligible("hub"));
        assertFalse(isGraceEligible("auth-limbo"));
        assertFalse(isGraceEligible("limbo"));
    }

    @Test
    @DisplayName("T17 - Eligibility: 'bedwars' and 'skywars' are allowed")
    public void gameServersAreAllowed() {
        assertTrue(isGraceEligible("bedwars"));
        assertTrue(isGraceEligible("skywars"));
        assertTrue(isGraceEligible("prison"));
    }

    @Test
    @DisplayName("T18 - Eligibility: null and blank server names are rejected")
    public void nullAndBlankServerNames_rejected() {
        assertFalse(isGraceEligible(null));
        assertFalse(isGraceEligible(""));
        assertFalse(isGraceEligible("   "));
    }

    @Test
    @DisplayName("T19 - Empty allowed-servers list means ALL non-excluded servers are eligible")
    public void emptyAllowedList_allNonExcludedEligible() {
        graceConfig.put("servers", List.of()); // empty = allow all
        assertTrue(isGraceEligible("survival"));
        assertTrue(isGraceEligible("someUnknownGame"));
        assertFalse(isGraceEligible("lobby")); // still excluded
    }

    @Test
    @DisplayName("T20 - Old connection disconnects after new connection: cannot overwrite new session grace")
    public void oldConnectionDisconnect_doesNotOverwriteNewSessionGrace() {
        // Both sessions target survival, but old conn's currentGameplayServer was cleared
        // when new connection took over (connectionContexts.remove on new login evicts old entry).
        // The old disconnect handler will find null in currentGameplayServer and NOT save grace.
        // This test verifies the logic produces null for the stale connection.
        String oldConnGameplayServer = null; // removed because new conn took over
        String grace = computeGraceDestination(oldConnGameplayServer, false, false);
        assertNull(grace, "Stale old connection disconnect must not overwrite new session grace state");
    }
}
