package com.sryel.bharatcore.store;

import com.google.gson.JsonObject;
import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.store.wallet.BMCCoinApiClient;
import net.bharatmc.sync.api.BharatMCAPI;
import net.bharatmc.sync.api.TransactionResult;
import org.bukkit.entity.Player;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public class BharatMCAPIImpl implements BharatMCAPI {

    private final BharatCore plugin;
    private final BMCCoinApiClient apiClient;

    public BharatMCAPIImpl(BharatCore plugin) {
        this.plugin = plugin;
        this.apiClient = new BMCCoinApiClient(plugin, plugin.getHttpClient());
    }

    @Override
    public CompletableFuture<Double> getBalance(Player player) {
        return getBalance(player.getName());
    }

    @Override
    public CompletableFuture<Double> getBalance(UUID playerUuid) {
        Player player = plugin.getServer().getPlayer(playerUuid);
        if (player != null) {
            return getBalance(player.getName());
        }
        return CompletableFuture.completedFuture(0.0);
    }

    @Override
    public CompletableFuture<Double> getBalance(String username) {
        return apiClient.getPlayerBalance(username).thenApply(json -> {
            if (json != null) {
                if (json.has("coins")) {
                    return json.get("coins").getAsDouble();
                } else if (json.has("balance")) {
                    return json.get("balance").getAsDouble();
                } else if (json.has("data") && json.get("data").isJsonObject()) {
                    com.google.gson.JsonObject data = json.getAsJsonObject("data");
                    if (data.has("balance")) {
                        return data.get("balance").getAsDouble();
                    } else if (data.has("coins")) {
                        return data.get("coins").getAsDouble();
                    }
                }
            }
            return 0.0;
        });
    }

    @Override
    public CompletableFuture<TransactionResult> giveCoins(Player player, double amount, String description) {
        return giveCoins(player.getName(), amount, description);
    }

    @Override
    public CompletableFuture<TransactionResult> giveCoins(String username, double amount, String description) {
        return apiClient.modifyCoins("give", username, amount, description).thenApply(res -> {
            if (res != null && res.has("success") && res.get("success").getAsBoolean()) {
                double newBal = 0.0;
                if (res.has("newBalance")) {
                    newBal = res.get("newBalance").getAsDouble();
                } else if (res.has("balance")) {
                    newBal = res.get("balance").getAsDouble();
                } else if (res.has("data") && res.get("data").isJsonObject() && res.getAsJsonObject("data").has("balanceAfter")) {
                    newBal = res.getAsJsonObject("data").get("balanceAfter").getAsDouble();
                }
                return new TransactionResult(true, "Success", newBal, amount, UUID.randomUUID().toString());
            }
            return new TransactionResult(false, res != null && res.has("message") ? res.get("message").getAsString() : "Failed", 0.0, amount, null);
        });
    }

    @Override
    public CompletableFuture<TransactionResult> takeCoins(Player player, double amount, String description) {
        return takeCoins(player.getName(), amount, description);
    }

    @Override
    public CompletableFuture<TransactionResult> takeCoins(String username, double amount, String description) {
        return apiClient.modifyCoins("take", username, amount, description).thenApply(res -> {
            if (res != null && res.has("success") && res.get("success").getAsBoolean()) {
                double newBal = 0.0;
                if (res.has("newBalance")) {
                    newBal = res.get("newBalance").getAsDouble();
                } else if (res.has("balance")) {
                    newBal = res.get("balance").getAsDouble();
                } else if (res.has("data") && res.get("data").isJsonObject() && res.getAsJsonObject("data").has("balanceAfter")) {
                    newBal = res.getAsJsonObject("data").get("balanceAfter").getAsDouble();
                }
                return new TransactionResult(true, "Success", newBal, amount, UUID.randomUUID().toString());
            }
            return new TransactionResult(false, res != null && res.has("message") ? res.get("message").getAsString() : "Failed", 0.0, amount, null);
        });
    }
}
