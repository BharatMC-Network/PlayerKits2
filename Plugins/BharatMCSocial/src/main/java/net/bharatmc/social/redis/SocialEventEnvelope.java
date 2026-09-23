package net.bharatmc.social.redis;

import java.util.Map;

/**
 * Phase 2A — Lightweight event envelope parsed from bmc:social:events Redis Stream entries.
 *
 * Fields match exactly what SocialOutboxWorker publishes.
 * All optional fields may be null — consumers MUST null-check before use.
 *
 * NO ciphertext, NO encrypted payloads, NO full message bodies are placed in Redis.
 * PostgreSQL is the authoritative store; Redis is the notification/routing layer only.
 */
public class SocialEventEnvelope {

    /** Unique event identifier (UUID string). Always present. */
    public final String eventId;

    /** Event type, e.g. DM_SENT, FRIEND_REQUEST, FRIEND_ACCEPT, MAIL_SENT. Always present. */
    public final String eventType;

    /** Schema version string (default "1.0"). Always present. */
    public final String eventVersion;

    /** UUID of the player who caused the event. Always present. */
    public final String sourceUuid;

    /** UUID of the intended recipient player. Optional. */
    public final String targetUuid;

    /**
     * The Velocity proxy instance ID that should process this event (e.g. "velocity-1").
     * Optional — absent for broadcast events.
     *
     * Phase 2A: parsed and logged, but cross-proxy routing is NOT implemented yet.
     * Phase 2C will use this field for full cross-proxy DM delivery.
     */
    public final String targetProxy;

    /** Conversation ID ("uuid_a:uuid_b" sorted). Optional. */
    public final String conversationId;

    /**
     * ID of the social_messages row (BIGINT). Optional.
     * Consumers can use this to fetch message content from PostgreSQL if needed.
     * -1 indicates not set.
     */
    public final long messageId;

    /** Unix epoch milliseconds when the event was created in the outbox. Always present. */
    public final long createdAt;

    /** Redis Stream entry ID (e.g. "1716500000000-0"). Set after parsing. */
    public final String streamEntryId;

    private SocialEventEnvelope(String eventId, String eventType, String eventVersion,
                                 String sourceUuid, String targetUuid, String targetProxy,
                                 String conversationId, long messageId, long createdAt,
                                 String streamEntryId) {
        this.eventId        = eventId;
        this.eventType      = eventType;
        this.eventVersion   = eventVersion;
        this.sourceUuid     = sourceUuid;
        this.targetUuid     = targetUuid;
        this.targetProxy    = targetProxy;
        this.conversationId = conversationId;
        this.messageId      = messageId;
        this.createdAt      = createdAt;
        this.streamEntryId  = streamEntryId;
    }

    /**
     * Parse an envelope from a Redis Stream entry's field map.
     *
     * @param entryId the Redis entry ID (e.g. "1716500000000-0")
     * @param fields  the flat String->String map from Lettuce XREADGROUP
     * @return parsed envelope, or null if required fields are missing/invalid
     */
    public static SocialEventEnvelope parse(String entryId, Map<String, String> fields) {
        String eventId   = fields.get("event_id");
        String eventType = fields.get("event_type");
        String sourceUuid = fields.get("source_uuid");

        // Required fields — reject envelope if missing
        if (eventId == null || eventId.isBlank()
                || eventType == null || eventType.isBlank()
                || sourceUuid == null || sourceUuid.isBlank()) {
            return null;
        }

        String eventVersion   = fields.getOrDefault("event_version", "1.0");
        String targetUuid     = fields.get("target_uuid");
        String targetProxy    = fields.get("target_proxy");
        String conversationId = fields.get("conversation_id");

        long messageId = -1L;
        String msgIdRaw = fields.get("message_id");
        if (msgIdRaw != null && !msgIdRaw.isBlank()) {
            try { messageId = Long.parseLong(msgIdRaw); } catch (NumberFormatException ignored) {}
        }

        long createdAt = 0L;
        String tsRaw = fields.get("created_at");
        if (tsRaw != null && !tsRaw.isBlank()) {
            try { createdAt = Long.parseLong(tsRaw); } catch (NumberFormatException ignored) {}
        }

        // Normalize empty strings to null for optional fields
        if (targetUuid     != null && targetUuid.isBlank())     targetUuid     = null;
        if (targetProxy    != null && targetProxy.isBlank())    targetProxy    = null;
        if (conversationId != null && conversationId.isBlank()) conversationId = null;

        return new SocialEventEnvelope(
                eventId, eventType, eventVersion,
                sourceUuid, targetUuid, targetProxy,
                conversationId, messageId, createdAt,
                entryId
        );
    }

    public boolean isTargetedToProxy(String myProxyId) {
        return targetProxy == null || targetProxy.isBlank() || targetProxy.equals(myProxyId);
    }

    @Override
    public String toString() {
        return "SocialEventEnvelope{"
                + "eventId='" + eventId + '\''
                + ", eventType='" + eventType + '\''
                + ", version='" + eventVersion + '\''
                + ", src='" + sourceUuid + '\''
                + (targetUuid  != null ? ", tgt='" + targetUuid + '\'' : "")
                + (targetProxy != null ? ", proxy='" + targetProxy + '\'' : "")
                + (conversationId != null ? ", conv='" + conversationId + '\'' : "")
                + (messageId >= 0 ? ", msgId=" + messageId : "")
                + ", streamEntry='" + streamEntryId + '\''
                + '}';
    }
}
