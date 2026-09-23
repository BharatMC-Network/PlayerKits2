package net.bharatmc.sync.api;

import org.bukkit.entity.Player;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * BharatMC Store Plugin API
 * Allows other plugins (AxVaults, BharatMCVoteVelocity) to interact with BMC economy seamlessly.
 */
public interface BharatMCAPI {

    CompletableFuture<Double> getBalance(Player player);

    CompletableFuture<Double> getBalance(UUID playerUuid);

    CompletableFuture<Double> getBalance(String username);

    CompletableFuture<TransactionResult> giveCoins(Player player, double amount, String description);

    CompletableFuture<TransactionResult> giveCoins(String username, double amount, String description);

    CompletableFuture<TransactionResult> takeCoins(Player player, double amount, String description);

    CompletableFuture<TransactionResult> takeCoins(String username, double amount, String description);
}
