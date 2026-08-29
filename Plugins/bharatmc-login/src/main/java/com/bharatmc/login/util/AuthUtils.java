package com.bharatmc.login.util;

import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;

import java.lang.reflect.Method;
import java.util.UUID;

public class AuthUtils {

    private static final Argon2 argon2 = Argon2Factory.create(Argon2Factory.Argon2Types.ARGON2id);

    public static net.kyori.adventure.text.Component color(String message) {
        return net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.legacySection().deserialize(message.replace('&', '§'));
    }

    public static String hashPassword(String password) {
        if (password.getBytes(java.nio.charset.StandardCharsets.UTF_8).length > 72) {
            throw new IllegalArgumentException("Password exceeds maximum allowed length of 72 bytes.");
        }
        return argon2.hash(3, 65536, 4, password.toCharArray());
    }

    public static boolean verifyPassword(String hash, String password) {
        if (hash == null || password == null) return false;
        if (password.getBytes(java.nio.charset.StandardCharsets.UTF_8).length > 72) {
            return false;
        }
        
        // BCrypt hashes typically start with $2a$, $2b$, $2x$, or $2y$
        if (hash.startsWith("$2a$") || hash.startsWith("$2b$") || hash.startsWith("$2y$")) {
            try {
                return org.mindrot.jbcrypt.BCrypt.checkpw(password, hash);
            } catch (Exception e) {
                return false;
            }
        }
        
        if (hash.startsWith("SHA256$")) {
            return verifyJPremiumSHA256(hash, password);
        }
        try {
            return argon2.verify(hash, password.toCharArray());
        } catch (Exception e) {
            return false;
        }
    }

    private static boolean verifyJPremiumSHA256(String storedHash, String passwordInput) {
        String[] parts = storedHash.split("\\$");
        if (parts.length != 3 || !parts[0].equalsIgnoreCase("SHA256")) {
            return false;
        }
        String salt = parts[1];
        String expected = parts[2];
        String computed1 = sha256(sha256(passwordInput) + salt);
        String computed2 = sha256(passwordInput + salt);
        String computed3 = sha256(salt + passwordInput);
        return computed1.equalsIgnoreCase(expected) || computed2.equalsIgnoreCase(expected) || computed3.equalsIgnoreCase(expected);
    }

    private static String sha256(String data) {
        try {
            java.security.MessageDigest digest = java.security.MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(data.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (java.security.NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean isBedrockPlayer(ProxyServer server, Player player) {
        try {
            // Check if Floodgate is loaded
            if (!server.getPluginManager().isLoaded("floodgate")) return false;
            
            // Use reflection to check if it's a floodgate player
            Class<?> apiClass = Class.forName("org.geysermc.floodgate.api.FloodgateApi");
            Method getInstance = apiClass.getMethod("getInstance");
            Object api = getInstance.invoke(null);
            Method isFloodgatePlayer = api.getClass().getMethod("isFloodgatePlayer", UUID.class);
            
            return (boolean) isFloodgatePlayer.invoke(api, player.getUniqueId());
        } catch (Exception e) {
            return false;
        }
    }

    public static String getMaskedIP(String ip) {
        try {
            java.net.InetAddress address = java.net.InetAddress.getByName(ip);
            if (address instanceof java.net.Inet6Address) {
                byte[] bytes = address.getAddress();
                // Mask to /64 (keep first 8 bytes, zero out the rest)
                for (int i = 8; i < 16; i++) {
                    bytes[i] = 0;
                }
                return java.net.InetAddress.getByAddress(bytes).getHostAddress();
            }
            return ip;
        } catch (Exception e) {
            return ip; // fallback to exact IP
        }
    }

    public static String getBedrockDeviceId(ProxyServer server, Player player) {
        try {
            if (!server.getPluginManager().isLoaded("floodgate")) return null;
            Class<?> apiClass = Class.forName("org.geysermc.floodgate.api.FloodgateApi");
            Method getInstance = apiClass.getMethod("getInstance");
            Object api = getInstance.invoke(null);
            Method getPlayer = api.getClass().getMethod("getPlayer", UUID.class);
            Object floodgatePlayer = getPlayer.invoke(api, player.getUniqueId());
            if (floodgatePlayer != null) {
                Method getDeviceId = floodgatePlayer.getClass().getMethod("getDeviceId");
                return (String) getDeviceId.invoke(floodgatePlayer);
            }
        } catch (Exception ignored) {}
        return null;
    }
}
