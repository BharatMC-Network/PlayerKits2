package net.bharatmc.vote.velocity;

import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.scheduler.ScheduledTask;
import org.slf4j.Logger;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class VoteReminderManager {

    private static class ReminderMessage {
        String type;
        String content;
        String title;
        String subtitle;

        ReminderMessage(String type, String content) {
            this.type = type;
            this.content = content;
        }
    }

    private final BharatMCVoteVelocity plugin;
    private final ProxyServer proxy;
    private final Logger logger;
    private final Path configPath;

    private boolean enabled;
    private long intervalSeconds;
    private List<ReminderMessage> messages;
    private ScheduledTask task;
    private int msgIndex = 0;

    public VoteReminderManager(BharatMCVoteVelocity plugin) {
        this.plugin = plugin;
        this.proxy = plugin.getProxy();
        this.logger = plugin.getLogger();
        this.configPath = plugin.getDataDirectory().resolve("reminders.yml");
        this.messages = new ArrayList<>();
    }

    public void loadConfig() {
        try {
            if (!Files.exists(configPath)) {
                copyDefaultConfig();
            }

            List<String> lines = Files.readAllLines(configPath, StandardCharsets.UTF_8);
            messages.clear();

            ReminderMessage currentMessage = null;

            for (String line : lines) {
                String t = line.trim();
                if (t.isEmpty() || t.startsWith("#"))
                    continue;

                if (t.startsWith("enabled:")) {
                    enabled = Boolean.parseBoolean(t.substring(8).trim());
                } else if (t.startsWith("interval:")) {
                    intervalSeconds = Long.parseLong(t.substring(9).trim());
                } else if (t.startsWith("- type:")) {
                    // New message item (structured)
                    String type = t.substring(7).trim();
                    currentMessage = new ReminderMessage(type, "");
                    messages.add(currentMessage);
                } else if (t.startsWith("- \"") || t.startsWith("- '")) {
                    // New message item (simple string)
                    String content = t.substring(2).trim();
                    if ((content.startsWith("\"") && content.endsWith("\""))
                            || (content.startsWith("'") && content.endsWith("'"))) {
                        // This shouldn't happen if we strip properly, but let's be safe
                        // Actually, the prefix was - " so the content is "foo" or 'foo'
                        // We need to strip the last quote if it exists
                        if (content.endsWith("\"") || content.endsWith("'")) {
                            content = content.substring(0, content.length() - 1);
                        }
                    }
                    if (content.endsWith("\"") || content.endsWith("'")) {
                        // Double check strip
                        content = content.substring(0, content.length() - 1);
                    }

                    // Add legacy simple message as CHAT type
                    currentMessage = new ReminderMessage("chat", content);
                    messages.add(currentMessage);
                } else if (currentMessage != null) {
                    // Properties of current message
                    if (t.startsWith("content:")) {
                        String val = t.substring(8).trim();
                        if ((val.startsWith("\"") && val.endsWith("\""))
                                || (val.startsWith("'") && val.endsWith("'"))) {
                            val = val.substring(1, val.length() - 1);
                        }
                        currentMessage.content = val;
                    } else if (t.startsWith("title:")) {
                        String val = t.substring(6).trim();
                        if ((val.startsWith("\"") && val.endsWith("\""))
                                || (val.startsWith("'") && val.endsWith("'"))) {
                            val = val.substring(1, val.length() - 1);
                        }
                        currentMessage.title = val;
                    } else if (t.startsWith("subtitle:")) {
                        String val = t.substring(9).trim();
                        if ((val.startsWith("\"") && val.endsWith("\""))
                                || (val.startsWith("'") && val.endsWith("'"))) {
                            val = val.substring(1, val.length() - 1);
                        }
                        currentMessage.subtitle = val;
                    }
                }
            }
            logger.info("Loaded VoteReminders: Enabled={}, Interval={}s, Messages={}", enabled, intervalSeconds,
                    messages.size());

            startTask();

        } catch (IOException e) {
            logger.error("Failed to load reminders.yml", e);
        }
    }

    private void copyDefaultConfig() throws IOException {
        try (java.io.InputStream in = getClass().getClassLoader().getResourceAsStream("reminders.yml")) {
            if (in != null) {
                Files.createDirectories(configPath.getParent());
                Files.copy(in, configPath);
            }
        }
    }

    private void startTask() {
        if (task != null) {
            task.cancel();
        }

        if (enabled && !messages.isEmpty()) {
            task = proxy.getScheduler()
                    .buildTask(plugin, this::broadcastReminder)
                    .repeat(intervalSeconds, TimeUnit.SECONDS)
                    .schedule();
        }
    }

    private void broadcastReminder() {
        if (messages.isEmpty())
            return;

        ReminderMessage msg = messages.get(msgIndex);
        msgIndex = (msgIndex + 1) % messages.size();

        for (com.velocitypowered.api.proxy.Player player : proxy.getAllPlayers()) {
            sendReminderToPlayer(player, msg);
        }
    }

    private void sendReminderToPlayer(com.velocitypowered.api.proxy.Player player, ReminderMessage msg) {
        var serializer = net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.legacyAmpersand();

        try {
            if ("title".equalsIgnoreCase(msg.type)) {
                String titleText = msg.title != null ? msg.title.replace("{player}", player.getUsername()) : "";
                String subtitleText = msg.subtitle != null ? msg.subtitle.replace("{player}", player.getUsername())
                        : "";

                net.kyori.adventure.title.Title title = net.kyori.adventure.title.Title.title(
                        serializer.deserialize(titleText),
                        serializer.deserialize(subtitleText),
                        net.kyori.adventure.title.Title.Times.times(
                                java.time.Duration.ofMillis(500),
                                java.time.Duration.ofMillis(3000),
                                java.time.Duration.ofMillis(1000)));
                player.showTitle(title);

            } else if ("actionbar".equalsIgnoreCase(msg.type)) {
                String content = msg.content != null ? msg.content.replace("{player}", player.getUsername()) : "";
                player.sendActionBar(serializer.deserialize(content));

            } else {
                // Default to chat
                String content = msg.content != null ? msg.content.replace("{player}", player.getUsername()) : "";
                player.sendMessage(serializer.deserialize(content));
            }
        } catch (Exception e) {
            logger.error("Error sending reminder to " + player.getUsername(), e);
        }
    }
}
