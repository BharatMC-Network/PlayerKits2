package net.bharatmc.sync.api;

import org.bukkit.entity.Player;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * BharatMC Store Plugin API
 * Allows other plugins to interact with the BMC economy (coins, transactions)
 */
public interface BharatMCAPI {

    /**
     * Get coin balance for a player
     * 
     * @param player The online player
     * @return Future completing with the balance amount
     */
    CompletableFuture<Double> getBalance(Player player);

    /**
     * Get coin balance for a player by UUID
     * 
     * @param playerUuid The player's UUID
     * @return Future completing with the balance amount
     */
    CompletableFuture<Double> getBalance(UUID playerUuid);

    /**
     * Get coin balance for a player by username
     * 
     * @param username The player's username
     * @return Future completing with the balance amount
     */
    CompletableFuture<Double> getBalance(String username);

    /**
     * Give coins to a player
     * 
     * @param player      The target player
     * @param amount      Amount to give (must be positive)
     * @param description Transaction description
     * @return Future completing with the transaction result
     */
    CompletableFuture<TransactionResult> giveCoins(Player player, double amount, String description);

    /**
     * Give coins to a player by username
     * 
     * @param username    The target username
     * @param amount      Amount to give (must be positive)
     * @param description Transaction description
     * @return Future completing with the transaction result
     */
    CompletableFuture<TransactionResult> giveCoins(String username, double amount, String description);

    /**
     * Take coins from a player
     * 
     * @param player      The target player
     * @param amount      Amount to take (must be positive)
     * @param description Transaction description
     * @return Future completing with the transaction result
     */
    CompletableFuture<TransactionResult> takeCoins(Player player, double amount, String description);

    /**
     * Take coins from a player by username
     * 
     * @param username    The target username
     * @param amount      Amount to take (must be positive)
     * @param description Transaction description
     * @return Future completing with the transaction result
     */
    CompletableFuture<TransactionResult> takeCoins(String username, double amount, String description);
}
