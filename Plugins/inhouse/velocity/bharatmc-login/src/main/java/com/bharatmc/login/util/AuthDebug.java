package com.bharatmc.login.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.UUID;

public final class AuthDebug {

    private static final Logger log = LoggerFactory.getLogger("AuthDebug");
    private static volatile boolean debugEnabled = false;

    // ANSI escape codes for debug coloration
    private static final String PURPLE = "\u001b[35m";
    private static final String RESET = "\u001b[0m";

    private AuthDebug() {}

    public static void setDebugEnabled(boolean enabled) {
        debugEnabled = enabled;
    }

    public static boolean isDebugEnabled() {
        return debugEnabled;
    }

    public enum DecisionReason {
        FLOODGATE_DETECTED,
        BEDROCK_USERNAME_PREFIX,
        KNOWN_PREMIUM_ACCOUNT,
        KNOWN_CRACKED_ACCOUNT,
        CRACKED_ACCOUNT_WITHOUT_CONFIGURED_PASSWORD,
        MOJANG_AUTH_SUCCESS,
        CRACKED_UNREGISTERED_UPGRADABLE,
        CRACKED_WITH_MOJANG_IDENTITY,
        MOJANG_PROFILE_MATCH,
        MOJANG_PROFILE_NOT_FOUND,
        MOJANG_UNAVAILABLE_FAIL_CLOSED,
        MOJANG_UNAVAILABLE_DB_PREMIUM_FALLBACK,
        HIJACK_PROTECTION_DISABLED
    }

    public enum UuidSource {
        MOJANG,
        FLOODGATE,
        OFFLINE,
        FORWARDED,
        DATABASE,
        UNKNOWN
    }

    /**
     * Emits structured [AuthDebug] log in PURPLE when debug mode is enabled.
     */
    public static void log(String stage, Map<String, Object> fields) {
        if (!debugEnabled) return;
        StringBuilder sb = new StringBuilder(PURPLE).append("[AuthDebug] stage=").append(stage);
        if (fields != null) {
            for (Map.Entry<String, Object> entry : fields.entrySet()) {
                if (entry.getValue() != null) {
                    sb.append(" ").append(entry.getKey()).append("=").append(entry.getValue());
                }
            }
        }
        sb.append(RESET);
        log.info(sb.toString());
    }

    /**
     * Emits structured [BedrockDebug] log in PURPLE when debug mode is enabled.
     */
    public static void logBedrockDebug(Map<String, Object> fields) {
        if (!debugEnabled) return;
        StringBuilder sb = new StringBuilder(PURPLE).append("[BedrockDebug]");
        if (fields != null) {
            for (Map.Entry<String, Object> entry : fields.entrySet()) {
                if (entry.getValue() != null) {
                    sb.append(" ").append(entry.getKey()).append("=").append(entry.getValue());
                }
            }
        }
        sb.append(RESET);
        log.info(sb.toString());
    }

    /**
     * Emits structured [AuthInvariantViolation] log.
     * Always emitted regardless of debug mode (critical safety event).
     */
    public static void invariantViolation(String stage, String connId, Long generation, String username,
                                           String oldState, String newState,
                                           Object oldUuid, Object newUuid,
                                           String oldPlayerType, String newPlayerType,
                                           String reason) {
        StringBuilder sb = new StringBuilder("[AuthInvariantViolation]");
        if (stage != null) sb.append(" stage=").append(stage);
        if (connId != null) sb.append(" connId=").append(connId);
        if (generation != null) sb.append(" generation=").append(generation);
        if (username != null) sb.append(" username=").append(username);
        if (oldState != null) sb.append(" oldState=").append(oldState);
        if (newState != null) sb.append(" newState=").append(newState);
        if (oldUuid != null) sb.append(" oldUuid=").append(oldUuid);
        if (newUuid != null) sb.append(" newUuid=").append(newUuid);
        if (oldPlayerType != null) sb.append(" oldPlayerType=").append(oldPlayerType);
        if (newPlayerType != null) sb.append(" newPlayerType=").append(newPlayerType);
        if (reason != null) sb.append(" reason=").append(reason);

        log.error(sb.toString());
    }
}
