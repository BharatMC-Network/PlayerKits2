package com.bharatmc.login.embedded.presentation;

import com.bharatmc.login.BharatLogin;

import javax.imageio.ImageIO;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.logging.Level;

public class AuthPresentationManager {

    private final BharatLogin plugin;
    private final Path presentationDir;
    private final Path imagePath;
    private final Path instructionsPath;
    
    private boolean enabled;
    
    // Cached map tiles: tiles[y][x] contains exactly 16384 bytes (128x128)
    private byte[][][] mapTiles;
    private int tilesX;
    private int tilesY;

    public AuthPresentationManager(BharatLogin plugin) {
        this.plugin = plugin;
        this.presentationDir = plugin.getDataDirectory().resolve("auth-presentation");
        this.imagePath = this.presentationDir.resolve("image.png");
        this.instructionsPath = this.presentationDir.resolve("instructions.md");
    }

    public void initialize() {
        this.enabled = true;
        if (!enabled) {
            return;
        }

        try {
            if (!Files.exists(presentationDir)) {
                Files.createDirectories(presentationDir);
            }
            if (!Files.exists(instructionsPath)) {
                createInstructions();
            }
        } catch (IOException e) {
            plugin.getLogger().warn("[AuthPresentation] Failed to create directories or instructions.", e);
        }

        if (Files.exists(imagePath)) {
            loadAndProcessImage();
        } else {
            plugin.getLogger().warn("[AuthPresentation] Image not found at {}. Continuing with text-only auth.", imagePath);
            plugin.getLogger().warn("[AuthPresentation] Please read {} for setup instructions.", instructionsPath);
            this.mapTiles = null;
        }
    }

    private void createInstructions() throws IOException {
        String content = "# BharatMC Auth-Limbo Presentation\n\n" +
                "This folder controls the visual branding shown to players when they log in.\n\n" +
                "## How to use\n" +
                "1. Place your branding image here and name it `image.png`.\n" +
                "2. The image will be sliced into 128x128 map tiles and rendered in the auth-limbo.\n" +
                "3. Re-login to the server to see changes (hot reload may be supported depending on caching).\n\n" +
                "## Supported Format\n" +
                "- **Format**: PNG\n" +
                "- **Recommended Dimensions**: 512 x 256 (4 tiles wide, 2 tiles high).\n" +
                "- **Supported Dimensions**: Any reasonable multiple of 128 (e.g., 256x256, 512x256, 640x384).\n" +
                "- **Transparency**: Partially supported (mapped to closest Minecraft color, or transparent map color if available).\n" +
                "- **Animation**: Not supported (only static images).\n" +
                "- **Maximum Practical Size**: Avoid huge images (e.g., > 1024x1024), as they will spawn too many map items and cause client lag.\n\n" +
                "## How it works\n" +
                "The image is loaded, converted to the Minecraft color palette, and sliced into 128x128 byte arrays.\n" +
                "When a player enters auth-limbo, invisible item frames are spawned and positioned perfectly to display the image seamlessly.\n";
        Files.writeString(instructionsPath, content, StandardOpenOption.CREATE);
    }

    private void loadAndProcessImage() {
        try {
            BufferedImage image = ImageIO.read(imagePath.toFile());
            if (image == null) {
                plugin.getLogger().warn("[AuthPresentation] Failed to read image.png. It might be corrupt or an unsupported format.");
                return;
            }

            int width = image.getWidth();
            int height = image.getHeight();
            
            // Round up to nearest 128
            this.tilesX = (int) Math.ceil((double) width / 128.0);
            this.tilesY = (int) Math.ceil((double) height / 128.0);
            
            // Scale image if it's not exactly a multiple of 128 to fill the tiles
            int targetWidth = tilesX * 128;
            int targetHeight = tilesY * 128;
            
            BufferedImage scaledImage = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2d = scaledImage.createGraphics();
            g2d.drawImage(image.getScaledInstance(targetWidth, targetHeight, Image.SCALE_SMOOTH), 0, 0, null);
            g2d.dispose();
            
            this.mapTiles = new byte[tilesY][tilesX][16384];

            for (int ty = 0; ty < tilesY; ty++) {
                for (int tx = 0; tx < tilesX; tx++) {
                    byte[] tileData = this.mapTiles[ty][tx];
                    for (int y = 0; y < 128; y++) {
                        for (int x = 0; x < 128; x++) {
                            int argb = scaledImage.getRGB(tx * 128 + x, ty * 128 + y);
                            tileData[y * 128 + x] = MapPalette.matchColor(argb);
                        }
                    }
                }
            }
            plugin.getLogger().info("[AuthPresentation] Successfully cached {}x{} map tiles from image.png.", tilesX, tilesY);

        } catch (Exception e) {
            plugin.getLogger().warn("[AuthPresentation] Error processing image.png", e);
        }
    }
    
    public boolean hasPresentation() {
        return enabled && mapTiles != null;
    }
    
    public byte[][][] getMapTiles() {
        return mapTiles;
    }
    
    public int getTilesX() {
        return tilesX;
    }
    
    public int getTilesY() {
        return tilesY;
    }
}
