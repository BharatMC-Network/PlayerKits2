"package net.bharatmc.ayush.bharatrtp.utils;

import net.bharatmc.ayush.bharatrtp.managers.Zone;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadLocalRandom;

public class LocationUtil {

    public static CompletableFuture<Location> findSafeLocation(World world, Zone zone, int maxAttempts) {
        return attemptFindLocation(world, zone, maxAttempts, 0);
    }

    private static CompletableFuture<Location> attemptFindLocation(World world, Zone zone, int maxAttempts, int currentAttempt) {
        if (currentAttempt >= maxAttempts) {
            return CompletableFuture.completedFuture(null);
        }

        ThreadLocalRandom random = ThreadLocalRandom.current();
        int radiusRange = zone.maxRadius() - zone.minRadius();
        
        int r = zone.minRadius() + random.nextInt(radiusRange + 1);
        double angle = random.nextDouble() * 2 * Math.PI;
        
        int x = (int) (zone.centerX() + r * Math.cos(angle));
        int z = (int) (zone.centerZ() + r * Math.sin(angle));

        // Load chunk asynchronously
        return world.getChunkAtAsync(x >> 4, z >> 4).thenCompose(chunk -> {
            int y = world.getHighestBlockYAt(x, z);
            
            // Adjust for Nether (highest block might be bedrock roof)
            if (world.getEnvironment() == World.Environment.NETHER) {
                y = getNetherY(world, x, z);
                if (y == -1) {
                    return attemptFindLocation(world, zone, maxAttempts, currentAttempt + 1);
                }
            }

            Block block = world.getBlockAt(x, y, z);
            Block above = world.getBlockAt(x, y + 1, z);
            Block above2 = world.getBlockAt(x, y + 2, z);

            String blockName = block.getType().name();
            String biomeName = block.getBiome().name();

            if (zone.isDangerousBlock(blockName) || zone.isAvoidBiome(
<truncated 948 bytes>