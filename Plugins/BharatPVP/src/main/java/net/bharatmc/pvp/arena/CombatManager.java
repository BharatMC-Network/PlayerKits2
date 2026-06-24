package net.bharatmc.pvp.arena;

import net.bharatmc.pvp.BharatPVP;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.Bukkit;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

public class CombatManager implements Listener {

    private final BharatPVP plugin;
    private final Map<UUID, DuelMatch> activeMatches = new ConcurrentHashMap<>();
    private final Map<UUID, DuelMatch> pendingMatches = new ConcurrentHashMap<>();
    private final Set<UUID> frozenPlayers = Collections.newSetFromMap(new ConcurrentHashMap<>());
    private final Map<UUID, InventorySnapshot> snapshots = new ConcurrentHashMap<>();

    public CombatManager(BharatPVP plugin) {
        this.plugin = plugin;
        startBoundsTask();
    }

    private void startBoundsTask() {
        plugin.getServer().getAsyncScheduler().runAtFixedRate(plugin, task -> {
            // Use a Set to track processed matches since they are stored twice in activeMatches
            java.util.Set<DuelMatch> processedMatches = java.util.Collections.newSetFromMap(new java.util.IdentityHashMap<>());
            
            for (DuelMatch match : activeMatches.values()) {
                if (match == null || match.isEnding || !processedMatches.add(match)) continue;

                // Check both players in the match
                for (UUID pid : new UUID[]{match.p1, match.p2}) {
                    Player player = org.bukkit.Bukkit.getPlayer(pid);
                    if (player == null || !player.isOnline()) continue;

                    MapManager.ArenaTemplate template = plugin.getMapManager().getTemplate(match.templateName);
                    if (template == null) continue;

                    Location loc = player.getLocation();
                    boolean sumo = match.arenaType.equalsIgnoreCase("SUMO");
                    
                    // Boundary Checks
                    boolean out = false;
                    if (loc.getY() < 0 || (sumo && loc.getY() < 60)) {
                        out = true;
                    } else if (template.corner1 != null && template.corner2 != null) {
                        if (!isInside(loc, template.corner1, template.corner2)) {
                            out = true;
                        }
                    }

                    if (out) {
                        handleOOB(player, match);
                    }
                }
            }
        }, 1, 500, TimeUnit.MILLISECONDS);
    }


    private void handleOOB(Player player, DuelMatch match) {
        if (match == null || match.isEnding) return;
        
        plugin.getServer().getRegionScheduler().run(plugin, player.getLocation(), t -> {
            if (match.isEnding) return;
            
            if (match.arenaType.equalsIgnoreCase("SUMO")) {
                UUID opponentId = match.p1.equals(player.getUniqueId()) ? match.p2 : match.p1;
                Player opponent = Bukkit.getPlayer(opponentId);
                if (opponent != null) {
                    endMatch(opponent, player);
                }
            } else {
                player.sendMessage(Component.text("⚠ You cannot leave the arena boundary!", NamedTextColor.RED));
                MapManager.ArenaTemplate template = plugin.getMapManager().getTemplate(match.templateName);
                if (template != null) {
                    org.bukkit.World world = player.getWorld();
                    Location spawn = match.p1.equals(player.getUniqueId()) ? template.spawn1 : template.spawn2;
                    player.teleport(replaceWorld(spawn, world));
                    plugin.getRankingManager().playSound(player, Sound.ENTITY_ENDERMAN_TELEPORT, 1.0f);
                }
            }
        });
    }


    private boolean isInside(Location loc, Location c1, Location c2) {
        double x1 = Math.min(c1.getX(), c2.getX());
        double x2 = Math.max(c1.getX(), c2.getX());
        double z1 = Math.min(c1.getZ(), c2.getZ());
        double z2 = Math.max(c1.getZ(), c2.getZ());
        return loc.getX() >= x1 && loc.getX() <= x2 && loc.getZ() >= z1 && loc.getZ() <= z2;
    }

    /**
     * Internal class to track a specific 1v1 match metrics.
     */
    public static class DuelMatch {
        public final UUID p1, p2;
        public final String mode;
        public final String templateName;
        public final String worldName;
        public final boolean ranked;
        public final String arenaType; // BUG-14: cached at creation, no DB call per second
        public long startTime;
        
        public int p1Hits, p2Hits;
        public int p1Combo, p2Combo;
        public int p1MaxCombo, p2MaxCombo;
        public double p1DamageDealt = 0.0, p2DamageDealt = 0.0;
        public final Map<UUID, Integer> potsThrown = new HashMap<>();
        public boolean isEnding = false;
        public final Set<org.bukkit.Location> placedBlocks = Collections.newSetFromMap(new ConcurrentHashMap<>());

        public DuelMatch(UUID p1, UUID p2, String mode, String templateName, String worldName, boolean ranked, String arenaType) {
            this.p1 = p1;
            this.p2 = p2;
            this.mode = mode;
            this.templateName = templateName;
            this.worldName = worldName;
            this.ranked = ranked;
            this.arenaType = arenaType != null ? arenaType : "NORMAL";
            this.potsThrown.put(p1, 0);
            this.potsThrown.put(p2, 0);
        }

        public String getMode() { return mode; }
        public String getArenaName() { return templateName; }
        public long getStartTime() { return startTime; }
    }

    public void prepareMatch(UUID u1, UUID u2, String mode, String worldName, String templateName, boolean ranked, int rounds) {
        MapManager.ArenaTemplate tpl = plugin.getMapManager().getTemplate(templateName);
        String arenaType = (tpl != null) ? tpl.arenaType : "NORMAL";
        DuelMatch match = new DuelMatch(u1, u2, mode, templateName, worldName, ranked, arenaType);
        
        pendingMatches.put(u1, match);
        pendingMatches.put(u2, match);
        
        // Timeout if players don't join in 30s
        plugin.getServer().getAsyncScheduler().runDelayed(plugin, task -> {
            if (pendingMatches.remove(u1) != null | pendingMatches.remove(u2) != null) {
                // Rescue any connected players first!
                for (UUID u : new UUID[]{u1, u2}) {
                    Player p = Bukkit.getPlayer(u);
                    if (p != null && p.isOnline()) {
                        p.sendMessage(Component.text("Match timed out! Opponent failed to connect.", NamedTextColor.RED));
                        plugin.getProxyManager().sendToServer(p, "lobby-1");
                    }
                }
                
                plugin.getServer().getRegionScheduler().run(plugin, 
                    org.bukkit.Bukkit.getWorlds().get(0).getSpawnLocation(), r -> {
                        plugin.getMapManager().unloadArena(worldName);
                    }
                );
                plugin.getLogger().info("Match " + worldName + " timed out waiting for players.");
            }
        }, 30, TimeUnit.SECONDS);
    }

    public void handleJoin(Player player) {
        DuelMatch match = pendingMatches.get(player.getUniqueId());
        if (match == null) return;
        
        Player p1 = Bukkit.getPlayer(match.p1);
        Player p2 = Bukkit.getPlayer(match.p2);
        
        if (p1 != null && p2 != null) {
            pendingMatches.remove(match.p1);
            pendingMatches.remove(match.p2);
            startMatch(p1, p2, match.mode, match.worldName, match.templateName, match.ranked);
        } else {
            player.sendMessage(Component.text("Waiting for opponent to connect...", NamedTextColor.YELLOW));
        }
    }

    public void startMatch(Player p1, Player p2, String mode, String worldName, String templateName, boolean ranked) {
        // BUG-14: resolve arenaType once at creation
        MapManager.ArenaTemplate tpl = plugin.getMapManager().getTemplate(templateName);
        String arenaType = (tpl != null) ? tpl.arenaType : "NORMAL";
        DuelMatch match = new DuelMatch(p1.getUniqueId(), p2.getUniqueId(), mode, templateName, worldName, ranked, arenaType);
        activeMatches.put(p1.getUniqueId(), match);
        activeMatches.put(p2.getUniqueId(), match);

        // Fetch Metadata
        MapManager.ArenaTemplate template = plugin.getMapManager().getTemplate(templateName);
        org.bukkit.World world = org.bukkit.Bukkit.getWorld(worldName);

        if (template != null && world != null) {
            p1.teleport(replaceWorld(template.spawn1, world));
            p2.teleport(replaceWorld(template.spawn2, world));
        }

        // Apply Kits
        plugin.getKitManager().applyKit(p1, mode);
        plugin.getKitManager().applyKit(p2, mode);

        // Security: Remove build mode if active
        p1.removeMetadata("build_mode", plugin);
        p2.removeMetadata("build_mode", plugin);

        // Freeze and start countdown
        frozenPlayers.add(p1.getUniqueId());
        frozenPlayers.add(p2.getUniqueId());

        // Fetch Match Intros
        net.bharatmc.pvp.ranking.PlayerProfile p1Profile = plugin.getRankingManager().getProfile(p1.getUniqueId());
        net.bharatmc.pvp.ranking.PlayerProfile p2Profile = plugin.getRankingManager().getProfile(p2.getUniqueId());
        final String p1Intro = (p1Profile != null && p1Profile.getCosmetic("MATCH_INTRO") != null) ? p1Profile.getCosmetic("MATCH_INTRO") : "DEFAULT";
        final String p2Intro = (p2Profile != null && p2Profile.getCosmetic("MATCH_INTRO") != null) ? p2Profile.getCosmetic("MATCH_INTRO") : "DEFAULT";

        final Set<UUID> skipped = new HashSet<>();

        // 5 Second Cinematic Countdown
        new org.bukkit.scheduler.BukkitRunnable() {
            int tick = 0;
            final int maxTicks = 100; // 5 seconds * 20 ticks
            
            @Override
            public void run() {
                if (!p1.isOnline() || !p2.isOnline()) {
                    cancel();
                    handleForfeit(p1.isOnline() ? p1 : p2);
                    return;
                }

                MapManager.ArenaTemplate temp = plugin.getMapManager().getTemplate(match.templateName);
                
                if (tick == 0) {
                    if (p1Intro.equals("CAGE")) spawnCage(replaceWorld(temp.spawn1, world));
                    if (p2Intro.equals("CAGE")) spawnCage(replaceWorld(temp.spawn2, world));
                    
                    if (p1Intro.equals("SLOW_FALL")) {
                        skipped.add(p1.getUniqueId());
                        p1.addPotionEffect(new org.bukkit.potion.PotionEffect(org.bukkit.potion.PotionEffectType.SLOW_FALLING, maxTicks + 20, 1));
                        p1.teleport(replaceWorld(temp.spawn1, world).add(0, 15, 0));
                    }
                    if (p2Intro.equals("SLOW_FALL")) {
                        skipped.add(p2.getUniqueId());
                        p2.addPotionEffect(new org.bukkit.potion.PotionEffect(org.bukkit.potion.PotionEffectType.SLOW_FALLING, maxTicks + 20, 1));
                        p2.teleport(replaceWorld(temp.spawn2, world).add(0, 15, 0));
                    }
                }
                
                if (p1Intro.equals("HEARTBEAT") && tick % 10 == 0) {
                    p1.playSound(p1.getLocation(), org.bukkit.Sound.ENTITY_WARDEN_HEARTBEAT, 1.0f, 0.5f + ((float)tick / maxTicks));
                }
                if (p2Intro.equals("HEARTBEAT") && tick % 10 == 0) {
                    p2.playSound(p2.getLocation(), org.bukkit.Sound.ENTITY_WARDEN_HEARTBEAT, 1.0f, 0.5f + ((float)tick / maxTicks));
                }

                int second = (tick / 20) + 1;
                int tickInShot = tick % 20;
                double progress = (double) tickInShot / 20.0;

                // Check for skips
                if (p1.isSneaking()) skipped.add(p1.getUniqueId());
                if (p2.isSneaking()) skipped.add(p2.getUniqueId());

                boolean hasPaths = temp != null && temp.cinematicPaths.containsKey(second);
                
                // Handle Player 1
                if (skipped.contains(p1.getUniqueId())) {
                    if (p1.getGameMode() != org.bukkit.GameMode.SURVIVAL) p1.setGameMode(org.bukkit.GameMode.SURVIVAL);
                    if (!p1Intro.equals("SLOW_FALL")) p1.teleport(replaceWorld(temp.spawn1, p1.getWorld()));
                } else if (hasPaths) {
                    MapManager.ArenaTemplate.CameraPath path = temp.cinematicPaths.get(second);
                    if (path.start != null && path.end != null) {
                        if (p1.getGameMode() != org.bukkit.GameMode.SPECTATOR) p1.setGameMode(org.bukkit.GameMode.SPECTATOR);
                        p1.teleport(interpolate(path.start, path.end, progress, p1.getWorld()));
                    }
                    p1.sendActionBar(Component.text("§e[!] Sneak to skip cinematic", NamedTextColor.YELLOW));
                }

                // Handle Player 2
                if (skipped.contains(p2.getUniqueId())) {
                    if (p2.getGameMode() != org.bukkit.GameMode.SURVIVAL) p2.setGameMode(org.bukkit.GameMode.SURVIVAL);
                    if (!p2Intro.equals("SLOW_FALL")) p2.teleport(replaceWorld(temp.spawn2, p2.getWorld()));
                } else if (hasPaths) {
                    MapManager.ArenaTemplate.CameraPath path = temp.cinematicPaths.get(second);
                    if (path.start != null && path.end != null) {
                        if (p2.getGameMode() != org.bukkit.GameMode.SPECTATOR) p2.setGameMode(org.bukkit.GameMode.SPECTATOR);
                        p2.teleport(interpolate(path.start, path.end, progress, p1.getWorld()));
                    }
                    p2.sendActionBar(Component.text("§e[!] Sneak to skip cinematic", NamedTextColor.YELLOW));
                }

                if (tick % 20 == 0) {
                    // Show standard countdown number too
                    int displayTime = 5 - (tick / 20);
                    if (displayTime > 0) {
                         Component title = Component.text(displayTime, NamedTextColor.YELLOW, TextDecoration.BOLD);
                         p1.showTitle(net.kyori.adventure.title.Title.title(title, Component.empty()));
                         p2.showTitle(net.kyori.adventure.title.Title.title(title, Component.empty()));
                         
                         net.bharatmc.pvp.utils.AnimationUtils.playCountdownTick(p1, 5 - displayTime);
                         net.bharatmc.pvp.utils.AnimationUtils.playCountdownTick(p2, 5 - displayTime);
                    }
                }

                tick++;
                if (tick >= maxTicks) {
                    cancel();
                    
                    if (p1Intro.equals("CAGE")) removeCage(replaceWorld(temp.spawn1, world));
                    if (p2Intro.equals("CAGE")) removeCage(replaceWorld(temp.spawn2, world));
                    if (p1Intro.equals("LIGHTNING")) world.strikeLightningEffect(replaceWorld(temp.spawn1, world));
                    if (p2Intro.equals("LIGHTNING")) world.strikeLightningEffect(replaceWorld(temp.spawn2, world));

                    // Match starts
                    plugin.getServer().getRegionScheduler().run(plugin, temp.spawn1, t -> {
                        p1.setGameMode(org.bukkit.GameMode.SURVIVAL);
                        p2.setGameMode(org.bukkit.GameMode.SURVIVAL);
                        p1.teleport(replaceWorld(temp.spawn1, p1.getWorld()));
                        p2.teleport(replaceWorld(temp.spawn2, p2.getWorld()));
                        
                        frozenPlayers.remove(p1.getUniqueId());
                        frozenPlayers.remove(p2.getUniqueId());
                        match.startTime = System.currentTimeMillis();

                        Component title = Component.text("FIGHT!", NamedTextColor.GREEN, TextDecoration.BOLD);
                        
                        // Construct the subtitle: Player 1 (ELO) vs Player 2 (ELO)
                        net.bharatmc.pvp.ranking.PlayerProfile p1Profile = plugin.getRankingManager().getProfile(p1.getUniqueId());
                        net.bharatmc.pvp.ranking.PlayerProfile p2Profile = plugin.getRankingManager().getProfile(p2.getUniqueId());
                        
                        String p1Info = p1.getName();
                        String p2Info = p2.getName();
                        
                        if (match.ranked && p1Profile != null && p2Profile != null) {
                            p1Info += " (" + p1Profile.getStats(match.mode).elo + " ELO)";
                            p2Info += " (" + p2Profile.getStats(match.mode).elo + " ELO)";
                        }
                        
                        Component subtitle = Component.text(p1Info, NamedTextColor.AQUA)
                                .append(Component.text(" vs ", NamedTextColor.GRAY, TextDecoration.BOLD))
                                .append(Component.text(p2Info, NamedTextColor.RED));

                        net.kyori.adventure.title.Title.Times times = net.kyori.adventure.title.Title.Times.times(
                                java.time.Duration.ofMillis(200),
                                java.time.Duration.ofSeconds(3),
                                java.time.Duration.ofMillis(500)
                        );
                        
                        net.kyori.adventure.title.Title vsTitle = net.kyori.adventure.title.Title.title(title, subtitle, times);
                        p1.showTitle(vsTitle);
                        p2.showTitle(vsTitle);
                        
                        plugin.getRankingManager().playSound(p1, Sound.ENTITY_ENDER_DRAGON_GROWL, 0.4f);
                        plugin.getRankingManager().playSound(p2, Sound.ENTITY_ENDER_DRAGON_GROWL, 0.4f);

                        // --- AUTO POTS LOGIC ---
                        net.bharatmc.pvp.database.DatabaseManager.ServerKitData kitData = plugin.getKitManager().getKitData(match.mode);
                        if (kitData != null && kitData.autoPots()) {
                            for (Player p : new Player[]{p1, p2}) {
                                p.addPotionEffect(new org.bukkit.potion.PotionEffect(org.bukkit.potion.PotionEffectType.STRENGTH, 20 * 60 * 3, 1)); // 3 mins Str 2
                                p.addPotionEffect(new org.bukkit.potion.PotionEffect(org.bukkit.potion.PotionEffectType.SPEED, 20 * 60 * 3, 1));    // 3 mins Speed 2
                                p.setHealth(Math.min(p.getMaxHealth(), p.getHealth() + 4)); // Instant Heal 2 equivalent (+2 hearts)
                                
                                // Splash Visuals
                                p.getWorld().spawnParticle(org.bukkit.Particle.ENTITY_EFFECT, p.getLocation().add(0, 1, 0), 25, 0.5, 0.5, 0.5, 0.1);
                                p.getWorld().playSound(p.getLocation(), Sound.ENTITY_SPLASH_POTION_BREAK, 1.0f, 1.0f);
                            }
                        }
                    });
                }
            }
        }.runTaskTimer(plugin, 0L, 1L);
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onMove(PlayerMoveEvent e) {
        if (frozenPlayers.contains(e.getPlayer().getUniqueId()) && e.getPlayer().getGameMode() != org.bukkit.GameMode.SPECTATOR) {
            Location from = e.getFrom();
            Location to = e.getTo();
            if (from.getX() != to.getX() || from.getZ() != to.getZ()) {
                e.setTo(from.setDirection(to.getDirection()));
            }
        }
    }

    @EventHandler
    public void onDamage(EntityDamageByEntityEvent e) {
        if (!(e.getDamager() instanceof Player attacker) || !(e.getEntity() instanceof Player victim)) return;

        DuelMatch match = activeMatches.get(attacker.getUniqueId());
        if (match == null) return;

        // Stat Tracking
        if (attacker.getUniqueId().equals(match.p1)) {
            match.p1Hits++;
            match.p1Combo++;
            match.p2Combo = 0;
            match.p1DamageDealt += e.getFinalDamage();
            if (match.p1Combo > match.p1MaxCombo) match.p1MaxCombo = match.p1Combo;
        } else {
            match.p2Hits++;
            match.p2Combo++;
            match.p1Combo = 0;
            match.p2DamageDealt += e.getFinalDamage();
            if (match.p2Combo > match.p2MaxCombo) match.p2MaxCombo = match.p2Combo;
        }

        // --- Combo Counter Animation & Sensory Dopamine ---
        int combo = attacker.getUniqueId().equals(match.p1) ? match.p1Combo : match.p2Combo;
        
        // Base hit sound (ding)
        float pitch = 1.0f;
        org.bukkit.Sound hitSound = org.bukkit.Sound.ENTITY_EXPERIENCE_ORB_PICKUP;
        
        if (combo >= 15) {
            hitSound = org.bukkit.Sound.ENTITY_LIGHTNING_BOLT_THUNDER;
            pitch = 1.5f;
        } else if (combo >= 10) {
            hitSound = org.bukkit.Sound.ENTITY_WITHER_SHOOT;
            pitch = 1.2f;
        } else if (combo >= 5) {
            hitSound = org.bukkit.Sound.ENTITY_ARROW_HIT_PLAYER;
            pitch = 0.8f;
        } else if (combo >= 3) {
            pitch = 2.0f;
        }
        
        attacker.playSound(attacker.getLocation(), hitSound, 0.5f, pitch);

        if (combo >= 2) {
            String color = combo < 5 ? "<yellow>" : combo < 10 ? "<gold>" : "<red>";
            attacker.sendActionBar(net.kyori.adventure.text.minimessage.MiniMessage.miniMessage()
                    .deserialize(color + "<bold>" + combo + " HIT COMBO!"));
        }
    }

    public void endMatch(Player winner, Player loser) {
        DuelMatch match = getMatch(winner);
        if (match == null) return;
        
        synchronized (match) {
            if (match.isEnding) return;
            match.isEnding = true;
        }

        if (match.startTime == 0) {
            // Match hasn't started yet! They quit during cinematic!
            // Delegate to forfeit logic securely
            handleForfeit(winner.isOnline() ? winner : loser);
            return;
        }

        activeMatches.remove(match.p1);
        activeMatches.remove(match.p2);

        // Eject any spectators watching this match
        plugin.getSpectateManager().cleanupMatchSpectators(winner, loser);

        // Clear all projectiles to prevent "Pearl Revenge" glitch
        winner.getWorld().getEntitiesByClass(org.bukkit.entity.Projectile.class).forEach(p -> {
            if (p.getShooter() instanceof Player shooter && (shooter.equals(winner) || shooter.equals(loser))) {
                p.remove();
            }
        });

        // BUG-07: only store metadata, do NOT create a pending request (would auto-accept)
        plugin.getRematchManager().storeMatchResult(winner, loser, match.mode, match.ranked);

        // Capture Snapshots — BUG-04: winner snapshot captured here (post-fight state is fine)
        // Loser snapshot is now captured in CombatListener BEFORE inventory is cleared
        snapshots.put(winner.getUniqueId(), new InventorySnapshot(winner.getUniqueId(), winner.getName(), winner.getInventory().getContents(), winner.getInventory().getArmorContents(), winner.getHealth(), winner.getFoodLevel(), winner.getActivePotionEffects()));
        
        // Clean up snapshots after 5 minutes
        plugin.getServer().getAsyncScheduler().runDelayed(plugin, task -> {
            snapshots.remove(winner.getUniqueId());
            snapshots.remove(loser.getUniqueId());
        }, 5, TimeUnit.MINUTES);

        // Play Cosmetics (Kill Effect & Message)
        plugin.getCosmeticManager().announceKill(winner, loser);
        plugin.getCosmeticManager().playKillEffect(winner, loser.getLocation());

        // Perform Elo Math if ranked
        net.bharatmc.pvp.ranking.PlayerProfile wProfile = plugin.getRankingManager().getProfile(winner.getUniqueId());
        net.bharatmc.pvp.ranking.PlayerProfile lProfile = plugin.getRankingManager().getProfile(loser.getUniqueId());

        // Calculate Performance Multiplier synchronously before jumping into the async thread
        double wDamageDealt = winner.getUniqueId().equals(match.p1) ? match.p1DamageDealt : match.p2DamageDealt;
        double lDamageDealt = loser.getUniqueId().equals(match.p1) ? match.p1DamageDealt : match.p2DamageDealt;
        
        double pMult = 1.0;
        String pMsg = null;
        if (lDamageDealt <= 0.0) {
            pMult = 1.5;
            pMsg = "§d§lFLAWLESS! §7(+50% ELO Impact)";
        } else if (lDamageDealt <= wDamageDealt / 2.0) {
            pMult = 1.2;
            pMsg = "§a§lDECISIVE! §7(+20% ELO Impact)";
        } else if (Math.abs(wDamageDealt - lDamageDealt) <= Math.max(4.0, wDamageDealt * 0.1)) { 
            // Nail biter if the damage difference is extremely close (within 4 damage or 10% of total)
            pMult = 0.8;
            pMsg = "§e§lNAIL-BITER! §7(-20% ELO Impact)";
        }

        final double perfMult = pMult;
        final String perfMsg = pMsg;

        if (wProfile != null && lProfile != null) {
            plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
                int eloChangeW = 0;

                if (match.ranked) {
                    net.bharatmc.pvp.ranking.PlayerProfile.ModeStats wStats = wProfile.getStats(match.mode);
                    net.bharatmc.pvp.ranking.PlayerProfile.ModeStats lStats = lProfile.getStats(match.mode);

                    int kWinner = wStats.matches < 10 ? 100 : (wStats.elo < 1050 ? 40 : (wStats.elo < 1400 ? 32 : (wStats.elo < 2000 ? 24 : 16)));
                    int kLoser = lStats.matches < 10 ? 100 : (lStats.elo < 1050 ? 40 : (lStats.elo < 1400 ? 32 : (lStats.elo < 2000 ? 24 : 16)));

                    double expW = 1.0 / (1.0 + Math.pow(10, (lStats.elo - wStats.elo) / 400.0));
                    double expL = 1.0 / (1.0 + Math.pow(10, (wStats.elo - lStats.elo) / 400.0));

                    eloChangeW = (int) ((kWinner * (1.0 - expW)) * perfMult);
                    int eloChangeL = (int) ((kLoser * (0.0 - expL)) * perfMult);
                    
                    // --- BOOST MATCHES LOGIC ---
                    if (wStats.matches < 10) {
                        eloChangeW = Math.max(50, Math.min(100, eloChangeW * 2)); // Massive gain for win (+50 to +100)
                    }
                    if (lStats.matches < 10) {
                        eloChangeL = Math.max(-5, eloChangeL); // Almost no loss (-5 max)
                    }
                    // ---------------------------
                    
                    if (perfMsg != null) {
                        winner.sendMessage(net.kyori.adventure.text.Component.text(perfMsg));
                        loser.sendMessage(net.kyori.adventure.text.Component.text(perfMsg));
                    }

                    int oldTierW = wStats.tier;
                    wStats.elo += eloChangeW;
                    lStats.elo = Math.max(800, lStats.elo + eloChangeL); // Ensure ELO never drops below absolute minimum
                    wStats.tier = net.bharatmc.pvp.ranking.PlayerProfile.computeTier(wStats.elo);
                    lStats.tier = net.bharatmc.pvp.ranking.PlayerProfile.computeTier(lStats.elo);
                    
                    wStats.matches++;
                    wStats.wins++;
                    wStats.kills++;
                    lStats.matches++;
                    lStats.deaths++;
                    
                    // Update global stats
                    net.bharatmc.pvp.ranking.PlayerProfile.ModeStats globalW = wProfile.getStats("global");
                    net.bharatmc.pvp.ranking.PlayerProfile.ModeStats globalL = lProfile.getStats("global");
                    
                    globalW.matches++;
                    globalW.wins++;
                    globalW.kills++;
                    globalL.matches++;
                    globalL.deaths++;
                    
                    // We sum all individual mode elos into the global elo
                    int wGlobalElo = 0, lGlobalElo = 0;
                    for (Map.Entry<String, net.bharatmc.pvp.ranking.PlayerProfile.ModeStats> entry : wProfile.getModeStatsMap().entrySet()) {
                        if (!entry.getKey().startsWith("unranked_") && !entry.getKey().equals("global")) wGlobalElo += entry.getValue().elo;
                    }
                    for (Map.Entry<String, net.bharatmc.pvp.ranking.PlayerProfile.ModeStats> entry : lProfile.getModeStatsMap().entrySet()) {
                        if (!entry.getKey().startsWith("unranked_") && !entry.getKey().equals("global")) lGlobalElo += entry.getValue().elo;
                    }
                    int oldGlobalTierW = globalW.tier;
                    globalW.elo = wGlobalElo;
                    
                    int validModesW = (int) wProfile.getModeStatsMap().keySet().stream().filter(k -> !k.startsWith("unranked_") && !k.equals("global")).count();
                    int validModesL = (int) lProfile.getModeStatsMap().keySet().stream().filter(k -> !k.startsWith("unranked_") && !k.equals("global")).count();
                    
                    globalW.tier = net.bharatmc.pvp.ranking.PlayerProfile.computeTier(wGlobalElo / Math.max(1, validModesW)); // Average ELO for global tier
                    globalL.elo = lGlobalElo;
                    globalL.tier = net.bharatmc.pvp.ranking.PlayerProfile.computeTier(lGlobalElo / Math.max(1, validModesL));

                    // Broadcast globally
                    net.bharatmc.pvp.redis.packets.MatchResultPacket packet = new net.bharatmc.pvp.redis.packets.MatchResultPacket(
                            winner.getUniqueId(), loser.getUniqueId(), match.mode, true, wStats.elo, lStats.elo
                    );
                    plugin.getRedisManager().publish(net.bharatmc.pvp.redis.RedisManager.CH_GLOBAL_ALERTS, packet.toJson());

                    // Broadcast tier up globally if it happened for the winner
                    if (globalW.tier < oldGlobalTierW && globalW.tier > 0) {
                        com.google.gson.JsonObject tierUp = new com.google.gson.JsonObject();
                        tierUp.addProperty("packet_id", "TIER_UP");
                        tierUp.addProperty("uuid", winner.getUniqueId().toString());
                        tierUp.addProperty("name", winner.getName());
                        tierUp.addProperty("new_tier", globalW.tier);
                        plugin.getRedisManager().publish(net.bharatmc.pvp.redis.RedisManager.CH_GLOBAL_ALERTS, tierUp);
                    }
                } else {
                    // --- UNRANKED MATCH LOGIC ---
                    wProfile.incrementUnrankedMatches();
                    lProfile.incrementUnrankedMatches();

                    net.bharatmc.pvp.ranking.PlayerProfile.ModeStats uGlobalW = wProfile.getStats("unranked_global");
                    net.bharatmc.pvp.ranking.PlayerProfile.ModeStats uKitW = wProfile.getStats("unranked_" + match.mode);
                    
                    uGlobalW.matches++;
                    uGlobalW.wins++;
                    uGlobalW.kills++;
                    
                    uKitW.matches++;
                    uKitW.wins++;
                    uKitW.kills++;
                    
                    net.bharatmc.pvp.ranking.PlayerProfile.ModeStats uGlobalL = lProfile.getStats("unranked_global");
                    net.bharatmc.pvp.ranking.PlayerProfile.ModeStats uKitL = lProfile.getStats("unranked_" + match.mode);
                    
                    uGlobalL.matches++;
                    uGlobalL.deaths++;
                    
                    uKitL.matches++;
                    uKitL.deaths++;
                }

                plugin.getRankingManager().saveProfile(winner.getUniqueId());
                plugin.getRankingManager().saveProfile(loser.getUniqueId());

                // Save to persistent Match History for BOTH ranked and unranked
                int duration = (int) ((System.currentTimeMillis() - match.startTime) / 1000);
                plugin.getDatabaseManager().saveMatchHistory(
                        winner.getUniqueId(), 
                        loser.getUniqueId(), 
                        match.mode, 
                        match.templateName, 
                        match.ranked ? eloChangeW : 0, 
                        duration
                );
                    // --- PLAY AGAIN LOOP: Store match info in Redis for 60s ---
                    plugin.getRedisManager().syncConnection().async().setex("pvp:playagain:" + winner.getName(), 60, match.mode + ":" + match.ranked);
                    plugin.getRedisManager().syncConnection().async().setex("pvp:playagain:" + loser.getName(), 60, match.mode + ":" + match.ranked);
            });
        }

        // Summary titles & messages
        winner.showTitle(net.kyori.adventure.title.Title.title(Component.text("VICTORY", NamedTextColor.GOLD, TextDecoration.BOLD), Component.text("Winner!", NamedTextColor.GRAY)));
        loser.showTitle(net.kyori.adventure.title.Title.title(Component.text("DEFEAT", NamedTextColor.RED, TextDecoration.BOLD), Component.text("Loser!", NamedTextColor.GRAY)));

        net.bharatmc.pvp.utils.AnimationUtils.playVictoryAnimation(winner);
        net.bharatmc.pvp.utils.AnimationUtils.playDefeatAnimation(loser);
        
        winner.sendMessage(Component.text("--------------------------------", NamedTextColor.GRAY));
        winner.sendMessage(Component.text("Match Summary:", NamedTextColor.YELLOW, TextDecoration.BOLD));
        winner.sendMessage(Component.text(" Combo: ", NamedTextColor.GRAY).append(Component.text((winner.getUniqueId().equals(match.p1) ? match.p1MaxCombo : match.p2MaxCombo) + "x", NamedTextColor.AQUA)));
        winner.sendMessage(Component.text(" Total Hits: ", NamedTextColor.GRAY).append(Component.text(winner.getUniqueId().equals(match.p1) ? match.p1Hits : match.p2Hits, NamedTextColor.AQUA)));
        
        // Add clickable inventory links
        Component winnerInv = Component.text("[Winner Inventory]", NamedTextColor.GREEN)
                .hoverEvent(net.kyori.adventure.text.event.HoverEvent.showText(Component.text("Click to view " + winner.getName() + "'s inventory")))
                .clickEvent(net.kyori.adventure.text.event.ClickEvent.runCommand("/viewinv " + winner.getUniqueId()));
        
        Component loserInv = Component.text("[Loser Inventory]", NamedTextColor.RED)
                .hoverEvent(net.kyori.adventure.text.event.HoverEvent.showText(Component.text("Click to view " + loser.getName() + "'s inventory")))
                .clickEvent(net.kyori.adventure.text.event.ClickEvent.runCommand("/viewinv " + loser.getUniqueId()));
        
        winner.sendMessage(Component.text(" Inventories: ", NamedTextColor.GRAY)
                .append(winnerInv)
                .append(Component.text(" | ", NamedTextColor.DARK_GRAY))
                .append(loserInv));
        
        // --- Rematch System ---
        Component rematchMsg = Component.text("   [Click to request REMATCH]", NamedTextColor.AQUA, TextDecoration.BOLD)
                .hoverEvent(net.kyori.adventure.text.event.HoverEvent.showText(Component.text("Challenge " + loser.getName() + " again!")))
                .clickEvent(net.kyori.adventure.text.event.ClickEvent.runCommand("/rematch " + loser.getUniqueId()));
        
        winner.sendMessage(rematchMsg);
        
        Component rematchMsgLoser = Component.text("   [Click to request REMATCH]", NamedTextColor.AQUA, TextDecoration.BOLD)
                .hoverEvent(net.kyori.adventure.text.event.HoverEvent.showText(Component.text("Challenge " + winner.getName() + " again!")))
                .clickEvent(net.kyori.adventure.text.event.ClickEvent.runCommand("/rematch " + winner.getUniqueId()));
        
        loser.sendMessage(rematchMsgLoser);
        // ----------------------
        
        winner.sendMessage(Component.text("--------------------------------", NamedTextColor.GRAY));
        loser.sendMessage(Component.text("--------------------------------", NamedTextColor.GRAY));

        // Delay teleportation back to lobby
        plugin.getServer().getRegionScheduler().runDelayed(plugin, winner.getLocation(), task -> {
            if (winner.isOnline()) {
                winner.getInventory().clear();
                plugin.getProxyManager().sendToServer(winner, "lobby-1");
            }
            if (loser.isOnline()) {
                loser.getInventory().clear();
                plugin.getProxyManager().sendToServer(loser, "lobby-1");
            }

            // BUG-05: unload world with extra buffer AFTER proxy transfer to prevent void kick
            plugin.getServer().getAsyncScheduler().runDelayed(plugin, t -> {
                plugin.getServer().getRegionScheduler().run(plugin,
                    org.bukkit.Bukkit.getWorlds().get(0).getSpawnLocation(), r ->
                        plugin.getMapManager().unloadArena(match.worldName)
                );
            }, 5, TimeUnit.SECONDS);
        }, 100L); // 5 seconds
    }

    private void handleForfeit(Player survivor) {
        DuelMatch match = activeMatches.get(survivor.getUniqueId());
        if (match == null) return;
        // BUG-02: remove BOTH players to prevent memory leak and wrong match count
        activeMatches.remove(match.p1);
        activeMatches.remove(match.p2);
        
        if (survivor.isOnline()) {
            survivor.sendMessage(Component.text("Opponent disconnected. You win by forfeit!", NamedTextColor.GREEN));
            survivor.getInventory().clear();
            plugin.getProxyManager().sendToServer(survivor, "lobby-1");
        }
        // BUG-05: buffer before unload
        plugin.getServer().getAsyncScheduler().runDelayed(plugin, t -> {
            plugin.getServer().getRegionScheduler().run(plugin,
                org.bukkit.Bukkit.getWorlds().get(0).getSpawnLocation(), r ->
                    plugin.getMapManager().unloadArena(match.worldName)
            );
        }, 5, TimeUnit.SECONDS);
    }

    public DuelMatch getMatch(Player player) {
        return activeMatches.get(player.getUniqueId());
    }

    public int getActiveMatchCount() {
        return activeMatches.size() / 2;
    }

    public Collection<DuelMatch> getActiveMatches() {
        return activeMatches.values();
    }

    private Location replaceWorld(Location loc, org.bukkit.World world) {
        if (loc == null) return world.getSpawnLocation();
        return new Location(world, loc.getX(), loc.getY(), loc.getZ(), loc.getYaw(), loc.getPitch());
    }

    private Location interpolate(Location start, Location end, double progress, org.bukkit.World world) {
        double x = start.getX() + (end.getX() - start.getX()) * progress;
        double y = start.getY() + (end.getY() - start.getY()) * progress;
        double z = start.getZ() + (end.getZ() - start.getZ()) * progress;
        
        float yaw = (float) (start.getYaw() + (end.getYaw() - start.getYaw()) * progress);
        float pitch = (float) (start.getPitch() + (end.getPitch() - start.getPitch()) * progress);
        
        return new Location(world, x, y, z, yaw, pitch);
    }

    public InventorySnapshot getSnapshot(UUID uuid) {
        return snapshots.get(uuid);
    }

    /** BUG-04: Called externally (CombatListener) BEFORE inventory is cleared so snapshot is accurate. */
    public void captureSnapshot(Player player) {
        snapshots.put(player.getUniqueId(), new InventorySnapshot(
            player.getUniqueId(), player.getName(),
            player.getInventory().getContents(),
            player.getInventory().getArmorContents(),
            player.getHealth(), player.getFoodLevel(),
            player.getActivePotionEffects()
        ));
    }

    private void spawnCage(org.bukkit.Location loc) {
        org.bukkit.World w = loc.getWorld();
        if (w == null) return;
        int bx = loc.getBlockX();
        int by = loc.getBlockY();
        int bz = loc.getBlockZ();
        
        for (int x = -1; x <= 1; x++) {
            for (int y = 0; y <= 3; y++) {
                for (int z = -1; z <= 1; z++) {
                    if (x == 0 && z == 0 && y != 3) continue; // Inside the cage
                    org.bukkit.block.Block b = w.getBlockAt(bx + x, by + y, bz + z);
                    if (b.getType() == org.bukkit.Material.AIR) {
                        b.setType(org.bukkit.Material.IRON_BARS);
                    }
                }
            }
        }
    }

    private void removeCage(org.bukkit.Location loc) {
        org.bukkit.World w = loc.getWorld();
        if (w == null) return;
        int bx = loc.getBlockX();
        int by = loc.getBlockY();
        int bz = loc.getBlockZ();
        
        w.playSound(loc, org.bukkit.Sound.BLOCK_GLASS_BREAK, 1.0f, 0.5f);
        w.spawnParticle(org.bukkit.Particle.BLOCK, loc.clone().add(0, 1, 0), 100, 1.5, 1.5, 1.5, org.bukkit.Material.IRON_BARS.createBlockData());
        
        for (int x = -1; x <= 1; x++) {
            for (int y = 0; y <= 3; y++) {
                for (int z = -1; z <= 1; z++) {
                    if (x == 0 && z == 0 && y != 3) continue;
                    org.bukkit.block.Block b = w.getBlockAt(bx + x, by + y, bz + z);
                    if (b.getType() == org.bukkit.Material.IRON_BARS) {
                        b.setType(org.bukkit.Material.AIR);
                    }
                }
            }
        }
    }
}
