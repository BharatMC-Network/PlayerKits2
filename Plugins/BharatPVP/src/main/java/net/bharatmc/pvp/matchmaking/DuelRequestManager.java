package net.bharatmc.pvp.matchmaking;

import net.bharatmc.pvp.BharatPVP;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

public class DuelRequestManager {

    private final BharatPVP plugin;
    private final Map<UUID, Map<UUID, DuelRequest>> pendingRequests = new HashMap<>();

    public DuelRequestManager(BharatPVP plugin) {
        this.plugin = plugin;
    }

    public static class DuelRequest {
        public final UUID sender;
        public final String senderName;
        public final UUID target;
        public final String mode;
        public final boolean ranked;
        public final int rounds;
        public final long timestamp;

        public DuelRequest(UUID sender, String senderName, UUID target, String mode, boolean ranked, int rounds) {
            this.sender = sender;
            this.senderName = senderName;
            this.target = target;
            this.mode = mode;
            this.ranked = ranked;
            this.rounds = rounds;
            this.timestamp = System.currentTimeMillis();
        }
    }


    public void sendRequest(Player sender, Player target, String mode, boolean ranked, int rounds) {
        if (target != null) {
            // Local Request
            sendLocalRequest(sender, target.getUniqueId(), target.getName(), mode, ranked, rounds);
        }
    }

    public void sendRemoteRequest(Player sender, UUID targetUuid, String targetName, String mode, boolean ranked, int rounds) {
        com.google.gson.JsonObject json = new com.google.gson.JsonObject();
        json.addProperty("senderUuid", sender.getUniqueId().toString());
        json.addProperty("senderName", sender.getName());
        json.addProperty("targetUuid", targetUuid.toString());
        json.addProperty("targetName", targetName);
        json.addProperty("mode", mode);
        json.addProperty("ranked", ranked);
        json.addProperty("rounds", rounds);

        plugin.getRedisManager().publish(net.bharatmc.pvp.redis.RedisManager.CH_DUEL_REQUEST, json);
        
        sender.sendMessage(Component.text("Duel request sent to ", NamedTextColor.YELLOW)
                .append(Component.text(targetName, NamedTextColor.AQUA))
                .append(Component.text(" (Cross-server)", NamedTextColor.GRAY))
                .append(Component.text(" for mode ", NamedTextColor.YELLOW))
                .append(Component.text(mode, NamedTextColor.LIGHT_PURPLE)));
    }

    private void sendLocalRequest(Player sender, UUID targetUuid, String targetName, String mode, boolean ranked, int rounds) {
        Player target = org.bukkit.Bukkit.getPlayer(targetUuid);
        if (target == null) return;

        DuelRequest request = new DuelRequest(sender.getUniqueId(), sender.getName(), targetUuid, mode, ranked, rounds);
        pendingRequests.computeIfAbsent(targetUuid, k -> new HashMap<>()).put(sender.getUniqueId(), request);


        sender.sendMessage(Component.text("Duel request sent to ", NamedTextColor.YELLOW)
                .append(Component.text(targetName, NamedTextColor.AQUA))
                .append(Component.text(" for mode ", NamedTextColor.YELLOW))
                .append(Component.text(mode, NamedTextColor.LIGHT_PURPLE)));

        Component msg = Component.text("\n")
                .append(Component.text(sender.getName(), NamedTextColor.AQUA, TextDecoration.BOLD))
                .append(Component.text(" has challenged you to a ", NamedTextColor.YELLOW))
                .append(Component.text(mode, NamedTextColor.LIGHT_PURPLE, TextDecoration.BOLD))
                .append(Component.text(" duel (Best of ", NamedTextColor.YELLOW))
                .append(Component.text(rounds, NamedTextColor.LIGHT_PURPLE))
                .append(Component.text(")!", NamedTextColor.YELLOW))
                .append(Component.text("\n\n"));

        Component accept = Component.text("[ACCEPT]", NamedTextColor.GREEN, TextDecoration.BOLD)
                .hoverEvent(HoverEvent.showText(Component.text("Click to accept the duel")))
                .clickEvent(ClickEvent.runCommand("/duel accept " + sender.getName()));

        Component reject = Component.text(" [REJECT]", NamedTextColor.RED, TextDecoration.BOLD)
                .hoverEvent(HoverEvent.showText(Component.text("Click to reject the duel")))
                .clickEvent(ClickEvent.runCommand("/duel reject " + sender.getName()));

        target.sendMessage(msg.append(accept).append(reject).append(Component.text("\n")));
        target.playSound(target.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f);

        // Expire after 60 seconds
        plugin.getServer().getAsyncScheduler().runDelayed(plugin, task -> {
            Map<UUID, DuelRequest> targetRequests = pendingRequests.get(targetUuid);
            if (targetRequests != null) {
                DuelRequest expired = targetRequests.remove(sender.getUniqueId());
                if (expired != null && sender.isOnline()) {
                    sender.sendMessage(Component.text("Duel request to " + targetName + " has expired.", NamedTextColor.RED));
                }
            }
        }, 60, TimeUnit.SECONDS);
    }

    public void receiveRemoteRequest(com.google.gson.JsonObject json) {
        UUID senderUuid = UUID.fromString(json.get("senderUuid").getAsString());
        String senderName = json.get("senderName").getAsString();
        UUID targetUuid = UUID.fromString(json.get("targetUuid").getAsString());
        String mode = json.get("mode").getAsString();
        boolean ranked = json.get("ranked").getAsBoolean();
        int rounds = json.get("rounds").getAsInt();

        Player target = org.bukkit.Bukkit.getPlayer(targetUuid);
        if (target == null) return;

        DuelRequest request = new DuelRequest(senderUuid, senderName, targetUuid, mode, ranked, rounds);
        pendingRequests.computeIfAbsent(targetUuid, k -> new HashMap<>()).put(senderUuid, request);


        Component msg = Component.text("\n")
                .append(Component.text(senderName, NamedTextColor.AQUA, TextDecoration.BOLD))
                .append(Component.text(" has challenged you to a ", NamedTextColor.YELLOW))
                .append(Component.text(mode, NamedTextColor.LIGHT_PURPLE, TextDecoration.BOLD))
                .append(Component.text(" duel (Best of ", NamedTextColor.YELLOW))
                .append(Component.text(rounds, NamedTextColor.LIGHT_PURPLE))
                .append(Component.text(")!", NamedTextColor.YELLOW))
                .append(Component.text("\n\n"));

        Component accept = Component.text("[ACCEPT]", NamedTextColor.GREEN, TextDecoration.BOLD)
                .hoverEvent(HoverEvent.showText(Component.text("Click to accept the duel")))
                .clickEvent(ClickEvent.runCommand("/duel accept " + senderName));

        Component reject = Component.text(" [REJECT]", NamedTextColor.RED, TextDecoration.BOLD)
                .hoverEvent(HoverEvent.showText(Component.text("Click to reject the duel")))
                .clickEvent(ClickEvent.runCommand("/duel reject " + senderName));

        target.sendMessage(msg.append(accept).append(reject).append(Component.text("\n")));
        target.playSound(target.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f);
    }


    public void acceptRequest(Player target, String senderName) {
        Map<UUID, DuelRequest> targetRequests = pendingRequests.get(target.getUniqueId());
        if (targetRequests == null) {
            target.sendMessage(Component.text("You have no pending duel requests.", NamedTextColor.RED));
            return;
        }

        DuelRequest request = null;
        for (DuelRequest req : targetRequests.values()) {
            if (req.senderName.equalsIgnoreCase(senderName)) {
                request = req;
                break;
            }
        }

        if (request == null) {
            target.sendMessage(Component.text("No pending duel request from " + senderName, NamedTextColor.RED));
            return;
        }

        targetRequests.remove(request.sender);
        
        if ("LOBBY".equalsIgnoreCase(plugin.getServerType())) {
             plugin.getQueueManager().dispatchDirectMatch(request.sender, target.getUniqueId(), request.mode, request.ranked, request.rounds);
        } else {
            target.sendMessage(Component.text("Duels can only be accepted in the Lobby!", NamedTextColor.RED));
        }
    }



    public void rejectRequest(Player target, String senderName) {
        Map<UUID, DuelRequest> targetRequests = pendingRequests.get(target.getUniqueId());
        if (targetRequests != null) {
            DuelRequest found = null;
            for (DuelRequest req : targetRequests.values()) {
                if (req.senderName.equalsIgnoreCase(senderName)) {
                    found = req;
                    break;
                }
            }
            
            if (found != null) {
                targetRequests.remove(found.sender);
                target.sendMessage(Component.text("You rejected the duel from " + senderName, NamedTextColor.YELLOW));
                // Notify sender if local, otherwise we'd need Redis
                Player sender = org.bukkit.Bukkit.getPlayer(found.sender);
                if (sender != null) {
                    sender.sendMessage(Component.text(target.getName() + " has rejected your duel request.", NamedTextColor.RED));
                }
                return;
            }
        }
        target.sendMessage(Component.text("No pending duel request from " + senderName, NamedTextColor.RED));
    }

}
