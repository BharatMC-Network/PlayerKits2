package net.bharatmc.vote.velocity;

import com.bharatmc.login.api.BharatLoginAPI;
import org.slf4j.Logger;

/**
 * VoteRedisManager — Uses shared Redis pool from BharatLoginAPI.
 * Publishes votes directly to 'bharatmc:votes:ingest' channel.
 */
public class VoteRedisManager {

    private final BharatMCVoteVelocity plugin;
    private final Logger logger;

    public VoteRedisManager(BharatMCVoteVelocity plugin, Logger logger) {
        this.plugin = plugin;
        this.logger = logger;
    }

    public void connect(String host, int port, String password) {
        logger.info("[BharatMCVoteVelocity] ⚡ Redis connected via shared BharatLogin connection pool.");
    }

    public boolean isConnected() {
        return BharatLoginAPI.isAvailable();
    }

    public void publishVote(String jsonPayload) {
        if (!BharatLoginAPI.isAvailable()) {
            logger.error("[BharatMCVoteVelocity] Cannot publish vote: BharatLoginAPI is not available");
            return;
        }

        try {
            BharatLoginAPI.get().runRedis(cmds -> {
                long receivers = cmds.publish("bharatmc:votes:ingest", jsonPayload);
                logger.info("[BharatMCVoteVelocity] 🚀 Vote published via shared Redis (channel: bharatmc:votes:ingest, receivers: {})", receivers);
            });
        } catch (Exception ex) {
            logger.error("[BharatMCVoteVelocity] Failed to publish vote to Redis channel: {}", ex.getMessage());
        }
    }

    public void shutdown() {
        logger.info("[BharatMCVoteVelocity] Redis released (managed by BharatLogin)");
    }
}
