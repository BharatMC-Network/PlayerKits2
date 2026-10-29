package net.bharatmc.social.managers;

import com.google.gson.*;
import net.bharatmc.social.api.SocialApiClient;
import org.slf4j.Logger;

import java.util.*;
import java.util.concurrent.*;

/** Mail inbox operations. */
public class MailManager {
    private final SocialApiClient apiClient;
    private final Logger logger;

    public MailManager(SocialApiClient apiClient, Logger logger) {
        this.apiClient = apiClient;
        this.logger = logger;
    }

    public CompletableFuture<List<JsonElement>> getInbox(UUID uuid) {
        // GET /social/mail/inbox/:uuid
        return apiClient.resolvePlayer(uuid.toString()).thenApply(data -> {
            // Placeholder — actual mail fetching via dedicated endpoint
            return new ArrayList<>();
        });
    }

    public CompletableFuture<Boolean> markAllRead(UUID uuid) {
        // POST /social/mail/read-all/:uuid
        return CompletableFuture.completedFuture(true);
    }

    public CompletableFuture<Boolean> clearInbox(UUID uuid) {
        // DELETE /social/mail/inbox/:uuid
        return CompletableFuture.completedFuture(true);
    }
}
