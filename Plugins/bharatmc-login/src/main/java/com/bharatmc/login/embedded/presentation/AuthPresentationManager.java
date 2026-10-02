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
    private boolean debugSingleTile;
    private String debugStage = "D"; // Default to all
    private int debugDelayMs = 500;
    
    // Cached map tiles: tiles[y][x] contains exactly 16384 bytes (128x128)
    private byte[][][] mapTilesLogin;
    private byte[][][] mapTilesRegister;
    private byte[][][] defaultMapTiles;
    private int tilesX;
    private int tilesY;

    public AuthPresentationManager(BharatLogin plugin) {
        this.plugin = plugin;
        this.presentationDir = plugin.getDataDirectory().resolve("auth-presentation");
        this.imagePath = this.presentationDir.resolve("image.png");
        this.instructionsPath = this.presentationDir.resolve("instructions.md");
    }

    @SuppressWarnings("unchecked")
    public void initialize() {
        this.enabled = true;
        this.debugSingleTile = false;
        this.debugStage = "D";
        this.debugDelayMs = 500;
        
        java.util.Map<String, Object> config = plugin.getConfig();
        if (config != null && config.containsKey("auth-limbo")) {
            Object authLimboObj = config.get("auth-limbo");
            if (authLimboObj instanceof java.util.Map) {
                java.util.Map<String, Object> authLimbo = (java.util.Map<String, Object>) authLimboObj;
                if (authLimbo.containsKey("presentation")) {
                    Object presObj = authLimbo.get("presentation");
                    if (presObj instanceof java.util.Map) {
                        java.util.Map<String, Object> pres = (java.util.Map<String, Object>) presObj;
                        if (pres.containsKey("enabled")) {
                            this.enabled = (Boolean) pres.get("enabled");
                        }
                        if (pres.containsKey("debug-single-tile")) {
                            this.debugSingleTile = (Boolean) pres.get("debug-single-tile");
                        }
                        if (pres.containsKey("debug-stage")) {
                            this.debugStage = (String) pres.get("debug-stage");
                        }
                        if (pres.containsKey("debug-delay-ms")) {
                            this.debugDelayMs = ((Number) pres.get("debug-delay-ms")).intValue();
                        }
                    }
                }
            }
        }
        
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
            // Copy default bundled presentation images from jar resources if not already present
            copyDefaultResourceIfMissing("login.png");
            copyDefaultResourceIfMissing("register.png");
            copyDefaultResourceIfMissing("image.png");
        } catch (IOException e) {
            plugin.getLogger().warn("[AuthPresentation] Failed to create directories or instructions.", e);
        }

        loadAllImages();
    }

    private void copyDefaultResourceIfMissing(String filename) {
        Path target = presentationDir.resolve(filename);
        if (!Files.exists(target)) {
            try (java.io.InputStream in = getClass().getResourceAsStream("/auth-presentation/" + filename)) {
                if (in != null) {
                    Files.copy(in, target);
                    plugin.getLogger().info("[AuthPresentation] Extracted default {} to presentation folder.", filename);
                }
            } catch (Exception e) {
                plugin.getLogger().debug("[AuthPresentation] Could not copy default resource: {}", filename);
            }
        }
    }

    private void createInstructions() throws IOException {
        String content = "# BharatMC Auth-Limbo Presentation\n\n" +
                "This folder controls the visual branding shown to players when they log in.\n\n" +
                "## How to use\n" +
                "1. Place your separate images here: `login.png` (for returning players) and `register.png` (for new players).\n" +
                "2. Alternatively, place a single fallback `image.png`.\n" +
                "3. Recommended resolution: 512 x 256 (4 tiles wide, 2 tiles high).\n" +
                "4. Re-login to the server to see changes.\n";
        Files.writeString(instructionsPath, content, StandardOpenOption.CREATE);
    }

    private void loadAllImages() {
        Path loginPath = presentationDir.resolve("login.png");
        Path registerPath = presentationDir.resolve("register.png");

        if (Files.exists(imagePath)) {
            this.defaultMapTiles = loadTilesFromFile(imagePath.toFile(), "image.png");
        }
        if (Files.exists(loginPath)) {
            this.mapTilesLogin = loadTilesFromFile(loginPath.toFile(), "login.png");
        }
        if (Files.exists(registerPath)) {
            this.mapTilesRegister = loadTilesFromFile(registerPath.toFile(), "register.png");
        }

        // Establish fallbacks
        if (this.mapTilesLogin == null) {
            this.mapTilesLogin = this.defaultMapTiles;
        }
        if (this.mapTilesRegister == null) {
            this.mapTilesRegister = this.defaultMapTiles;
        }
        if (this.defaultMapTiles == null) {
            this.defaultMapTiles = this.mapTilesLogin != null ? this.mapTilesLogin : this.mapTilesRegister;
        }

        if (this.defaultMapTiles != null) {
            plugin.getLogger().info("[AuthPresentation] Ready with visual presentation scenes. (Login: {}, Register: {})",
                    mapTilesLogin != null ? "Loaded" : "None",
                    mapTilesRegister != null ? "Loaded" : "None");
        } else {
            plugin.getLogger().warn("[AuthPresentation] No presentation images found. Running in text-only auth mode.");
        }
    }

    private byte[][][] loadTilesFromFile(File file, String debugName) {
        try {
            BufferedImage image = ImageIO.read(file);
            if (image == null) {
                plugin.getLogger().warn("[AuthPresentation] Failed to read {}.", debugName);
                return null;
            }

            int width = image.getWidth();
            int height = image.getHeight();
            
            int curTilesX = (int) Math.ceil((double) width / 128.0);
            int curTilesY = (int) Math.ceil((double) height / 128.0);
            this.tilesX = curTilesX;
            this.tilesY = curTilesY;
            
            int targetWidth = curTilesX * 128;
            int targetHeight = curTilesY * 128;
            
            BufferedImage scaledImage = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2d = scaledImage.createGraphics();
            g2d.drawImage(image.getScaledInstance(targetWidth, targetHeight, Image.SCALE_SMOOTH), 0, 0, null);
            g2d.dispose();
            
            byte[][][] tiles = new byte[curTilesY][curTilesX][16384];

            for (int ty = 0; ty < curTilesY; ty++) {
                for (int tx = 0; tx < curTilesX; tx++) {
                    byte[] tileData = tiles[ty][tx];
                    for (int y = 0; y < 128; y++) {
                        for (int x = 0; x < 128; x++) {
                            int argb = scaledImage.getRGB(tx * 128 + x, ty * 128 + y);
                            tileData[y * 128 + x] = MapPalette.matchColor(argb);
                        }
                    }
                }
            }
            plugin.getLogger().info("[AuthPresentation] Successfully cached {}x{} map tiles from {}.", curTilesX, curTilesY, debugName);
            return tiles;

        } catch (Exception e) {
            plugin.getLogger().warn("[AuthPresentation] Error processing " + debugName, e);
            return null;
        }
    }
    
    public boolean hasPresentation() {
        return enabled && (mapTilesLogin != null || mapTilesRegister != null || defaultMapTiles != null);
    }
    
    public boolean isDebugSingleTile() {
        return debugSingleTile;
    }
    
    public String getDebugStage() {
        return debugStage;
    }
    
    public int getDebugDelayMs() {
        return debugDelayMs;
    }
    
    public byte[][][] getMapTiles() {
        return defaultMapTiles;
    }

    public byte[][][] getMapTiles(boolean isRegistered) {
        if (isRegistered) {
            return mapTilesLogin != null ? mapTilesLogin : defaultMapTiles;
        } else {
            return mapTilesRegister != null ? mapTilesRegister : defaultMapTiles;
        }
    }
    
    public int getTilesX() {
        return tilesX;
    }
    
    public int getTilesY() {
        return tilesY;
    }
}
