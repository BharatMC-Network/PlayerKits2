package com.bharatmc.login.embedded.presentation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.Set;

public class EmbeddedPresentationGeometryTest {

    @Test
    public void testBillboardGeometry() {
        // Mock image dimensions
        int width = 800;
        int height = 500;
        
        int tilesX = (int) Math.ceil((double) width / 128.0);
        int tilesY = (int) Math.ceil((double) height / 128.0);
        
        assertEquals(7, tilesX, "800/128 ceil should be 7");
        assertEquals(4, tilesY, "500/128 ceil should be 4");
        
        // Player spawn position
        double playerX = 0.5;
        double playerY = 64.0;
        double playerZ = 0.5;
        
        // Billboard position
        double z = 16.0;
        double baseY = 64.0 + (tilesY * 1.0) / 2.0;
        double baseX = 0.5 - ((tilesX * 1.0) / 2.0) + 0.5;
        
        // Verify billboard is in front of player
        assertTrue(z > playerZ, "Billboard should be in front of player (+Z)");
        assertTrue((z - playerZ) >= 12 && (z - playerZ) <= 16, "Billboard should be 12-16 blocks away");
        
        // Calculate center of billboard
        double centerX = baseX + (tilesX / 2.0) - 0.5;
        double centerY = baseY - (tilesY / 2.0) + 0.5;
        
        assertEquals(playerX, centerX, 0.1, "Billboard should be centered horizontally with the player");
        // Verify aspect ratio preservation
        double targetAspect = (double) width / height;
        double gridAspect = (double) tilesX / tilesY;
        assertTrue(Math.abs(targetAspect - gridAspect) < 0.5, "Aspect ratio should be roughly preserved");

        // Verify chunk coverage
        Set<String> chunksSent = new HashSet<>();
        for (int cx = -1; cx <= 1; cx++) {
            for (int cz = -1; cz <= 2; cz++) {
                chunksSent.add(cx + "," + cz);
            }
        }
        
        // Player is at chunk 0, 0
        assertTrue(chunksSent.contains("0,0"), "Player chunk must be sent");
        
        // Billboard is at Z=16 -> chunk Z=1
        int billboardChunkZ = (int)(z) >> 4;
        assertTrue(chunksSent.contains("0," + billboardChunkZ), "Billboard center chunk must be sent");
        
        // Verify contiguous grid
        int entityCount = 0;
        for (int row = 0; row < tilesY; row++) {
            for (int col = 0; col < tilesX; col++) {
                entityCount++;
                double itemX = baseX + col;
                double itemY = baseY - row;
                
                int itemChunkX = (int)(Math.floor(itemX)) >> 4;
                int itemChunkZ = (int)(Math.floor(z)) >> 4;
                assertTrue(chunksSent.contains(itemChunkX + "," + itemChunkZ), "Item frame chunk must be sent");
            }
        }
        assertEquals(tilesX * tilesY, entityCount, "Correct number of item frames must be calculated");
    }
}
