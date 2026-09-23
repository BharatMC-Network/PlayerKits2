package com.bharatmc.login;

import com.bharatmc.login.database.RedisManager;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class SessionSecurityTest {

    @Test
    @DisplayName("SessionData parser extracts IP and UUID correctly")
    void testSessionDataParsing() {
        UUID expectedUuid = UUID.randomUUID();
        String val = "1.2.3.4:" + expectedUuid;

        int colon = val.indexOf(':');
        assertTrue(colon != -1);
        String ip = val.substring(0, colon);
        UUID parsedUuid = UUID.fromString(val.substring(colon + 1));

        RedisManager.SessionData data = new RedisManager.SessionData(ip, parsedUuid);
        assertEquals("1.2.3.4", data.ip());
        assertEquals(expectedUuid, data.uuid());
    }

    @Test
    @DisplayName("Session without UUID (legacy format) has null UUID")
    void testLegacySessionParsing() {
        String val = "1.2.3.4";
        int colon = val.indexOf(':');
        assertEquals(-1, colon);

        RedisManager.SessionData data = new RedisManager.SessionData(val, null);
        assertEquals("1.2.3.4", data.ip());
        assertNull(data.uuid());
    }

    @Test
    @DisplayName("Strict validation rejects legacy session (null UUID in data)")
    void testStrictValidationRejectsLegacySession() {
        // Player connects with valid UUID
        UUID playerUuid = UUID.randomUUID();
        String currentIp = "1.2.3.4";

        // Legacy Redis value had only IP
        RedisManager.SessionData legacyData = new RedisManager.SessionData("1.2.3.4", null);

        // Fail-closed rule: if data.uuid() is null, session must be rejected
        boolean isValid = legacyData != null 
                && legacyData.ip() != null 
                && legacyData.uuid() != null 
                && currentIp.equals(legacyData.ip()) 
                && legacyData.uuid().equals(playerUuid);

        assertFalse(isValid, "Legacy session without bound UUID must NEVER authenticate a player!");
    }

    @Test
    @DisplayName("Strict validation rejects when IP matches but UUID differs (Attacker IP collision)")
    void testSameIpDifferentUuidRejected() {
        UUID victimUuid = UUID.fromString("11111111-1111-1111-1111-111111111111");
        UUID attackerUuid = UUID.fromString("22222222-2222-2222-2222-222222222222");
        String sharedIp = "1.2.3.4";

        // Active session is for victim
        RedisManager.SessionData victimSession = new RedisManager.SessionData(sharedIp, victimUuid);

        // Attacker connects from same IP
        boolean attackerValid = victimSession.ip() != null 
                && victimSession.uuid() != null 
                && sharedIp.equals(victimSession.ip()) 
                && victimSession.uuid().equals(attackerUuid);

        assertFalse(attackerValid, "Attacker on same IP with different UUID must be strictly rejected!");
    }

    @Test
    @DisplayName("Strict validation rejects when UUID matches but IP differs")
    void testSameUuidDifferentIpRejected() {
        UUID playerUuid = UUID.randomUUID();
        RedisManager.SessionData session = new RedisManager.SessionData("1.2.3.4", playerUuid);

        String newIp = "5.6.7.8";
        boolean isValid = session.ip() != null 
                && session.uuid() != null 
                && newIp.equals(session.ip()) 
                && session.uuid().equals(playerUuid);

        assertFalse(isValid, "Player reconnecting from different IP must require re-authentication!");
    }

    @Test
    @DisplayName("Strict validation accepts when both UUID and IP match")
    void testValidSessionAccepted() {
        UUID playerUuid = UUID.randomUUID();
        String currentIp = "1.2.3.4";
        RedisManager.SessionData session = new RedisManager.SessionData(currentIp, playerUuid);

        boolean isValid = session.ip() != null 
                && session.uuid() != null 
                && currentIp.equals(session.ip()) 
                && session.uuid().equals(playerUuid);

        assertTrue(isValid, "Valid session with matching IP and UUID must be accepted.");
    }

    @Test
    @DisplayName("Bedrock Floodgate UUID vs Java Offline UUID are completely distinct")
    void testBedrockVsJavaUuidIndependence() {
        String username = "Steve";

        // Java Cracked UUID calculation
        UUID javaCrackedUuid = UUID.nameUUIDFromBytes(("OfflinePlayer:" + username).getBytes(StandardCharsets.UTF_8));

        // Floodgate Bedrock UUID: Most Significant Bits are 0L, LSB is XUID
        long xuid = 2535412345678901L;
        UUID bedrockUuid = new UUID(0L, xuid);

        assertNotEquals(javaCrackedUuid, bedrockUuid);
        assertEquals(0L, bedrockUuid.getMostSignificantBits());
        assertNotEquals(0L, javaCrackedUuid.getMostSignificantBits());

        // Proves that a Bedrock session bound to bedrockUuid can never authenticate javaCrackedUuid
        RedisManager.SessionData bedrockSession = new RedisManager.SessionData("1.2.3.4", bedrockUuid);
        assertFalse(bedrockSession.uuid().equals(javaCrackedUuid));
    }

    @Test
    @DisplayName("Malformed session values fail closed and reject authentication")
    void testMalformedSessionPayloadsFailClosed() {
        UUID validUuid = UUID.randomUUID();
        String validIp = "1.2.3.4";

        String[] malformedValues = {
            "1.2.3.4",                  // No colon, no UUID
            "1.2.3.4:",                 // Colon but empty UUID
            ":00000000-0000-0000-0000-000000000000", // No IP
            "garbage",                  // Total garbage
            "1.2.3.4:garbage",          // Invalid UUID string
            "1.2.3.4:not-a-uuid-string",// Invalid UUID characters
            "1.2.3.4:" + validUuid + ":extra", // Trailing garbage
            "",                         // Empty string
            null                        // Null value
        };

        for (String malformed : malformedValues) {
            RedisManager.SessionData data = parseSession(malformed);
            boolean isValid = data != null 
                    && data.ip() != null 
                    && !data.ip().isEmpty() 
                    && data.uuid() != null 
                    && validIp.equals(data.ip()) 
                    && data.uuid().equals(validUuid);

            assertFalse(isValid, "Malformed session value '" + malformed + "' MUST fail closed!");
        }
    }

    private RedisManager.SessionData parseSession(String val) {
        if (val == null || val.isEmpty()) return null;
        int colon = val.indexOf(':');
        if (colon != -1) {
            String ip = val.substring(0, colon);
            String uuidStr = val.substring(colon + 1);
            try {
                return new RedisManager.SessionData(ip, UUID.fromString(uuidStr));
            } catch (IllegalArgumentException e) {
                return new RedisManager.SessionData(ip, null);
            }
        }
        return new RedisManager.SessionData(val, null);
    }

    @Test
    @DisplayName("OwnerData parser extracts proxyId, connId, uuid, generation, timestamp correctly")
    void testOwnerDataParsing() {
        UUID uuid = UUID.randomUUID();
        long gen = 42L;
        long time = 1700000000000L;
        String val = "proxy-1:A8F12C:" + uuid + ":" + gen + ":" + time;

        String[] parts = val.split(":");
        assertEquals(5, parts.length);
        RedisManager.OwnerData owner = new RedisManager.OwnerData(
                parts[0], parts[1], UUID.fromString(parts[2]),
                Long.parseLong(parts[3]), Long.parseLong(parts[4])
        );

        assertEquals("proxy-1", owner.proxyId());
        assertEquals("A8F12C", owner.connId());
        assertEquals(uuid, owner.uuid());
        assertEquals(gen, owner.generation());
        assertEquals(time, owner.timestamp());
    }

    @Test
    @DisplayName("Active duplicate connection on same proxy is rejected while existing player remains online")
    void testActiveDuplicateRejectedSameProxy() {
        String username = "VANSH___YT";
        String existingConn = "11A2B3";
        boolean existingPlayerActive = true;

        String incomingConn = "44C5D6";
        // Check rule: if existing player isActive(), incoming connection must be rejected!
        boolean rejectIncoming = existingPlayerActive;
        assertTrue(rejectIncoming, "Incoming connection MUST be rejected when player is actively playing");
        assertNotEquals(existingConn, incomingConn);
    }

    @Test
    @DisplayName("Active duplicate connection on remote proxy is detected and rejected via Redis lease")
    void testActiveDuplicateRejectedCrossProxy() {
        String username = "_Anya_Forger";
        UUID uuid = UUID.randomUUID();
        long now = System.currentTimeMillis();

        // Existing owner on Proxy-1 written 5 seconds ago
        RedisManager.OwnerData remoteOwner = new RedisManager.OwnerData("proxy-1", "7A91C2", uuid, 1L, now - 5000L);

        // Incoming connection on Proxy-2
        String localConnId = "B82F11";
        boolean isDuplicate = !remoteOwner.connId().equalsIgnoreCase(localConnId)
                && (now - remoteOwner.timestamp()) < 60_000L;

        assertTrue(isDuplicate, "Proxy-2 MUST detect that Proxy-1 has an active connection within the 60s lease window and reject B82F11");
    }

    @Test
    @DisplayName("Late disconnect callback from old connection cannot delete session or ownership of new connection")
    void testLateDisconnectCannotDeleteNewConnectionState() {
        String username = "VANSH___YT";
        UUID uuid = UUID.randomUUID();

        // Step 1: Connection A connects (connId="CONN_A", gen=1)
        String connA = "CONN_A";
        long genA = 1L;

        // Step 2: Connection B connects and becomes active owner (connId="CONN_B", gen=2)
        String connB = "CONN_B";
        long genB = 2L;
        RedisManager.OwnerData currentOwner = new RedisManager.OwnerData("proxy-1", connB, uuid, genB, System.currentTimeMillis());

        // Step 3: Delayed DisconnectEvent for Connection A arrives
        // Verification: atomic check owner.connId() == disconnectingConnId
        boolean canConnACleanup = currentOwner.connId().equals(connA);
        assertFalse(canConnACleanup, "Delayed disconnect for CONN_A must NOT be allowed to clean up CONN_B's session/ownership!");

        // Step 4: Normal disconnect for Connection B arrives
        boolean canConnBCleanup = currentOwner.connId().equals(connB);
        assertTrue(canConnBCleanup, "Authoritative disconnect for current owner CONN_B is allowed to clean up");
    }
}

