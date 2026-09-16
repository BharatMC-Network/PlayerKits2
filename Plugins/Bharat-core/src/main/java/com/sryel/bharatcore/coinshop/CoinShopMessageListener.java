package com.sryel.bharatcore.coinshop;

import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteStreams;
import com.sryel.bharatcore.BharatCore;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.plugin.messaging.PluginMessageListener;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Listens on the "bharatmc:store" channel for TakeCoinsResult messages sent
 * back by BharatSync after processing a coin deduction request.
 *
 * Expected message format (BharatSync → BharatCore):
 *   subChannel = "TakeCoinsResult"
 *   playerUUID  : String
 *   success     : boolean
 *   message     : String  (error reason if !success, confirmation if success)
 */
public class CoinShopMessageListener implements PluginMessageListener {

    private final BharatCore plugin;

    /** Pending purchases waiting for BharatSync to confirm the coin deduction. */
    private final Map<UUID, PendingPurchase> pending = new ConcurrentHashMap<>();

    public CoinShopMessageListener(BharatCore plugin) {
        this.plugin = plugin;
    }

    // ── Pending purchase tracking ───────────────────────────────────────────

    /**
     * Registers a purchase that is waiting for BharatSync confirmation.
     *
     * @param uuid      buyer's UUID
     * @param commands  DeluxeMenus-style action list to execute on success
     * @param itemLabel human-readable item name (for feedback messages)
     * @param onSuccess callback run on main thread after all commands execute
     */
    public void registerPending(UUID transactionId, List<String> commands, String itemLabel, int price, org.bukkit.inventory.ItemStack itemStack, Runnable onSuccess) {
        pending.put(transactionId, new PendingPurchase(commands, itemLabel, price, onSuccess, itemStack));
    }

    // ── Plugin message handling ─────────────────────────────────────────────

    @Override
    public void onPluginMessageReceived(@NotNull String channel, @NotNull Player player,
                                         byte @NotNull [] message) {
        if (!channel.equals("bharatmc:store")) return;

        ByteArrayDataInput in = ByteStreams.newDataInput(message);
        String subChannel;
        try {
            subChannel = in.readUTF();
        } catch (Exception e) {
            return;
        }
        if (!subChannel.equals("TakeCoinsResult")) return;

        try {
            UUID transactionId = UUID.fromString(in.readUTF());
            UUID uuid       = UUID.fromString(in.readUTF());
            boolean success = in.readBoolean();
            String msg      = in.readUTF(); // error reason or confirmation text

            PendingPurchase pp = pending.remove(transactionId);
            String label = pp != null ? pp.itemLabel() : "unknown";
            int price = pp != null ? pp.price() : 0;

            com.sryel.bharatcore.utils.SchedulerUtil.runGlobalTask(() -> {
                Player target = Bukkit.getPlayer(uuid);
                String playerName = target != null ? target.getName() : "OfflinePlayer";

                // Log transaction status to console/file
                plugin.getCoinShopManager().logTransaction(uuid, playerName, label, price, success, msg);

                if (target == null) return; // player disconnected

                // Guard against simulated/glitched transactions
                if (pp == null) {
                    plugin.getLogger().warning("[CoinShop] Received TakeCoinsResult for player " + target.getName() + " but no pending purchase was registered!");
                    com.sryel.bharatcore.utils.CC.send(target, "<error>✘ <white>Transaction cancelled: <gray>No pending purchase found.");
                    target.playSound(target.getLocation(), Sound.ENTITY_VILLAGER_NO, 1f, 1f);
                    return;
                }

                if (!success) {
                    com.sryel.bharatcore.utils.CC.send(target,
                        "<error>✘ <white>Transaction failed: <gray>" + msg);
                    target.playSound(target.getLocation(), Sound.ENTITY_VILLAGER_NO, 1f, 1f);
                    return;
                }

                // Give the physical item if one is configured
                if (pp.itemStack() != null) {
                    java.util.HashMap<Integer, org.bukkit.inventory.ItemStack> leftovers = target.getInventory().addItem(pp.itemStack().clone());
                    for (org.bukkit.inventory.ItemStack leftover : leftovers.values()) {
                        target.getWorld().dropItem(target.getLocation(), leftover);
                    }
                }

                // Execute all purchase commands (givepermission, console, player, message…)
                if (!pp.commands().isEmpty()) {
                    plugin.getCoinShopManager().executeCommands(target, pp.commands());
                }

                // Success feedback
                com.sryel.bharatcore.utils.CC.send(target,
                    "<success>✔ <white>Unlocked <warning>" + label + "<white>!");
                target.playSound(target.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1f, 1.2f);

                // Re-open menu or any other caller hook
                if (pp.onSuccess() != null) {
                    pp.onSuccess().run();
                }
            });

        } catch (Exception e) {
            plugin.getLogger().warning("[CoinShop] Failed to parse TakeCoinsResult: " + e.getMessage());
        }
    }

    // ── Internal record ─────────────────────────────────────────────────────

    private record PendingPurchase(List<String> commands, String itemLabel, int price, Runnable onSuccess, org.bukkit.inventory.ItemStack itemStack) {}
}
