package com.sryel.bharatcore.bounty.contract;

import com.sryel.bharatcore.bounty.BmcBountyPlugin;
import com.sryel.bharatcore.bounty.model.Bounty;
import com.sryel.bharatcore.bounty.model.Contract;
import com.sryel.bharatcore.bounty.util.Scheduler;
import com.sryel.bharatcore.bounty.util.Text;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.sql.SQLException;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

public class ContractService {
    private final BmcBountyPlugin plugin;
    private final Random random = new Random();
    private Object taskObj = null;

    public ContractService(BmcBountyPlugin plugin) {
        this.plugin = plugin;
    }

    public void start() {
        stop();
        if (!plugin.getConfig().getBoolean("contracts.hitman-enabled", true)) {
            return;
        }
        taskObj = Scheduler.runTaskTimer(plugin, this::assignContracts, 20L * 60L, 20L * 60L * 5L);
    }

    public void stop() {
        if (taskObj != null) {
            Scheduler.cancelTask(taskObj);
            taskObj = null;
        }
    }

    public void assignContracts() {
        List<Player> online = List.copyOf(Bukkit.getOnlinePlayers());
        if (online.size() < 2) {
            return;
        }
        plugin.bountyService().topBounties(50).thenAccept(bounties -> Scheduler.runTask(plugin, () -> {
            if (bounties.isEmpty()) {
                return;
            }
            for (Player hunter : online) {
                // Ensure calculations for each player are safe
                List<Bounty> possible = bounties.stream()
                        .filter(bounty -> !bounty.getTargetId().equals(hunter.getUniqueId()))
                        .filter(bounty -> Bukkit.getPlayer(bounty.getTargetId()) != null)
                        .toList();
                if (possible.isEmpty() || random.nextDouble() > 0.35) {
                    continue;
                }
                Bounty bounty = possible.get(random.nextInt(possible.size()));
                double bonus = bounty.getAmount() * (plugin.getConfig().getDouble("contracts.bonus-percent", 15.0) / 100.0);
                long expiresAt = System.currentTimeMillis() + TimeUnit.MINUTES.toMillis(plugin.getConfig().getLong("contracts.duration-minutes", 20L));
                Contract contract = new Contract(0L, hunter.getUniqueId(), bounty.getTargetId(), bounty.getTargetName(), bonus, expiresAt, false);
                plugin.databaseExecutor().execute(() -> {
                    try {
                        plugin.database().saveContract(contract);
                        Scheduler.runTaskForEntity(plugin, hunter, () -> hunter.sendMessage(Text.color("&6&lBMC-Bounty &8» &5Secret contract: &7Kill &c" + bounty.getTargetName() + " &7in &e" + plugin.getConfig().getLong("contracts.duration-minutes", 20L) + "m &7for &6" + plugin.economy().format(bonus) + "&7 bonus.")));
                    } catch (SQLException exception) {
                        plugin.getLogger().log(Level.WARNING, "Could not create contract", exception);
                    }
                });
            }
        }));
    }
}
