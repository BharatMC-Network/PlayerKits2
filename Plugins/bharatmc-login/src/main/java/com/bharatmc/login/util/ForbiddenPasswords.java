package com.bharatmc.login.util;

import com.bharatmc.login.BharatLogin;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.HashSet;
import java.util.Set;

public class ForbiddenPasswords {

    private static final Set<String> forbiddenPasswords = new HashSet<>();
    private static boolean loaded = false;

    public static void load(BharatLogin plugin) {
        if (loaded) return;
        
        plugin.getServer().getScheduler().buildTask(plugin, () -> {
            try {
                Path dataDir = plugin.getDataDirectory();
                if (!Files.exists(dataDir)) {
                    Files.createDirectories(dataDir);
                }

                Path dictPath = dataDir.resolve("forbidden-passwords.txt");
                
                // If it doesn't exist, try to copy it from resources
                if (!Files.exists(dictPath)) {
                    try (InputStream in = plugin.getClass().getResourceAsStream("/forbidden-passwords.txt")) {
                        if (in != null) {
                            Files.copy(in, dictPath, StandardCopyOption.REPLACE_EXISTING);
                        } else {
                            plugin.getLogger().warn("forbidden-passwords.txt not found in plugin resources.");
                            return;
                        }
                    }
                }

                plugin.getLogger().info("Loading 9.7MB forbidden passwords dictionary into memory...");
                int count = 0;
                try (BufferedReader reader = Files.newBufferedReader(dictPath)) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        String trimmed = line.trim();
                        if (!trimmed.isEmpty() && !trimmed.startsWith("#")) {
                            forbiddenPasswords.add(trimmed.toLowerCase());
                            count++;
                        }
                    }
                }
                
                loaded = true;
                plugin.getLogger().info("✅ Successfully loaded " + count + " forbidden passwords. Checking passwords will now take O(1) time.");
            } catch (Exception e) {
                plugin.getLogger().error("Failed to load forbidden-passwords.txt", e);
            }
        }).schedule();
    }

    public static boolean isForbidden(String password) {
        if (!loaded) return false;
        if (password == null || password.trim().isEmpty()) return true;
        return forbiddenPasswords.contains(password.toLowerCase());
    }
}
