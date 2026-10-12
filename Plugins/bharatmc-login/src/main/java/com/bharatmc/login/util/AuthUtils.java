package com.bharatmc.login.util;

import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;

import java.lang.reflect.Method;
import java.util.UUID;

public class AuthUtils {

    private static final Argon2 argon2 = Argon2Factory.create(Argon2Factory.Argon2Types.ARGON2id);

    // Dedicated bounded crypto executor to isolate CPU-intensive Argon2 hashing from Velocity's Netty/event threads
    private static final java.util.concurrent.ThreadPoolExecutor cryptoExecutor = new java.util.concurrent.ThreadPoolExecutor(
            2,
            Math.max(4, Runtime.getRuntime().availableProcessors()),
            60L,
            java.util.concurrent.TimeUnit.SECONDS,
            new java.util.concurrent.LinkedBlockingQueue<>(256),
            new java.util.concurrent.ThreadFactory() {
                private final java.util.concurrent.atomic.AtomicInteger count = new java.util.concurrent.atomic.AtomicInteger(1);
                @Override
                public Thread newThread(Runnable r) {
                    Thread t = new Thread(r, "BharatLogin-Crypto-Worker-" + count.getAndIncrement());
                    t.setDaemon(true);
                    t.setPriority(Thread.NORM_PRIORITY - 1);
                    return t;
                }
            },
            new java.util.concurrent.ThreadPoolExecutor.CallerRunsPolicy()
    );

    public static java.util.concurrent.CompletableFuture<String> hashPasswordAsync(String password) {
        return java.util.concurrent.CompletableFuture.supplyAsync(() -> hashPassword(password), cryptoExecutor);
    }

    public static java.util.concurrent.CompletableFuture<Boolean> verifyPasswordAsync(String hash, String password) {
        return java.util.concurrent.CompletableFuture.supplyAsync(() -> verifyPassword(hash, password), cryptoExecutor);
    }

    public static void shutdownCryptoPool() {
        cryptoExecutor.shutdown();
        try {
            if (!cryptoExecutor.awaitTermination(3, java.util.concurrent.TimeUnit.SECONDS)) {
                cryptoExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            cryptoExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    private static final net.kyori.adventure.text.minimessage.MiniMessage MINI_MESSAGE = net.kyori.adventure.text.minimessage.MiniMessage.miniMessage();

    public static net.kyori.adventure.text.Component color(String message) {
        if (message == null || message.isEmpty()) {
            return net.kyori.adventure.text.Component.empty();
        }
        // If string contains legacy codes (§ or &), serialize directly with legacy Section serializer
        if (message.contains("§") || message.contains("&")) {
            return net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.legacySection().deserialize(message.replace('&', '§'));
        }
        // If string contains MiniMessage tags, parse with MiniMessage
        if (message.contains("<") && message.contains(">")) {
            try {
                return MINI_MESSAGE.deserialize(message);
            } catch (Exception e) {
                return net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.legacySection().deserialize(message.replace('&', '§'));
            }
        }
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

    public static boolean isFloodgateId(UUID uuid) {
        if (uuid == null) return false;
        try {
            org.geysermc.floodgate.api.FloodgateApi api = org.geysermc.floodgate.api.FloodgateApi.getInstance();
            if (api != null) {
                return api.isFloodgateId(uuid);
            }
        } catch (Throwable ignored) {}
        // Mathematical fallback: Floodgate deterministic offline UUIDs have 0L for most significant bits
        return uuid.getMostSignificantBits() == 0L;
    }

    public static org.geysermc.floodgate.api.player.FloodgatePlayer getFloodgatePlayer(com.velocitypowered.api.proxy.InboundConnection connection) {
        if (connection == null) return null;
        try {
            Method getConnMethod = connection.getClass().getMethod("getConnection");
            Object mcConn = getConnMethod.invoke(connection);
            if (mcConn != null) {
                Method getChannelMethod = mcConn.getClass().getMethod("getChannel");
                io.netty.channel.Channel channel = (io.netty.channel.Channel) getChannelMethod.invoke(mcConn);
                if (channel != null) {
                    io.netty.util.AttributeKey<org.geysermc.floodgate.api.player.FloodgatePlayer> key =
                            io.netty.util.AttributeKey.valueOf("floodgate-player");
                    if (channel.hasAttr(key)) {
                        return channel.attr(key).get();
                    }
                }
            }
        } catch (Throwable ignored) {}
        return null;
    }

    public static boolean isFloodgateConnection(com.velocitypowered.api.proxy.InboundConnection connection) {
        return getFloodgatePlayer(connection) != null;
    }

    public static String stripBedrockPrefix(String username) {
        if (username == null || username.isEmpty()) return username;
        try {
            org.geysermc.floodgate.api.FloodgateApi api = org.geysermc.floodgate.api.FloodgateApi.getInstance();
            if (api != null) {
                String prefix = api.getPlayerPrefix();
                if (prefix != null && !prefix.isEmpty() && username.startsWith(prefix)) {
                    return username.substring(prefix.length());
                }
            }
        } catch (Throwable ignored) {}
        if (username.startsWith(".")) {
            return username.substring(1);
        }
        return username;
    }

    public static boolean isBedrockUsername(String username) {
        if (username == null || username.isEmpty()) return false;
        try {
            org.geysermc.floodgate.api.FloodgateApi api = org.geysermc.floodgate.api.FloodgateApi.getInstance();
            if (api != null) {
                String prefix = api.getPlayerPrefix();
                if (prefix != null && !prefix.isEmpty()) {
                    return username.startsWith(prefix);
                }
            }
        } catch (Throwable ignored) {}
        // Floodgate default prefix is "." — never treat "_" or "*" as Bedrock
        return username.startsWith(".");
    }

    public static boolean isBedrockPlayer(ProxyServer server, Player player) {
        if (player == null) return false;

        // 1. Mathematical Floodgate UUID check (MSB == 0 is guaranteed for Floodgate Bedrock players)
        if (isFloodgateId(player.getUniqueId())) {
            return true;
        }

        // 2. Official Floodgate API check by UUID
        try {
            org.geysermc.floodgate.api.FloodgateApi floodgate = org.geysermc.floodgate.api.FloodgateApi.getInstance();
            if (floodgate != null) {
                if (floodgate.isFloodgatePlayer(player.getUniqueId()) || floodgate.isFloodgateId(player.getUniqueId())) {
                    return true;
                }
            }
        } catch (Throwable ignored) {}

        // 3. Official Geyser API check by UUID
        try {
            if (org.geysermc.geyser.api.GeyserApi.api().isBedrockPlayer(player.getUniqueId())) {
                return true;
            }
        } catch (Throwable ignored) {}

        // 4. Netty connection attribute check
        if (isFloodgateConnection(player)) {
            return true;
        }

        // 5. Username prefix check (.prefix)
        return isBedrockUsername(player.getUsername());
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
            org.geysermc.floodgate.api.player.FloodgatePlayer fPlayer = 
                org.geysermc.floodgate.api.FloodgateApi.getInstance().getPlayer(player.getUniqueId());
            if (fPlayer != null) {
                // If device ID or device OS is stored
                if (fPlayer.hasProperty("device_id")) {
                    return fPlayer.getProperty("device_id");
                }
                return fPlayer.getDeviceOs() != null ? fPlayer.getDeviceOs().name() : null;
            }
        } catch (Throwable ignored) {}
        return null;
    }

    public static String generateConnectionId() {
        return String.format("%06X", java.util.concurrent.ThreadLocalRandom.current().nextInt(0x1000000));
    }

    public static boolean isFloodgateUuid(UUID uuid) {
        return isFloodgateId(uuid);
    }

    public static boolean isOfflineUuid(String username, UUID uuid) {
        if (username == null || uuid == null) return false;
        UUID expected = UUID.nameUUIDFromBytes(("OfflinePlayer:" + username).getBytes(java.nio.charset.StandardCharsets.UTF_8));
        return expected.equals(uuid);
    }

    public static boolean isBedrockConnection(com.velocitypowered.api.proxy.InboundConnection connection, String username, UUID uuid) {
        if (connection != null && isFloodgateConnection(connection)) return true;
        if (isFloodgateId(uuid)) return true;
        return isBedrockUsername(username);
    }

    public record BedrockDetectionResult(boolean isBedrock, String detectionSource, boolean usernameLooksBedrock,
                                         boolean nettyFloodgateAttributePresent, boolean uuidLooksFloodgate) {}

    public static BedrockDetectionResult checkBedrockDetailed(com.velocitypowered.api.proxy.InboundConnection connection,
                                                              String username, UUID uuid, ProxyServer proxyServer) {
        boolean nettyAttr = connection != null && isFloodgateConnection(connection);
        boolean uuidFloodgate = isFloodgateId(uuid);
        boolean usernameBedrock = isBedrockUsername(username);

        boolean isBedrock = nettyAttr || uuidFloodgate;
        String source = "NONE";
        if (nettyAttr) source = "FLOODGATE_NETTY";
        else if (uuidFloodgate) source = "FLOODGATE_UUID";
        else if (usernameBedrock) source = "USERNAME_PREFIX";

        return new BedrockDetectionResult(isBedrock, source, usernameBedrock, nettyAttr, uuidFloodgate);
    }
}

