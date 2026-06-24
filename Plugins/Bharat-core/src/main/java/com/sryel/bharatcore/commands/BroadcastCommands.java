package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.title.Title;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BroadcastCommands implements CommandExecutor, TabCompleter {

    private final BharatCore plugin;

    public BroadcastCommands(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command cmd, @NotNull String label, @NotNull String[] args) {
        if (args.length < 2) {
            CC.send(sender, "<red>Usage: /" + label + " <type/player> <text...>");
            return true;
        }

        // --- CHECK IF TARGETED (Player Specific) ---
        Player target = Bukkit.getPlayer(args[0]);
        if (target != null) {
            handleTargeted(sender, target, args);
            return true;
        }

        // --- GLOBAL BROADCAST ---
        handleGlobal(sender, args[0].toUpperCase(), args);
        return true;
    }

    private void handleGlobal(CommandSender sender, String type, String[] args) {
        String msg = getMessage(args, 1);
        String path = "chat-settings.broadcast-settings.";
        
        // Granular Permission Check
        String perm = "bharatcore.broadcast.global." + type.toLowerCase();
        if (!sender.hasPermission("bharatcore.broadcast") && !sender.hasPermission(perm) && !sender.hasPermission("bharatcore.broadcast.global.*") && !sender.hasPermission("bharatcore.admin")) {
            CC.send(sender, "<red>You do not have permission for '" + type.toUpperCase() + "' broadcasts! <gray>(" + perm + ")");
            return;
        }

        if (plugin.getConfig().getBoolean(path + "enable-sounds", true)) {
            playBroadcastSounds();
        }

        switch (type.toUpperCase()) {
            case "TITLE":
                sendGlobalTitle(msg, path);
                break;
            case "ACTIONBAR":
                String abFormat = plugin.getConfig().getString(path + "actionbar-format", "{message}");
                Component abComp = CC.parseMixed(abFormat.replace("{message}", msg));
                Bukkit.getOnlinePlayers().forEach(p -> p.sendActionBar(abComp));
                break;
            default: // CHAT
                String chatFormat = plugin.getConfig().getString(path + "chat-format", "{message}");
                boolean emptyLines = plugin.getConfig().getBoolean(path + "empty-lines-chat", true);
                Component broadcastComp = CC.parseMixed(chatFormat.replace("{message}", msg));
                
                if (emptyLines) Bukkit.broadcast(Component.empty());
                Bukkit.broadcast(broadcastComp);
                if (emptyLines) Bukkit.broadcast(Component.empty());
                break;
        }
    }

    private void handleTargeted(CommandSender sender, Player target, String[] args) {
        if (args.length < 3) {
            CC.send(sender, "<red>Usage: /bc <player> <type> <message>");
            return;
        }

        String subType = args[1].toUpperCase();
        String msg = getMessage(args, 2);

        // Granular Permission Check
        String perm = "bharatcore.broadcast.targeted." + subType.toLowerCase();
        if (!sender.hasPermission("bharatcore.broadcast") && !sender.hasPermission(perm) && !sender.hasPermission("bharatcore.broadcast.targeted.*") && !sender.hasPermission("bharatcore.admin")) {
            CC.send(sender, "<red>You do not have permission for targeted '" + subType + "' alerts! <gray>(" + perm + ")");
            return;
        }

        String path = "chat-settings.broadcast-settings.targeted." + subType.toLowerCase();
        String format = plugin.getConfig().getString(path, plugin.getConfig().getString("chat-settings.broadcast-settings.chat-format", "{message}"));

        switch (subType) {
            case "TITLE":
                sendTargetedTitle(target, msg, "chat-settings.broadcast-settings.");
                break;
            case "ACTIONBAR":
                target.sendActionBar(CC.parseMixed(msg));
                break;
            default:
                target.sendMessage(CC.parseMixed(format.replace("{message}", msg)));
                break;
        }
        
        target.playSound(target.getLocation(), Sound.BLOCK_NOTE_BLOCK_BELL, 1f, 1f);
        CC.send(sender, "<green>Sent " + subType + " alert to " + target.getName() + "!");
    }

    private void sendGlobalTitle(String msg, String path) {
        String format = plugin.getConfig().getString(path + "title-format", "Broadcast|{message}");
        String[] parts = format.split("\\|");
        String title = parts[0].replace("{message}", msg);
        String subtitle = (parts.length > 1) ? parts[1].replace("{message}", msg) : "";

        int time = plugin.getConfig().getInt(path + "title-timespan", 4);
        Title titleComp = Title.title(CC.parseMixed(title), CC.parseMixed(subtitle), 
                Title.Times.times(Duration.ofMillis(500), Duration.ofSeconds(time), Duration.ofMillis(500)));
        
        Bukkit.getOnlinePlayers().forEach(p -> p.showTitle(titleComp));
    }

    private void sendTargetedTitle(Player target, String msg, String path) {
        String format = plugin.getConfig().getString(path + "title-format", "Alert|{message}");
        String[] parts = format.split("\\|");
        String title = parts[0].replace("{message}", msg);
        String subtitle = (parts.length > 1) ? parts[1].replace("{message}", msg) : "";

        int time = plugin.getConfig().getInt(path + "title-timespan", 4);
        Title titleComp = Title.title(CC.parseMixed(title), CC.parseMixed(subtitle), 
                Title.Times.times(Duration.ofMillis(500), Duration.ofSeconds(time), Duration.ofMillis(500)));
        
        target.showTitle(titleComp);
    }

    private String getMessage(String[] args, int start) {
        StringBuilder sb = new StringBuilder();
        for (int i = start; i < args.length; i++) {
            sb.append(args[i]).append(i == args.length - 1 ? "" : " ");
        }
        return sb.toString();
    }

    private void playBroadcastSounds() {
        Bukkit.getOnlinePlayers().forEach(p -> {
            p.playSound(p.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1f, 2f);
            p.playSound(p.getLocation(), Sound.BLOCK_NOTE_BLOCK_BELL, 1f, 1f);
        });
    }

    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command cmd, @NotNull String label, @NotNull String[] args) {
        List<String> completions = new ArrayList<>();
        if (args.length == 1) {
            completions.add("CHAT");
            completions.add("TITLE");
            completions.add("ACTIONBAR");
            completions.addAll(Bukkit.getOnlinePlayers().stream().map(Player::getName).toList());
        } else if (args.length == 2) {
            Player target = Bukkit.getPlayer(args[0]);
            if (target != null) {
                completions.add("CHAT");
                completions.add("TITLE");
                completions.add("ACTIONBAR");
                completions.add("WARN");
                completions.add("ALERT");
                completions.add("INFO");
            }
        }
        String lastArg = args[args.length - 1].toUpperCase();
        return completions.stream().filter(s -> s.toUpperCase().startsWith(lastArg)).collect(Collectors.toList());
    }
}
