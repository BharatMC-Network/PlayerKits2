package com.bharatmc.login;

import com.bharatmc.login.util.AuthDebug;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class PremiumCrackedDetectionTest {

    // Simulates the generic decision logic implemented in doPreLogin
    static class DecisionResult {
        final boolean isPremium;
        final AuthDebug.DecisionReason reason;
        final AuthDebug.UuidSource uuidSource;
        final UUID resolvedUuid;

        DecisionResult(boolean isPremium, AuthDebug.DecisionReason reason, AuthDebug.UuidSource uuidSource, UUID resolvedUuid) {
            this.isPremium = isPremium;
            this.reason = reason;
            this.uuidSource = uuidSource;
            this.resolvedUuid = resolvedUuid;
        }
    }

    private DecisionResult evaluatePreLogin(String username, boolean isBedrock, String dbAccountType,
                                            UUID dbPremiumUuid, String dbPassword,
                                            UUID mojangApiUuid, boolean mojangApiAvailable) throws Exception {
        if (isBedrock) {
            return new DecisionResult(false, AuthDebug.DecisionReason.FLOODGATE_DETECTED, AuthDebug.UuidSource.FLOODGATE, null);
        }

        boolean passwordConfigured = (dbPassword != null && !dbPassword.trim().isEmpty());
        boolean isPremium = false;
        AuthDebug.DecisionReason decisionReason = null;
        UUID resolvedMojangUuid = null;
        String accountType = dbAccountType;

        if ("premium".equals(accountType)) {
            // Case A: Explicit premium account -> authenticate through Mojang/online mode.
            // Preserves Mojang UUID.
            if (dbPremiumUuid != null) {
                isPremium = true;
                resolvedMojangUuid = dbPremiumUuid;
                decisionReason = AuthDebug.DecisionReason.KNOWN_PREMIUM_ACCOUNT;
            } else {
                if (mojangApiAvailable) {
                    if (mojangApiUuid != null) {
                        isPremium = true;
                        resolvedMojangUuid = mojangApiUuid;
                        decisionReason = AuthDebug.DecisionReason.MOJANG_PROFILE_MATCH;
                    } else {
                        isPremium = false;
                        decisionReason = AuthDebug.DecisionReason.MOJANG_PROFILE_NOT_FOUND;
                    }
                } else {
                    isPremium = true;
                    decisionReason = AuthDebug.DecisionReason.MOJANG_UNAVAILABLE_DB_PREMIUM_FALLBACK;
                }
            }
        } else if ("cracked".equals(accountType)) {
            if (passwordConfigured) {
                // Case B: Intentionally cracked account (player_type = cracked AND configured password)
                // Player has an explicit in-game password and explicitly chose cracked authentication.
                // CRITICAL RULE: Even if premium_uuid IS NOT NULL, the account must NOT become premium!
                isPremium = false;
                decisionReason = AuthDebug.DecisionReason.KNOWN_CRACKED_ACCOUNT;
            } else {
                // Case C: Cracked database row with NO configured password (NULL, empty, or whitespace)
                // Stale/transitional account state (e.g. RoizPlayz). Enter Mojang verification path.
                decisionReason = AuthDebug.DecisionReason.CRACKED_ACCOUNT_WITHOUT_CONFIGURED_PASSWORD;
                accountType = null;
            }
        } else if ("bedrock".equals(accountType)) {
            isPremium = false;
            decisionReason = AuthDebug.DecisionReason.FLOODGATE_DETECTED;
        }

        if (accountType == null) {
            if (!mojangApiAvailable) {
                throw new Exception("MOJANG_TIMEOUT");
            }
            if (mojangApiUuid != null) {
                isPremium = true;
                resolvedMojangUuid = mojangApiUuid;
                decisionReason = AuthDebug.DecisionReason.MOJANG_AUTH_SUCCESS;
            } else {
                isPremium = false;
                decisionReason = AuthDebug.DecisionReason.MOJANG_PROFILE_NOT_FOUND;
            }
        }

        return new DecisionResult(
                isPremium,
                decisionReason,
                isPremium ? AuthDebug.UuidSource.MOJANG : (isBedrock ? AuthDebug.UuidSource.FLOODGATE : AuthDebug.UuidSource.OFFLINE),
                resolvedMojangUuid
        );
    }

    @Test
    @DisplayName("Test 1: player_type=premium, password=anything, premium_uuid=valid -> PREMIUM")
    void test1_PremiumAccountWithValidUuid() throws Exception {
        UUID mojangUuid = UUID.fromString("7895b490-318f-43db-9f1c-5e7d9d786558");
        DecisionResult res = evaluatePreLogin("RoizPlayz", false, "premium", mojangUuid, "$argon2id$somehash", null, true);

        assertTrue(res.isPremium);
        assertEquals(AuthDebug.DecisionReason.KNOWN_PREMIUM_ACCOUNT, res.reason);
        assertEquals(AuthDebug.UuidSource.MOJANG, res.uuidSource);
        assertEquals(mojangUuid, res.resolvedUuid);
    }

    @Test
    @DisplayName("Test 2: player_type=cracked, password=<valid Argon2 hash>, premium_uuid=NULL -> CRACKED")
    void test2_CrackedAccountWithPasswordNoPremiumUuid() throws Exception {
        DecisionResult res = evaluatePreLogin("CrackedPlayer", false, "cracked", null, "$argon2id$v=19$m=65536,t=3,p=1$abc$xyz", null, true);

        assertFalse(res.isPremium);
        assertEquals(AuthDebug.DecisionReason.KNOWN_CRACKED_ACCOUNT, res.reason);
        assertEquals(AuthDebug.UuidSource.OFFLINE, res.uuidSource);
    }

    @Test
    @DisplayName("Test 3: player_type=cracked, password=<valid Argon2 hash>, premium_uuid=<real Mojang UUID> -> CRACKED (CRITICAL)")
    void test3_CrackedAccountWithPasswordAndPremiumUuidStaysCracked() throws Exception {
        UUID realMojangUuid = UUID.fromString("7895b490-318f-43db-9f1c-5e7d9d786558");
        // Even though premium_uuid is present (from skin/cosmetics or earlier Mojang login),
        // having a valid configured in-game password means the player explicitly uses cracked authentication.
        DecisionResult res = evaluatePreLogin("IntentionalCracked", false, "cracked", realMojangUuid, "$argon2id$v=19$m=65536,t=3,p=1$abc$xyz", realMojangUuid, true);

        assertFalse(res.isPremium, "Cracked account with valid in-game password must NEVER automatically become premium!");
        assertEquals(AuthDebug.DecisionReason.KNOWN_CRACKED_ACCOUNT, res.reason);
        assertEquals(AuthDebug.UuidSource.OFFLINE, res.uuidSource);
    }

    @Test
    @DisplayName("Test 4: player_type=cracked, password=NULL, premium_uuid=<real Mojang UUID>, Mojang=SUCCESS -> PREMIUM")
    void test4_CrackedAccountNullPasswordWithMojangUuidSuccess() throws Exception {
        UUID realMojangUuid = UUID.fromString("7895b490-318f-43db-9f1c-5e7d9d786558");
        DecisionResult res = evaluatePreLogin("RoizPlayz", false, "cracked", realMojangUuid, null, realMojangUuid, true);

        assertTrue(res.isPremium);
        assertEquals(AuthDebug.DecisionReason.MOJANG_AUTH_SUCCESS, res.reason);
        assertEquals(AuthDebug.UuidSource.MOJANG, res.uuidSource);
        assertEquals(realMojangUuid, res.resolvedUuid);
    }

    @Test
    @DisplayName("Test 5: player_type=cracked, password='', premium_uuid=<real Mojang UUID>, Mojang=SUCCESS -> PREMIUM (RoizPlayz bug)")
    void test5_CrackedAccountEmptyPasswordWithMojangUuidSuccess() throws Exception {
        UUID realMojangUuid = UUID.fromString("7895b490-318f-43db-9f1c-5e7d9d786558");
        // Empty password '' must be recognized as no configured password, allowing Mojang authentication
        DecisionResult res = evaluatePreLogin("RoizPlayz", false, "cracked", realMojangUuid, "", realMojangUuid, true);

        assertTrue(res.isPremium);
        assertEquals(AuthDebug.DecisionReason.MOJANG_AUTH_SUCCESS, res.reason);
        assertEquals(AuthDebug.UuidSource.MOJANG, res.uuidSource);
        assertEquals(realMojangUuid, res.resolvedUuid);
    }

    @Test
    @DisplayName("Test 6: player_type=cracked, password='   ', premium_uuid=<real Mojang UUID>, Mojang=SUCCESS -> PREMIUM")
    void test6_CrackedAccountWhitespacePasswordWithMojangUuidSuccess() throws Exception {
        UUID realMojangUuid = UUID.fromString("7895b490-318f-43db-9f1c-5e7d9d786558");
        DecisionResult res = evaluatePreLogin("RoizPlayz", false, "cracked", realMojangUuid, "   ", realMojangUuid, true);

        assertTrue(res.isPremium);
        assertEquals(AuthDebug.DecisionReason.MOJANG_AUTH_SUCCESS, res.reason);
        assertEquals(AuthDebug.UuidSource.MOJANG, res.uuidSource);
        assertEquals(realMojangUuid, res.resolvedUuid);
    }

    @Test
    @DisplayName("Test 7: player_type=cracked, password=NULL, premium_uuid=NULL, Mojang=SUCCESS -> PREMIUM")
    void test7_CrackedAccountNullPasswordNullUuidMojangSuccess() throws Exception {
        UUID realMojangUuid = UUID.randomUUID();
        DecisionResult res = evaluatePreLogin("PlayerWithNoUuid", false, "cracked", null, null, realMojangUuid, true);

        assertTrue(res.isPremium);
        assertEquals(AuthDebug.DecisionReason.MOJANG_AUTH_SUCCESS, res.reason);
        assertEquals(AuthDebug.UuidSource.MOJANG, res.uuidSource);
        assertEquals(realMojangUuid, res.resolvedUuid);
    }

    @Test
    @DisplayName("Test 8: player_type=cracked, password=NULL, Mojang=NOT_FOUND -> CRACKED")
    void test8_CrackedAccountNullPasswordMojangNotFound() throws Exception {
        DecisionResult res = evaluatePreLogin("RealCrackedPlayer", false, "cracked", null, null, null, true);

        assertFalse(res.isPremium);
        assertEquals(AuthDebug.DecisionReason.MOJANG_PROFILE_NOT_FOUND, res.reason);
        assertEquals(AuthDebug.UuidSource.OFFLINE, res.uuidSource);
    }

    @Test
    @DisplayName("Test 9: player_type=cracked, password=NULL, Mojang=TIMEOUT -> Fail-Closed Deny")
    void test9_CrackedAccountNullPasswordMojangTimeout() {
        assertThrows(Exception.class, () ->
                evaluatePreLogin("PlayerDuringOutage", false, "cracked", null, null, null, false)
        );
    }

    @Test
    @DisplayName("Test 10: Bedrock connection -> BEDROCK regardless of Java/Mojang information")
    void test10_BedrockConnectionAlwaysWins() throws Exception {
        UUID mojangUuid = UUID.randomUUID();
        // Even if DB says premium or has Mojang UUID, Bedrock connection always evaluates to BEDROCK
        DecisionResult res = evaluatePreLogin(".Steve", true, "premium", mojangUuid, "$argon2id$hash", mojangUuid, true);

        assertFalse(res.isPremium);
        assertEquals(AuthDebug.DecisionReason.FLOODGATE_DETECTED, res.reason);
        assertEquals(AuthDebug.UuidSource.FLOODGATE, res.uuidSource);
        assertNull(res.resolvedUuid);
    }

    @Test
    @DisplayName("State Invariant: Offline UUID calculation matches RoizPlayz production log")
    void testOfflineUuidCalculation() {
        String username = "RoizPlayz";
        UUID offlineUuid = UUID.nameUUIDFromBytes(("OfflinePlayer:" + username).getBytes(StandardCharsets.UTF_8));

        assertEquals("ba9b2bf8-893d-3961-9add-49f229be2ec0", offlineUuid.toString());
        assertEquals(3, offlineUuid.version(), "OfflinePlayer UUID must be Version 3 (MD5)");
    }
}
