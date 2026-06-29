package net.bharatmc.ayush.bharatrtp.utils;

import net.bharatmc.ayush.bharatrtp.BharatRTP;
import net.bharatmc.ayush.bharatrtp.managers.Zone;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

public class LocationUtil {

    public static CompletableFuture<Location> findSafeLocation(BharatRTP plugin, World world, Zone zone, int maxAttempts) {
        return findSafeLocation(plugin, world, zone, zone.minRadius(), zone.maxRadius(), maxAttempts);
    }

    public static CompletableFuture<Location> findSafeLocation(BharatRTP plugin, World world, Zone zone, int minRadius, int maxRadius, int maxAttempts) {
        CompletableFuture<Location> result = new CompletableFuture<>();
        
        // 1. First, try to find a safe location in already loaded chunks (instant, 0 lag, 0 delay)
        Location loadedLoc = findInLoadedChunks(world, zone, minRadius, maxRadius, maxAttempts);
        if (loadedLoc != null) {
            result.complete(loadedLoc);
            return result;
        }

        // 2. If no loaded chunks have a safe location, search in parallel batches of 5 off the main thread
        searchInBatches(world, zone, minRadius, maxRadius, maxAttempts, 0, result);
        return result;
    }

    private static Location findInLoadedChunks(World world, Zone zone, int minRadius, int maxRadius, int maxAttempts) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        boolean isNether = world.getEnvironment() == World.Environment.NETHER;

        for (int i = 0; i < maxAttempts; i++) {
            double angle = random.nextDouble() * 2 * Math.PI;
            int diff = maxRadius - minRadius;
            int radius = minRadius + (diff > 0 ? random.nextInt(diff + 1) : 0);
            int x = zone.centerX() + (int) (radius * Math.cos(angle));
            int z = zone.centerZ() + (int) (radius * Math.sin(angle));

            if (zone.isBlacklisted(x, z)) continue;

            int chunkX = x >> 4;
            int chunkZ = z >> 4;

            if (!world.isChunkLoaded(chunkX, chunkZ)) continue;

            Chunk chunk = world.getChunkAt(chunkX, chunkZ);
            if (chunk == null) continue;

            Location loc = checkSafety(world, chunk, zone, x, z, isNether);
            if (loc != null) {
                return loc;
            }
        }
        return null;
    }

    private static void searchInBatches(World world, Zone zone, int minRadius, int maxRadius, int maxAttempts, int currentAttempt, CompletableFuture<Location> result) {
        if (currentAttempt >= maxAttempts || result.isDone()) {
            if (!result.isDone()) result.complete(null);
            return;
        }

        int batchSize = 5;
        AtomicInteger remaining = new AtomicInteger(batchSize);
        List<CompletableFuture<Void>> batchFutures = new ArrayList<>();

        for (int i = 0; i < batchSize; i++) {
            if (result.isDone()) break;

            ThreadLocalRandom random = ThreadLocalRandom.current();
            boolean isNether = world.getEnvironment() == World.Environment.NETHER;

            double angle = random.nextDouble() * 2 * Math.PI;
            int diff = maxRadius - minRadius;
            int radius = minRadius + (diff > 0 ? random.nextInt(diff + 1) : 0);
            int x = zone.centerX() + (int) (radius * Math.cos(angle));
            int z = zone.centerZ() + (int) (radius * Math.sin(angle));

            if (zone.isBlacklisted(x, z)) {
                if (remaining.decrementAndGet() == 0) {
                    searchInBatches(world, zone, minRadius, maxRadius, maxAttempts, currentAttempt + batchSize, result);
                }
                continue;
            }

            CompletableFuture<Void> chunkFuture = world.getChunkAtAsync(x >> 4, z >> 4, true).thenAcceptAsync(chunk -> {
                if (result.isDone()) return;

                if (chunk != null) {
                    Location loc = checkSafety(world, chunk, zone, x, z, isNether);
                    if (loc != null) {
                        result.complete(loc);
                        return;
                    }
                }

                if (remaining.decrementAndGet() == 0) {
                    searchInBatches(world, zone, minRadius, maxRadius, maxAttempts, currentAttempt + batchSize, result);
                }
            }).exceptionally(ex -> {
                if (remaining.decrementAndGet() == 0) {
                    searchInBatches(world, zone, minRadius, maxRadius, maxAttempts, currentAttempt + batchSize, result);
                }
                return null;
            });

            batchFutures.add(chunkFuture);
        }
    }

    private static Location checkSafety(World world, Chunk chunk, Zone zone, int x, int z, boolean isNether) {
        try {
            int localX = x & 15;
            int localZ = z & 15;
            int y;

            if (isNether) {
                y = getNetherY(chunk, zone, localX, localZ);
                if (y == -1) return null;
            } else {
                y = world.getMaxHeight() - 1;
                int minHeight = world.getMinHeight();
                while (y > minHeight && !chunk.getBlock(localX, y, localZ).getType().isSolid()) {
                    y--;
                }
            }

            Block block = chunk.getBlock(localX, y, localZ);
            if (!block.getType().isSolid()) return null;

            Block above = chunk.getBlock(localX, y + 1, localZ);
            Block above2 = chunk.getBlock(localX, y + 2, localZ);
            String blockName = block.getType().name();
            String biomeName = block.getBiome().name();
            String aboveName = above.getType().name();
            String above2Name = above2.getType().name();

            boolean aboveDangerous = (zone.isDangerousBlock(aboveName) && !aboveName.contains("AIR")) || above.getType().isSolid();
            boolean above2Dangerous = (zone.isDangerousBlock(above2Name) && !above2Name.contains("AIR")) || above2.getType().isSolid();

            if (zone.isDangerousBlock(blockName) || zone.isAvoidBiome(biomeName) || aboveDangerous || above2Dangerous) {
                return null;
            }

            return new Location(world, x + 0.5, y + 1, z + 0.5);
        } catch (Exception e) {
            return null;
        }
    }

    private static int getNetherY(Chunk chunk, Zone zone, int localX, int localZ) {
        for (int y = 100; y > 30; y--) {
            Block block = chunk.getBlock(localX, y, localZ);
            Block above = chunk.getBlock(localX, y + 1, localZ);
            Block above2 = chunk.getBlock(localX, y + 2, localZ);

            String blockName = block.getType().name();
            String aboveName = above.getType().name();
            String above2Name = above2.getType().name();

            boolean aboveDangerous = (zone.isDangerousBlock(aboveName) && !aboveName.contains("AIR")) || above.getType().isSolid();
            boolean above2Dangerous = (zone.isDangerousBlock(above2Name) && !above2Name.contains("AIR")) || above2.getType().isSolid();

            if (block.getType().isSolid() && !aboveDangerous && !above2Dangerous
                && !zone.isDangerousBlock(blockName) && !blockName.equals("BEDROCK")) {
                return y;
            }
        }
        return -1;
    }
}
