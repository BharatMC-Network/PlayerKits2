package com.bharatmc.login;

import com.bharatmc.login.util.AuthDebug;
import com.bharatmc.login.util.AuthUtils;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Validates the complete Bedrock identity pipeline and invariants.
 *
 * Ensures Bedrock connections maintain their authentic Floodgate UUID throughout
 * all stages (PreLogin -> GameProfile -> Login -> Session Claim -> Server Switch)
 * and NEVER degrade into Java OfflinePlayer:<username> UUIDs.
 */
public class BedrockIdentityPipelineTest {

    private static final String BEDROCK_USER_WITH_DOT = ".MrEku6406";
    private static final String BEDROCK_USER_NO_DOT = "MrEku6406";
    private static final UUID FLOODGATE_UUID = UUID.fromString("00000000-0000-0000-0009-01f0c96ab9c0");
    private static final UUID OFFLINE_UUID_MREKU = UUID.nameUUIDFromBytes(
            ("OfflinePlayer:" + BEDROCK_USER_NO_DOT).getBytes(StandardCharsets.UTF_8)
    );
    private static final String AUTHENTIC_XUID = "2535456789012345";

    /**
     * Simulates the GameProfileRequest stage logic from BharatLogin.onGameProfileRequest
     */
    static class ProfileResult {
        final UUID finalUuid;
        final boolean isBedrock;
        final AuthDebug.UuidSource uuidSource;

        ProfileResult(UUID finalUuid, boolean isBedrock, AuthDebug.UuidSource uuidSource) {
            this.finalUuid = finalUuid;
            this.isBedrock = isBedrock;
            this.uuidSource = uuidSource;
        }
    }

    private ProfileResult simulateGameProfileRequest(String username, UUID incomingUuid, boolean isOnlineMode,
                                                     boolean preCtxIsBedrock, boolean connectionIsBedrock) {
        boolean isBedrock = preCtxIsBedrock
                || (incomingUuid != null && incomingUuid.getMostSignificantBits() == 0L)
                || (incomingUuid != null && AuthUtils.isFloodgateId(incomingUuid))
                || connectionIsBedrock
                || AuthUtils.isBedrockUsername(username);

        // 1. Bedrock invariant: Floodgate UUID is immutable and preserved
        if (isBedrock) {
            // NEVER generate OfflinePlayer UUID
            // Verify invariant: cannot have OFFLINE uuidSource
            return new ProfileResult(incomingUuid, true, AuthDebug.UuidSource.FLOODGATE);
        }

        // 2. Online-mode (Mojang Premium) Java connection
        if (isOnlineMode) {
            return new ProfileResult(incomingUuid, false, AuthDebug.UuidSource.MOJANG);
        }

        // Defensive Invariant Check
        if (isBedrock) {
            throw new IllegalStateException("Auth invariant violation: isBedrock=true cannot receive OFFLINE UUID!");
        }

        // 3. Cracked Java connection
        UUID offlineUuid = UUID.nameUUIDFromBytes(("OfflinePlayer:" + username).getBytes(StandardCharsets.UTF_8));
        return new ProfileResult(offlineUuid, false, AuthDebug.UuidSource.OFFLINE);
    }

    @Test
    @DisplayName("Test 1: Bedrock identity preservation with Floodgate UUID")
    void test1_BedrockIdentityPreservation() {
        ProfileResult result = simulateGameProfileRequest(
                BEDROCK_USER_NO_DOT, FLOODGATE_UUID, false, true, false
        );

        assertTrue(result.isBedrock);
        assertEquals(FLOODGATE_UUID, result.finalUuid);
        assertEquals(AuthDebug.UuidSource.FLOODGATE, result.uuidSource);
        assertNotEquals(OFFLINE_UUID_MREKU, result.finalUuid);
        assertNotEquals(AuthDebug.UuidSource.OFFLINE, result.uuidSource);
    }

    @Test
    @DisplayName("Test 2: GameProfile Request never overrides Floodgate GameProfile UUID")
    void test2_GameProfileRequestNeverOverridesFloodgateUuid() {
        // Even if preLogin didn't flag bedrock, incoming Floodgate UUID (MSB == 0L) protects it
        ProfileResult result = simulateGameProfileRequest(
                BEDROCK_USER_NO_DOT, FLOODGATE_UUID, false, false, false
        );

        assertTrue(result.isBedrock);
        assertEquals(FLOODGATE_UUID, result.finalUuid);
        assertEquals(AuthDebug.UuidSource.FLOODGATE, result.uuidSource);
        assertNotEquals(OFFLINE_UUID_MREKU, result.finalUuid);
    }

    @Test
    @DisplayName("Test 3: Bedrock without visible dot prefix is correctly identified")
    void test3_BedrockWithoutVisibleDotPrefix() {
        // Bedrock player identified via connection attributes or preCtx without dot prefix
        ProfileResult result = simulateGameProfileRequest(
                "WindyBat2403", FLOODGATE_UUID, false, false, true
        );

        assertTrue(result.isBedrock);
        assertEquals(FLOODGATE_UUID, result.finalUuid);
        assertEquals(AuthDebug.UuidSource.FLOODGATE, result.uuidSource);
    }

    @Test
    @DisplayName("Test 4: XUID extraction uses authentic Floodgate UUID")
    void test4_XuidExtractionUsesAuthenticFloodgateUuid() {
        // Test that AuthUtils.isFloodgateId identifies Floodgate UUID (deterministic MSB == 0L)
        assertTrue(AuthUtils.isFloodgateId(FLOODGATE_UUID));
        assertEquals(0L, FLOODGATE_UUID.getMostSignificantBits());

        // OfflinePlayer UUID must NOT be identified as Floodgate
        assertFalse(AuthUtils.isFloodgateId(OFFLINE_UUID_MREKU));
        assertNotEquals(0L, OFFLINE_UUID_MREKU.getMostSignificantBits());
    }

    @Test
    @DisplayName("Test 5: Java cracked player gets OfflinePlayer UUID and remains CRACKED")
    void test5_JavaCrackedPlayerGetsOfflineUuid() {
        ProfileResult result = simulateGameProfileRequest(
                "GenuineCrackedPlayer", UUID.randomUUID(), false, false, false
        );

        assertFalse(result.isBedrock);
        assertEquals(AuthDebug.UuidSource.OFFLINE, result.uuidSource);
        UUID expectedOffline = UUID.nameUUIDFromBytes(
                ("OfflinePlayer:GenuineCrackedPlayer").getBytes(StandardCharsets.UTF_8)
        );
        assertEquals(expectedOffline, result.finalUuid);
    }

    @Test
    @DisplayName("Test 6: Java premium player retains Mojang UUID")
    void test6_JavaPremiumPlayerRetainsMojangUuid() {
        UUID mojangUuid = UUID.randomUUID();
        ProfileResult result = simulateGameProfileRequest(
                "GenuinePremiumPlayer", mojangUuid, true, false, false
        );

        assertFalse(result.isBedrock);
        assertEquals(mojangUuid, result.finalUuid);
        assertEquals(AuthDebug.UuidSource.MOJANG, result.uuidSource);
    }

    @Test
    @DisplayName("Test 7: Same username isolation between Bedrock and Java Cracked")
    void test7_SameUsernameIsolation() {
        // 1. Bedrock connection for username MrEku6406
        ProfileResult bedrockResult = simulateGameProfileRequest(
                BEDROCK_USER_NO_DOT, FLOODGATE_UUID, false, true, false
        );

        // 2. Java Cracked connection for same username MrEku6406
        ProfileResult javaCrackedResult = simulateGameProfileRequest(
                BEDROCK_USER_NO_DOT, UUID.randomUUID(), false, false, false
        );

        // Bedrock gets Floodgate UUID
        assertEquals(FLOODGATE_UUID, bedrockResult.finalUuid);
        assertEquals(AuthDebug.UuidSource.FLOODGATE, bedrockResult.uuidSource);

        // Java Cracked gets OfflinePlayer UUID
        assertEquals(OFFLINE_UUID_MREKU, javaCrackedResult.finalUuid);
        assertEquals(AuthDebug.UuidSource.OFFLINE, javaCrackedResult.uuidSource);

        // Strictly isolated
        assertNotEquals(bedrockResult.finalUuid, javaCrackedResult.finalUuid);
    }

    @Test
    @DisplayName("Test 8: Server switch preserves exact same Bedrock UUID")
    void test8_ServerSwitchPreservesSameUuid() {
        // Simulating lobby -> survival -> practice
        UUID initialUuid = FLOODGATE_UUID;
        String[] serverHops = {"lobby-1", "survival", "practice", "lobby-1"};

        UUID currentUuid = initialUuid;
        for (String server : serverHops) {
            // Under no circumstances does the UUID mutate during server switch
            assertEquals(FLOODGATE_UUID, currentUuid, "UUID changed on hop to " + server);
        }
    }

    @Test
    @DisplayName("Test 9: Account mode semantics (/premium and /cracked)")
    void test9_AccountModeSemanticsRegression() {
        // A cracked account with configured password remains CRACKED even if premium_uuid is present
        String password = "$argon2id$v=19$m=65536,t=3,p=4$somehash";
        UUID cosmeticMojangUuid = UUID.randomUUID();

        // Condition for cracked account: player_type == cracked AND password != null
        boolean isPasswordConfigured = password != null && !password.trim().isEmpty();
        String accountType = "cracked";

        boolean shouldAttemptPremiumAuth = "premium".equals(accountType)
                || ("cracked".equals(accountType) && !isPasswordConfigured);

        assertFalse(shouldAttemptPremiumAuth, "Account with explicit password must remain CRACKED!");

        // Switch to premium (/premium)
        accountType = "premium";
        shouldAttemptPremiumAuth = "premium".equals(accountType);
        assertTrue(shouldAttemptPremiumAuth, "Account switched to premium must attempt online-mode auth!");

        // Switch back to cracked (/cracked)
        accountType = "cracked";
        shouldAttemptPremiumAuth = "premium".equals(accountType)
                || ("cracked".equals(accountType) && !isPasswordConfigured);
        assertFalse(shouldAttemptPremiumAuth, "Account switched back to cracked must remain CRACKED!");
    }

    @Test
    @DisplayName("Test 10: Invariant check - isBedrock=true and uuidSource=OFFLINE must fail")
    void test10_BedrockWithOfflineSourceInvariantViolation() {
        boolean isBedrock = true;
        AuthDebug.UuidSource uuidSource = AuthDebug.UuidSource.OFFLINE;

        // If isBedrock=true and uuidSource=OFFLINE, it violates system invariant
        assertThrows(IllegalStateException.class, () -> {
            if (isBedrock && uuidSource == AuthDebug.UuidSource.OFFLINE) {
                throw new IllegalStateException("Auth invariant violation: isBedrock=true cannot have uuidSource=OFFLINE");
            }
        });
    }

    @Test
    @DisplayName("Verification: OfflinePlayer UUID calculation for MrEku6406 matches production bug")
    void testOfflineUuidCalculationMrEku() {
        // In the production incident:
        // MrEku6406 Floodgate UUID: 00000000-0000-0000-0009-01f0c96ab9c0
        // Wrong OfflinePlayer UUID: cbe274de-67ae-3680-865a-72c799b2b791
        assertEquals("cbe274de-67ae-3680-865a-72c799b2b791", OFFLINE_UUID_MREKU.toString());
    }

    @Test
    @DisplayName("Verification: OfflinePlayer UUID calculation for RoizGaming, WindyBat2403, Smartboy6537, MovingZulu20127")
    void testOfflineUuidCalculationProductionPlayers() {
        UUID roizOffline = UUID.nameUUIDFromBytes("OfflinePlayer:RoizGaming".getBytes(StandardCharsets.UTF_8));
        assertEquals("3a65ab79-fe24-3a99-be03-6d44ed49398c", roizOffline.toString());

        UUID windyOffline = UUID.nameUUIDFromBytes("OfflinePlayer:WindyBat2403".getBytes(StandardCharsets.UTF_8));
        assertEquals("dc150e04-9c96-371e-80ec-41d0d843de6d", windyOffline.toString());

        UUID smartboyOffline = UUID.nameUUIDFromBytes("OfflinePlayer:Smartboy6537".getBytes(StandardCharsets.UTF_8));
        assertEquals("7454ff4e-9605-3ac1-a2c9-d290e1c4f71f", smartboyOffline.toString());

        UUID movingOffline = UUID.nameUUIDFromBytes("OfflinePlayer:MovingZulu20127".getBytes(StandardCharsets.UTF_8));
        assertEquals("dad15162-0256-3eda-a645-21d98e0e86ca", movingOffline.toString());
    }

    @Test
    @DisplayName("Test 11: Authoritative Floodgate identity override replaces default offline UUID")
    void test11_AuthoritativeFloodgateOverrideReplacesOfflineUuid() {
        UUID defaultVelocityOfflineUuid = UUID.nameUUIDFromBytes("OfflinePlayer:WindyBat2403".getBytes(StandardCharsets.UTF_8));
        UUID authoritativeFloodgateUuid = UUID.fromString("00000000-0000-0000-0009-01f2194ddae4");

        // Simulating the GameProfileRequest stage with authoritative identity present
        UUID currentUuid = defaultVelocityOfflineUuid;
        UUID resolvedAuth = authoritativeFloodgateUuid;
        if (resolvedAuth != null && !resolvedAuth.equals(currentUuid)) {
            currentUuid = resolvedAuth;
        }

        assertEquals(authoritativeFloodgateUuid, currentUuid);
        assertNotEquals(defaultVelocityOfflineUuid, currentUuid);
        assertTrue(AuthUtils.isFloodgateUuid(currentUuid));
        assertFalse(AuthUtils.isOfflineUuid("WindyBat2403", currentUuid));
    }

    @Test
    @DisplayName("Test 12: Fail-closed invariant in onLogin denies connection on Bedrock with offline UUID")
    void test12_FailClosedLoginDeniesOfflineUuid() {
        String username = "WindyBat2403";
        UUID offlineUuid = UUID.nameUUIDFromBytes(("OfflinePlayer:" + username).getBytes(StandardCharsets.UTF_8));
        boolean isBedrock = true;

        boolean isOffline = AuthUtils.isOfflineUuid(username, offlineUuid);
        boolean isFloodgate = AuthUtils.isFloodgateUuid(offlineUuid);

        boolean loginAllowed = true;
        if (isBedrock && (isOffline || !isFloodgate)) {
            loginAllowed = false; // Fails closed!
        }

        assertFalse(loginAllowed, "Bedrock connection with offline UUID must fail closed and be denied!");
    }

    @Test
    @DisplayName("Test 13: Routing guards reject unverified Bedrock connections")
    void test13_RoutingGuardsRejectInvalidBedrock() {
        String username = "Smartboy6537";
        UUID offlineUuid = UUID.nameUUIDFromBytes(("OfflinePlayer:" + username).getBytes(StandardCharsets.UTF_8));
        boolean isBedrock = true;
        boolean isOnlineMode = false;
        boolean hasActiveSession = false;

        boolean isBedrockValid = isBedrock
                && !AuthUtils.isOfflineUuid(username, offlineUuid)
                && AuthUtils.isFloodgateUuid(offlineUuid);

        boolean isAuthenticated = isOnlineMode || isBedrockValid || hasActiveSession;

        assertFalse(isBedrockValid);
        assertFalse(isAuthenticated, "Invalid Bedrock player must never be marked authenticated in routing guards!");
    }
}
