package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ModerationManager {

    private final BharatCore plugin;
    private final Map<UUID, java.util.List<SpamEntry>> messageHistory = new ConcurrentHashMap<>();
    
    private static class SpamEntry {
        private final String normalized;
        private final long timestamp;

        public SpamEntry(String normalized, long timestamp) {
            this.normalized = normalized;
            this.timestamp = timestamp;
        }
    }
    
    // Performance optimization: pre-compile regex patterns
    private final Pattern floodPattern;
    private final Pattern adPattern = Pattern.compile("([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}|(\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}\\.\\d{1,3})");
    private final Pattern repeatCharPattern = Pattern.compile("(\\w)\\1{2,}");
    private final Pattern repeatSymbolPattern = Pattern.compile("([^\\wñ])\\1{2,}");

    public ModerationManager(BharatCore plugin) {
        this.plugin = plugin;
        String floodRegex = plugin.getConfig().getString("chat-settings.chat-moderation.flood.pattern", "(\\w)\\1{5,}|(\\w{28,})|([^\\wñ]{20,})|(^.{220,}$)");
        this.floodPattern = Pattern.compile(floodRegex);
    }

    /**
     * Checks a message for excessive caps and processes it accordingly.
     */
    public String handleCaps(Player player, String message) {
        if (player.hasPermission("bharatcore.bypass.caps")) return message;
        ConfigurationSection config = plugin.getConfig().getConfigurationSection("chat-settings.chat-moderation.caps");
        if (config == null || !config.getBoolean("enabled", true)) return message;

        int max = config.getInt("max-amount", 5);
        int capsCount = 0;

        for (int i = 0; i < message.length(); i++) {
            if (Character.isUpperCase(message.charAt(i))) {
                capsCount++;
            }
        }

        if (capsCount > max) {
            notifyStaff(config, player, message);

            if (config.getBoolean("replace-with-lowercase", true)) {
                return message.toLowerCase();
            } else {
                CC.send(player, "<red>Please don't use too many caps!");
                return null;
            }
        }

        return message;
    }

    /**
     * Checks a message for flood (repeated characters) and processes it.
     */
    public String handleFlood(Player player, String message) {
        if (player.hasPermission("bharatcore.bypass.flood")) return message;
        ConfigurationSection config = plugin.getConfig().getConfigurationSection("chat-settings.chat-moderation.flood");
        if (config == null || !config.getBoolean("enabled", true)) return message;

        Matcher matcher = floodPattern.matcher(message);

        if (matcher.find()) {
            notifyStaff(config, player, message);

            if (config.getBoolean("replace", true)) {
                // Perform smart replacement
                String cleaned = repeatCharPattern.matcher(message).replaceAll("$1$1"); // keeps two
                cleaned = repeatSymbolPattern.matcher(cleaned).replaceAll("$1$1");
                
                if (cleaned.length() > 220) {
                    cleaned = cleaned.substring(0, 217) + "...";
                }
                
                return cleaned;
            } else {
                CC.send(player, "<red>Please don't flood the chat!");
                return null;
            }
        }
        return message;
    }

    /**
     * Checks a message for spam (similarity to previous message).
     */
    public boolean handleSpam(Player player, String message) {
        if (player.hasPermission("bharatcore.bypass.spam")) return true;
        ConfigurationSection config = plugin.getConfig().getConfigurationSection("chat-settings.chat-moderation.spam");
        if (config == null || !config.getBoolean("enabled", true)) return true;

        int historySize = config.getInt("history-size", 3);
        if (historySize <= 0) return true;

        boolean useNormalization = config.getBoolean("use-normalization", true);
        String messageToCheck = useNormalization ? normalize(message) : message.toLowerCase();
        
        // Skip filtering for very short messages if configured (e.g. "gg", "hi")
        int minLength = config.getInt("min-message-length", 0);
        if (messageToCheck.length() < minLength) return true;

        long now = System.currentTimeMillis();
        
        // Get or create history for this player
        java.util.List<SpamEntry> history = messageHistory.computeIfAbsent(player.getUniqueId(), k -> new java.util.concurrent.CopyOnWriteArrayList<>());
        
        int threshold = config.getInt("similarity-percentage", 80);
        int lookbackSeconds = config.getInt("lookback-seconds", 20);

        for (SpamEntry entry : history) {
            // Only check messages within the lookback period
            if (now - entry.timestamp > lookbackSeconds * 1000L) continue;

            double similarity = getSimilarity(entry.normalized, messageToCheck);
            
            if (similarity >= threshold) {
                // Special case: if both are empty (just symbols), they match 100%
                if (messageToCheck.isEmpty() && entry.normalized.isEmpty()) {
                    notifyStaff(config, player, message);
                    CC.send(player, "<red>Please don't repeat symbols or empty messages!");
                    return false;
                }

                notifyStaff(config, player, message);
                CC.send(player, "<red>Please don't repeat the same message!");
                return false;
            }
        }

        // Add current to history and maintain size
        history.add(0, new SpamEntry(messageToCheck, now));
        while (history.size() > historySize) {
            history.remove(history.size() - 1);
        }
        
        return true;
    }

    /**
     * Checks for blocked words and either cancels or replaces them.
     * Includes advanced bypass detection (normalization, space-removal, duplicate-collapsing).
     */
    public String handleSwear(Player sender, String message) {
        if (sender.hasPermission("bharatcore.bypass.swear")) return message;
        ConfigurationSection config = plugin.getConfig().getConfigurationSection("chat-settings.chat-moderation.anti-swear");
        if (config == null || !config.getBoolean("enabled", true)) return message;

        Set<String> blockedWords = plugin.getConfigManager().blockedWords;
        if (blockedWords == null || blockedWords.isEmpty()) return message;

        boolean cancel = config.getBoolean("cancel-message", false);
        String replacement = config.getString("replacement", "***");
        
        // 1. Exact match / Contains check (Fast Path)
        String lowerMsg = message.toLowerCase();
        boolean found = false;
        String detectedWord = "";

        for (String word : blockedWords) {
            if (lowerMsg.contains(word.toLowerCase())) {
                // Check if this match is actually part of a whitelisted word
                if (isWhitelisted(lowerMsg, word.toLowerCase())) {
                    continue;
                }

                found = true;
                detectedWord = word;
                if (!cancel) {
                    message = message.replaceAll("(?i)" + Pattern.quote(word), replacement);
                }
            }
        }

        // 2. Advanced Bypass Check (Normalization)
        if (!found) {
            String normalized = normalize(message);
            for (String word : blockedWords) {
                String normalizedWord = word.toLowerCase();
                if (normalized.contains(normalizedWord)) {
                    if (isWhitelisted(normalized, normalizedWord)) continue;

                    found = true;
                    detectedWord = word;
                    // If detected via normalization but not exact match, ALWAYS block it
                    // because we can't cleanly replace a fragmented/bypassed word.
                    CC.send(sender, "<red>Your message was blocked for containing swearing (Bypass Attempt).");
                    notifyStaffSimple(config, sender, detectedWord + " (Bypass)");
                    return null;
                }
            }
        }

        if (found) {
            notifyStaffSimple(config, sender, detectedWord);
            if (cancel) {
                CC.send(sender, "<red>Your message was blocked for containing swearing.");
                return null;
            }
        }

        return message;
    }

    private boolean isWhitelisted(String normalizedMsg, String blockedWord) {
        Set<String> whitelist = plugin.getConfigManager().whitelistedWords;
        if (whitelist == null || whitelist.isEmpty()) return false;

        for (String white : whitelist) {
            String normalizedWhite = white.toLowerCase();
            // If the whitelisted word contains the blocked word (e.g. "glass" contains "ass")
            if (normalizedWhite.contains(blockedWord)) {
                // And the message contains the whitelisted word at the same position or similar
                if (normalizedMsg.contains(normalizedWhite)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void handleQuit(UUID uuid) {
        messageHistory.remove(uuid);
    }

    private String normalize(String input) {
        if (input == null) return "";
        
        // 1. Lowercase and remove all symbols/spaces (High Performance loop)
        StringBuilder sb = new StringBuilder();
        for (char c : input.toLowerCase().toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                sb.append(c);
            }
        }
        String normalized = sb.toString();
        
        // 2. Leetspeak mapping
        normalized = normalized.replace("0", "o")
                               .replace("1", "i")
                               .replace("3", "e")
                               .replace("4", "a")
                               .replace("5", "s")
                               .replace("7", "t")
                               .replace("8", "b");
        
        // 3. Collapse repeated characters (e.g., fffuuuuck -> fuck)
        StringBuilder collapsed = new StringBuilder();
        if (!normalized.isEmpty()) {
            char last = normalized.charAt(0);
            collapsed.append(last);
            for (int i = 1; i < normalized.length(); i++) {
                char current = normalized.charAt(i);
                if (current != last) {
                    collapsed.append(current);
                    last = current;
                }
            }
        }
        
        return collapsed.toString();
    }

    /**
     * Checks for advertisements (links/IPs) and blocks them if not whitelisted.
     */
    public String handleAds(Player sender, String message) {
        if (sender.hasPermission("bharatcore.bypass.ads")) return message;
        ConfigurationSection config = plugin.getConfig().getConfigurationSection("chat-settings.chat-moderation.anti-ad");
        if (config == null || !config.getBoolean("enabled", true)) return message;

        java.util.List<String> whitelist = config.getStringList("whitelist");
        Matcher matcher = adPattern.matcher(message);
        boolean foundAd = false;
        String detectedAd = "";

        while (matcher.find()) {
            String match = matcher.group().toLowerCase();
            boolean whitelisted = false;
            for (String allowed : whitelist) {
                if (match.contains(allowed.toLowerCase())) {
                    whitelisted = true;
                    break;
                }
            }

            if (!whitelisted) {
                foundAd = true;
                detectedAd = match;
                break;
            }
        }

        if (foundAd) {
            notifyStaffSimple(config, sender, detectedAd);
            CC.send(sender, "<red>Advertisements are not allowed in chat!");
            return null;
        }

        return message;
    }

    private void notifyStaff(ConfigurationSection config, Player violator, String message) {
        String notifyFormat = config.getString("notification", "");
        String perm = config.getString("permission-notify", "bharatcore.notify");
        
        if (!notifyFormat.isEmpty()) {
            String staffMsg = notifyFormat.replace("{player}", violator.getName()).replace("{message}", message);
            final String finalMsg = staffMsg;
            Bukkit.getOnlinePlayers().stream()
                    .filter(p -> p.hasPermission(perm))
                    .forEach(p -> p.sendMessage(CC.parseMixed(finalMsg)));
        }
    }

    private void notifyStaffSimple(ConfigurationSection config, Player violator, String word) {
        String notifyFormat = config.getString("notification", "");
        String perm = config.getString("permission-notify", "bharatcore.notify");
        
        if (!notifyFormat.isEmpty()) {
            String staffMsg = notifyFormat.replace("{player}", violator.getName()).replace("{word}", word);
            final String finalMsg = staffMsg;
            Bukkit.getOnlinePlayers().stream()
                    .filter(p -> p.hasPermission(perm))
                    .forEach(p -> p.sendMessage(CC.parseMixed(finalMsg)));
        }
    }

    private double getSimilarity(String s1, String s2) {
        String longer = s1, shorter = s2;
        if (s1.length() < s2.length()) {
            longer = s2;
            shorter = s1;
        }
        int longerLength = longer.length();
        if (longerLength == 0) return 100.0;
        return ((longerLength - editDistance(longer, shorter)) / (double) longerLength) * 100.0;
    }

    private int editDistance(String s1, String s2) {
        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();
        int[] costs = new int[s2.length() + 1];
        for (int i = 0; i <= s1.length(); i++) {
            int lastValue = i;
            for (int j = 0; j <= s2.length(); j++) {
                if (i == 0) {
                    costs[j] = j;
                } else {
                    if (j > 0) {
                        int newValue = costs[j - 1];
                        if (s1.charAt(i - 1) != s2.charAt(j - 1)) {
                            newValue = Math.min(Math.min(newValue, lastValue), costs[j]) + 1;
                        }
                        costs[j - 1] = lastValue;
                        lastValue = newValue;
                    }
                }
            }
            if (i > 0) costs[s2.length()] = lastValue;
        }
        return costs[s2.length()];
    }
}
