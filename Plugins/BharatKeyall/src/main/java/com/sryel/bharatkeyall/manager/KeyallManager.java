package com.sryel.bharatkeyall.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatkeyall.BharatKeyall;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

import java.util.*;

import java.util.stream.Collectors;

public class KeyallManager {

    private final BharatKeyall plugin;
    private final Map<Integer, Long> tierCooldowns = new HashMap<>();
    private final Map<Integer, TierProgress> activeStates = new HashMap<>();
    private final Map<Integer, MilestoneTier> milestones = new TreeMap<>();
    private final Map<Integer, Long> lastApproachBroadcastTime = new HashMap<>();
    private org.bukkit.scheduler.BukkitTask periodicTask = null;
    private org.bukkit.scheduler.BukkitTask monitorTask = null;
    private int lastOnlineCount = 0;
    private int periodicMessageIndex = 0;

    // Helper method to get players, ignoring vanished (and optionally AFK)
    public List<Player> getValidPlayers(boolean ignoreAfkCheck) {
        List<Player> valid = new ArrayList<>();
        boolean checkCore = plugin.isBharatCoreEnabled();
        boolean checkAfk = ignoreAfkCheck && plugin.getConfig().getBoolean("ignore-afk-players", false);
        boolean checkVanish = plugin.getConfig().getBoolean("ignore-vanished-players", true);

        for (Player p : Bukkit.getOnlinePlayers()) {
            if (checkCore) {
                try {
                    if (checkVanish && com.sryel.bharatcore.BharatCore.getInstance().getStaffManager().isVanished(p.getUniqueId())) {
                        continue; // Skip vanished players
                    }
                    if (checkAfk && com.sryel.bharatcore.BharatCore.getInstance().getAfkManager().isAFK(p.getUniqueId())) {
                        continue; // Skip AFK players
                    }
                } catch (Exception e) {
                    // Ignore missing classes or API errors
                }
            }
            valid.add(p);
        }
        return valid;
    }

    public int getValidPlayerCount() {
        return getValidPlayers(false).size(); // For counting, we include AFK but exclude Vanished
    }

    public KeyallManager(BharatKeyall plugin) {
        this.plugin = plugin;
        this.lastOnlineCount = getValidPlayerCount();
        loadConfig();
    }

    public void loadConfig() {
        plugin.reloadConfig();
        milestones.clear();

        ConfigurationSection section = plugin.getConfig().getConfigurationSection("milestones");
        if (section != null) {
            for (String key : section.getKeys(false)) {
                ConfigurationSection tier = section.getConfigurationSection(key);
                if (tier != null) {
                    int target = tier.getInt("target-players");
                    List<String> rewards = tier.getStringList("rewards");
                    List<String> broadcasts = tier.getStringList("broadcasts");
                    String soundStr = tier.getString("sound");
                    String title = tier.getString("title");
                    String subtitle = tier.getString("subtitle");
                    
                    List<Integer> announceWhenRemaining = tier.getIntegerList("announce-when-remaining");
                    List<String> approachBroadcast = tier.getStringList("approach-broadcast");
                    String approachTitle = tier.getString("approach-title");
                    String approachSubtitle = tier.getString("approach-subtitle");
                    String approachSoundStr = tier.getString("approach-sound");
                    
                    int countdownSeconds = tier.getInt("countdown-seconds", 0);
                    String countdownBroadcast = tier.getString("countdown-broadcast");
                    String countdownTitle = tier.getString("countdown-title");
                    String countdownSubtitle = tier.getString("countdown-subtitle");
                    String countdownSoundStr = tier.getString("countdown-sound");

                    Sound sound = parseSound(soundStr);
                    Sound approachSound = parseSound(approachSoundStr);
                    Sound countdownSound = parseSound(countdownSoundStr);

                    milestones.put(target, new MilestoneTier(target, rewards, broadcasts, sound, getVolume(soundStr), getPitch(soundStr), title, subtitle,
                            announceWhenRemaining, approachBroadcast, approachTitle, approachSubtitle, approachSound, getVolume(approachSoundStr), getPitch(approachSoundStr),
                            countdownSeconds, countdownBroadcast, countdownTitle, countdownSubtitle, countdownSound, getVolume(countdownSoundStr), getPitch(countdownSoundStr)));
                }
            }
        }
        
        startPeriodicTask();
    }

    public void startPeriodicTask() {
        if (periodicTask != null) {
            periodicTask.cancel();
            periodicTask = null;
        }
        if (monitorTask != null) {
            monitorTask.cancel();
            monitorTask = null;
        }

        // 5 second continuous monitor
        monitorTask = Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            checkMilestones(getValidPlayerCount());
        }, 100L, 100L);

        if (!plugin.getConfig().getBoolean("periodic-announcement.enabled", false)) return;

        long intervalTicks = plugin.getConfig().getLong("periodic-announcement.interval-seconds", 3600) * 20L;

        periodicTask = Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            int nextTarget = getNextAvailableTarget();
            if (nextTarget == -1) return;

            int online = Bukkit.getOnlinePlayers().size();
            int remaining = nextTarget - online;
            if (remaining <= 0) return;

            List<Map<?, ?>> messages = plugin.getConfig().getMapList("periodic-announcement.messages");
            if (messages.isEmpty()) return;

            Map<?, ?> msgMap = messages.get(periodicMessageIndex % messages.size());
            periodicMessageIndex++;

            String title = msgMap.containsKey("title") ? (String) msgMap.get("title") : null;
            String subtitle = msgMap.containsKey("subtitle") ? (String) msgMap.get("subtitle") : null;
            String soundStr = msgMap.containsKey("sound") ? (String) msgMap.get("sound") : null;
            List<String> broadcast = msgMap.containsKey("broadcast") ? (List<String>) msgMap.get("broadcast") : new ArrayList<>();

            Sound sound = parseSound(soundStr);
            float volume = getVolume(soundStr);
            float pitch = getPitch(soundStr);

            String remainingStr = String.valueOf(remaining);
            String targetStr = String.valueOf(nextTarget);

            for (Player player : Bukkit.getOnlinePlayers()) {
                if (title != null || subtitle != null) {
                    String t = title != null ? format(title.replace("{remaining}", remainingStr).replace("{target}", targetStr), player) : "";
                    String s = subtitle != null ? format(subtitle.replace("{remaining}", remainingStr).replace("{target}", targetStr), player) : "";
                    player.sendTitle(t, s, 10, 70, 20);
                }
                if (sound != null) {
                    player.playSound(player.getLocation(), sound, volume, pitch);
                }
            }

            if (broadcast != null && !broadcast.isEmpty()) {
                for (String msg : broadcast) {
                    Bukkit.broadcastMessage(format(msg.replace("{remaining}", remainingStr).replace("{target}", targetStr), null));
                }
            }
        }, intervalTicks, intervalTicks);
    }

    private Sound parseSound(String soundStr) {
        if (soundStr != null && !soundStr.isEmpty()) {
            try {
                return Sound.valueOf(soundStr.split(";")[0]);
            } catch (Exception e) {
                plugin.getLogger().warning("Invalid sound format: " + soundStr);
            }
        }
        return null;
    }

    private float getVolume(String soundStr) {
        if (soundStr != null && soundStr.contains(";")) {
            String[] split = soundStr.split(";");
            if (split.length > 1) return Float.parseFloat(split[1]);
        }
        return 1.0f;
    }

    private float getPitch(String soundStr) {
        if (soundStr != null && soundStr.contains(";")) {
            String[] split = soundStr.split(";");
            if (split.length > 2) return Float.parseFloat(split[2]);
        }
        return 1.0f;
    }

    public void checkMilestones(int onlinePlayers) {
        int oldOnline = this.lastOnlineCount;
        this.lastOnlineCount = onlinePlayers;

        // Approach Announcements (Anti-Spam)
        int nextTarget = getNextAvailableTarget();
        if (nextTarget != -1) {
            MilestoneTier nextTier = milestones.get(nextTarget);
            int remaining = nextTarget - onlinePlayers;
            // Only announce if we moved UP into this remaining milestone
            if (onlinePlayers > oldOnline && nextTier.getAnnounceWhenRemaining().contains(remaining)) {
                long approachCooldown = plugin.getConfig().getInt("approach-cooldown-seconds", 60) * 1000L;
                long lastBroadcast = lastApproachBroadcastTime.getOrDefault(remaining, 0L);
                if (System.currentTimeMillis() - lastBroadcast > approachCooldown) {
                    broadcastApproach(nextTier, remaining);
                    lastApproachBroadcastTime.put(remaining, System.currentTimeMillis());
                }
            }
        }

        for (MilestoneTier tier : milestones.values()) {
            int target = tier.getTargetPlayers();
            if (isTierOnCooldown(target)) continue;

            TierProgress progress = activeStates.computeIfAbsent(target, k -> new TierProgress());

            switch (progress.state) {
                case IDLE:
                    if (onlinePlayers >= target) {
                        long stabilizeSecs = plugin.getConfig().getInt("stabilize-seconds", 120);
                        progress.setState(TierState.STABILIZING, stabilizeSecs);
                        String msg = plugin.getConfig().getString("messages.stabilize-started", "");
                        if (!msg.isEmpty()) {
                            String prefix = plugin.getConfig().getString("messages.prefix", "");
                            Bukkit.broadcastMessage(format(prefix + msg.replace("{time}", String.valueOf(stabilizeSecs / 60)).replace("{target}", String.valueOf(target)), null));
                        }
                        // Instant visual feedback for players
                        for (Player p : getValidPlayers(false)) {
                            p.sendTitle(format("&a&lTARGET REACHED!", null), format("&7Hold the count for " + (stabilizeSecs / 60) + " minutes!", null), 10, 70, 20);
                            p.playSound(p.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.0f);
                        }
                    }
                    break;
                case STABILIZING:
                    if (onlinePlayers < target) {
                        long recoverySecs = plugin.getConfig().getInt("recovery-seconds", 300);
                        progress.setState(TierState.RECOVERING, recoverySecs);
                        long stateCooldown = plugin.getConfig().getInt("state-broadcast-cooldown-seconds", 30) * 1000L;
                        if (System.currentTimeMillis() - progress.lastStateBroadcastTime > stateCooldown) {
                            String msg = plugin.getConfig().getString("messages.recovery-started", "");
                            if (!msg.isEmpty()) {
                                String prefix = plugin.getConfig().getString("messages.prefix", "");
                                Bukkit.broadcastMessage(format(prefix + msg.replace("{time}", String.valueOf(recoverySecs / 60)).replace("{target}", String.valueOf(target)), null));
                            }
                            progress.lastStateBroadcastTime = System.currentTimeMillis();
                            // Visual feedback for dropping
                            for (Player p : getValidPlayers(false)) {
                                p.sendTitle(format("&c&lPLAYER LEFT!", null), format("&7You have " + (recoverySecs / 60) + " minutes to recover!", null), 10, 70, 20);
                                p.playSound(p.getLocation(), Sound.ENTITY_VILLAGER_NO, 1.0f, 1.0f);
                            }
                        }
                    } else if (progress.isTimerExpired()) {
                        progress.setState(TierState.COUNTING_DOWN, tier.getCountdownSeconds());
                        startCooldown(target); // Start cooldown immediately to prevent double triggers
                        if (tier.getCountdownSeconds() > 0) {
                            runCountdown(tier, tier.getCountdownSeconds());
                        } else {
                            triggerKeyall(tier, false);
                        }
                    }
                    break;
                case RECOVERING:
                    if (onlinePlayers >= target) {
                        long stabilizeSecs = plugin.getConfig().getInt("stabilize-seconds", 120);
                        progress.setState(TierState.STABILIZING, stabilizeSecs);
                        long stateCooldown = plugin.getConfig().getInt("state-broadcast-cooldown-seconds", 30) * 1000L;
                        if (System.currentTimeMillis() - progress.lastStateBroadcastTime > stateCooldown) {
                            String msg = plugin.getConfig().getString("messages.recovery-recovered", "");
                            if (!msg.isEmpty()) {
                                String prefix = plugin.getConfig().getString("messages.prefix", "");
                                Bukkit.broadcastMessage(format(prefix + msg.replace("{time}", String.valueOf(stabilizeSecs / 60)).replace("{target}", String.valueOf(target)), null));
                            }
                            progress.lastStateBroadcastTime = System.currentTimeMillis();
                            for (Player p : getValidPlayers(false)) {
                                p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f);
                            }
                        }
                    } else if (progress.isTimerExpired()) {
                        progress.setState(TierState.IDLE, 0);
                        String msg = plugin.getConfig().getString("messages.recovery-failed", "");
                        if (!msg.isEmpty()) {
                            String prefix = plugin.getConfig().getString("messages.prefix", "");
                            Bukkit.broadcastMessage(format(prefix + msg.replace("{target}", String.valueOf(target)), null));
                        }
                    }
                    break;
                case COUNTING_DOWN:
                    // Handled by runCountdown task
                    break;
            }
        }
    }

    private void broadcastApproach(MilestoneTier tier, int remaining) {
        String remainingStr = String.valueOf(remaining);
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (tier.getApproachTitle() != null || tier.getApproachSubtitle() != null) {
                String t = tier.getApproachTitle() != null ? format(tier.getApproachTitle().replace("{remaining}", remainingStr), player) : "";
                String s = tier.getApproachSubtitle() != null ? format(tier.getApproachSubtitle().replace("{remaining}", remainingStr), player) : "";
                player.sendTitle(t, s, 10, 70, 20);
            }
            if (tier.getApproachSound() != null) {
                player.playSound(player.getLocation(), tier.getApproachSound(), tier.getApproachVolume(), tier.getApproachPitch());
            }
        }
        for (String msg : tier.getApproachBroadcast()) {
            Bukkit.broadcastMessage(format(msg.replace("{remaining}", remainingStr), null));
        }
    }

    private void runCountdown(MilestoneTier tier, int secondsLeft) {
        if (secondsLeft <= 0) {
            triggerKeyall(tier, false);
            return;
        }

        String timeStr = String.valueOf(secondsLeft);
        for (Player player : getValidPlayers(false)) {
            if (tier.getCountdownTitle() != null || tier.getCountdownSubtitle() != null) {
                String t = tier.getCountdownTitle() != null ? format(tier.getCountdownTitle().replace("{time}", timeStr), player) : "";
                String s = tier.getCountdownSubtitle() != null ? format(tier.getCountdownSubtitle().replace("{time}", timeStr), player) : "";
                player.sendTitle(t, s, 5, 20, 5);
            }
            if (tier.getCountdownSound() != null) {
                player.playSound(player.getLocation(), tier.getCountdownSound(), tier.getCountdownVolume(), tier.getCountdownPitch());
            }
        }
        
        if (tier.getCountdownBroadcast() != null && !tier.getCountdownBroadcast().isEmpty()) {
            if (secondsLeft % 10 == 0 || secondsLeft <= 5) {
                Bukkit.broadcastMessage(format(tier.getCountdownBroadcast().replace("{time}", timeStr), null));
            }
        }

        Bukkit.getScheduler().runTaskLater(plugin, () -> runCountdown(tier, secondsLeft - 1), 20L);
    }

    public void triggerKeyall(MilestoneTier tier, boolean isManual) {
        boolean ignoreAfk = plugin.getConfig().getBoolean("ignore-afk-players", true);
        List<Player> validPlayers = getValidPlayers(ignoreAfk);

        for (Player player : validPlayers) {
            // Send Titles
            if (tier.getTitle() != null || tier.getSubtitle() != null) {
                String t = tier.getTitle() != null ? format(tier.getTitle(), player) : "";
                String s = tier.getSubtitle() != null ? format(tier.getSubtitle(), player) : "";
                player.sendTitle(t, s, 10, 70, 20);
            }
            
            // Play Sound
            if (tier.getSound() != null) {
                player.playSound(player.getLocation(), tier.getSound(), tier.getVolume(), tier.getPitch());
            }
        }

        // Broadcast messages
        for (String msg : tier.getBroadcasts()) {
            Bukkit.broadcastMessage(format(msg, null));
        }

        List<String> consoleCommands = new ArrayList<>();
        List<String> playerCommands = new ArrayList<>();

        for (String cmd : tier.getRewards()) {
            if (cmd.toUpperCase().startsWith("[CONSOLE]")) {
                consoleCommands.add(cmd.substring(9).trim());
            } else if (cmd.toUpperCase().startsWith("[PLAYER]")) {
                playerCommands.add(cmd.substring(8).trim());
            } else {
                playerCommands.add(cmd); // Default to player commands
            }
        }

        // Execute console commands once globally
        for (String cmd : consoleCommands) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
        }

        // Staggered Command Execution for player commands
        int staggerDelay = plugin.getConfig().getInt("stagger-delay-ticks", 2);
        int batchSize = plugin.getConfig().getInt("players-per-batch", 10);

        executeCommandsStaggered(validPlayers, playerCommands, batchSize, staggerDelay);
        
        activeStates.remove(tier.getTargetPlayers());

        if (!isManual) {
            // Announce Next Target after 5 minutes (6000 ticks)
            Bukkit.getScheduler().runTaskLater(plugin, () -> {
                int nextTarget = getNextAvailableTarget();
                if (nextTarget != -1) {
                    List<String> nextAnnounce = plugin.getConfig().getStringList("messages.next-tier-announcement");
                    for (String msg : nextAnnounce) {
                        Bukkit.broadcastMessage(format(msg.replace("{target}", String.valueOf(nextTarget)), null));
                    }
                }
            }, 5 * 60 * 20L);
        }
    }

    private void executeCommandsStaggered(List<Player> players, List<String> commands, int batchSize, int delayTicks) {
        if (players.isEmpty() || commands.isEmpty()) return;

        int currentBatch = 0;
        for (int i = 0; i < players.size(); i += batchSize) {
            int endIndex = Math.min(i + batchSize, players.size());
            List<Player> batch = players.subList(i, endIndex);

            Bukkit.getScheduler().runTaskLater(plugin, () -> {
                for (Player p : batch) {
                    for (String cmd : commands) {
                        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd.replace("{player}", p.getName()));
                    }
                }
            }, (long) currentBatch * delayTicks);
            
            currentBatch++;
        }
    }

    private void startCooldown(int target) {
        int seconds = plugin.getConfig().getInt("tier-cooldown-seconds", 3600);
        long end = System.currentTimeMillis() + (seconds * 1000L);
        // Put this tier AND ALL lower tiers on cooldown
        for (Integer t : milestones.keySet()) {
            if (t <= target) {
                tierCooldowns.put(t, end);
            }
        }
    }

    public boolean isTierOnCooldown(int target) {
        return tierCooldowns.containsKey(target) && System.currentTimeMillis() < tierCooldowns.get(target);
    }

    public boolean isTierCountingDown(int target) {
        TierProgress progress = activeStates.get(target);
        return progress != null && progress.state == TierState.COUNTING_DOWN;
    }

    public long getHighestCooldownMillis() {
        long highest = 0;
        for (Long end : tierCooldowns.values()) {
            if (end > System.currentTimeMillis() && end - System.currentTimeMillis() > highest) {
                highest = end - System.currentTimeMillis();
            }
        }
        return highest;
    }

    public long getCooldownMillis(int target) {
        if (tierCooldowns.containsKey(target)) {
            long remaining = tierCooldowns.get(target) - System.currentTimeMillis();
            return Math.max(0, remaining);
        }
        return 0;
    }

    public Integer getChasingTarget() {
        int online = getValidPlayerCount();
        for (Integer target : milestones.keySet()) {
            if (isTierOnCooldown(target)) continue;

            TierProgress progress = activeStates.get(target);
            if (progress != null && progress.state != TierState.IDLE) {
                return target;
            }

            if (target > online) {
                return target;
            }
        }
        return null;
    }

    public Integer getHighestTarget() {
        if (milestones.isEmpty()) return null;
        return ((TreeMap<Integer, MilestoneTier>) milestones).lastKey();
    }

    public int getNextAvailableTarget() {
        Integer target = getChasingTarget();
        return target != null ? target : -1;
    }
    
    public MilestoneTier getTierByTarget(int target) {
        return milestones.get(target);
    }

    public String format(String message, Player player) {
        if (message == null) return "";
        
        if (player != null) {
            message = message.replace("{player}", player.getName());
            if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
                message = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(player, message);
            }
        }
        
        // Use standard BungeeChatColor to support both &c and Hex &#RRGGBB natively
        return net.md_5.bungee.api.ChatColor.translateAlternateColorCodes('&', message);
    }

    public static class MilestoneTier {
        private final int targetPlayers;
        private final List<String> rewards;
        private final List<String> broadcasts;
        private final Sound sound;
        private final float volume;
        private final float pitch;
        private final String title;
        private final String subtitle;

        private final List<Integer> announceWhenRemaining;
        private final List<String> approachBroadcast;
        private final String approachTitle;
        private final String approachSubtitle;
        private final Sound approachSound;
        private final float approachVolume;
        private final float approachPitch;

        private final int countdownSeconds;
        private final String countdownBroadcast;
        private final String countdownTitle;
        private final String countdownSubtitle;
        private final Sound countdownSound;
        private final float countdownVolume;
        private final float countdownPitch;

        public MilestoneTier(int targetPlayers, List<String> rewards, List<String> broadcasts, Sound sound, float volume, float pitch, String title, String subtitle,
                             List<Integer> announceWhenRemaining, List<String> approachBroadcast, String approachTitle, String approachSubtitle, Sound approachSound, float approachVolume, float approachPitch,
                             int countdownSeconds, String countdownBroadcast, String countdownTitle, String countdownSubtitle, Sound countdownSound, float countdownVolume, float countdownPitch) {
            this.targetPlayers = targetPlayers;
            this.rewards = rewards;
            this.broadcasts = broadcasts;
            this.sound = sound;
            this.volume = volume;
            this.pitch = pitch;
            this.title = title;
            this.subtitle = subtitle;
            this.announceWhenRemaining = announceWhenRemaining;
            this.approachBroadcast = approachBroadcast;
            this.approachTitle = approachTitle;
            this.approachSubtitle = approachSubtitle;
            this.approachSound = approachSound;
            this.approachVolume = approachVolume;
            this.approachPitch = approachPitch;
            this.countdownSeconds = countdownSeconds;
            this.countdownBroadcast = countdownBroadcast;
            this.countdownTitle = countdownTitle;
            this.countdownSubtitle = countdownSubtitle;
            this.countdownSound = countdownSound;
            this.countdownVolume = countdownVolume;
            this.countdownPitch = countdownPitch;
        }

        public int getTargetPlayers() { return targetPlayers; }
        public List<String> getRewards() { return rewards; }
        public List<String> getBroadcasts() { return broadcasts; }
        public Sound getSound() { return sound; }
        public float getVolume() { return volume; }
        public float getPitch() { return pitch; }
        public String getTitle() { return title; }
        public String getSubtitle() { return subtitle; }

        public List<Integer> getAnnounceWhenRemaining() { return announceWhenRemaining != null ? announceWhenRemaining : new ArrayList<>(); }
        public List<String> getApproachBroadcast() { return approachBroadcast != null ? approachBroadcast : new ArrayList<>(); }
        public String getApproachTitle() { return approachTitle; }
        public String getApproachSubtitle() { return approachSubtitle; }
        public Sound getApproachSound() { return approachSound; }
        public float getApproachVolume() { return approachVolume; }
        public float getApproachPitch() { return approachPitch; }

        public int getCountdownSeconds() { return countdownSeconds; }
        public String getCountdownBroadcast() { return countdownBroadcast; }
        public String getCountdownTitle() { return countdownTitle; }
        public String getCountdownSubtitle() { return countdownSubtitle; }
        public Sound getCountdownSound() { return countdownSound; }
        public float getCountdownVolume() { return countdownVolume; }
        public float getCountdownPitch() { return countdownPitch; }
    }

    public static class TierProgress {
        public TierState state = TierState.IDLE;
        public long stateStartTime = 0;
        public long timerDurationSeconds = 0;
        public long lastStateBroadcastTime = 0;
        
        public void setState(TierState newState, long durationSeconds) {
            this.state = newState;
            this.stateStartTime = System.currentTimeMillis();
            this.timerDurationSeconds = durationSeconds;
        }
        
        public boolean isTimerExpired() {
            return System.currentTimeMillis() >= stateStartTime + (timerDurationSeconds * 1000L);
        }
    }

    public enum TierState {
        IDLE,
        STABILIZING,
        RECOVERING,
        COUNTING_DOWN
    }
}
