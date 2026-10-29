package com.bharatmc.login.antivpn;

import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.util.AuthUtils;
import org.slf4j.Logger;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/**
 * Manages Anti-VPN / Proxy checks, standalone antivpn.yml configuration,
 * Cloudflare/WARP IP range verification, and player/IP bypass checks.
 */
public class AntiVpnManager {

    private final BharatLogin plugin;
    private final Logger logger;
    private final Path configFile;

    private volatile boolean enabled = true;
    private volatile String kickMessage;
    private volatile String lookupUrl = "https://blackbox.ipinfo.app/lookup/{ip}";
    private volatile int timeoutMs = 2000;
    private volatile int cacheSeconds = 86400 * 7;
    private volatile boolean whitelistCloudflare = true;

    // Registration specific blocking
    private volatile boolean blockVpnOnRegistration = true;
    private volatile boolean allowCloudflareRegistration = false;
    private volatile String registrationKickMessage = "<gradient:#FF416C:#FF4B2B>✕ REGISTRATION RESTRICTED</gradient>\n\n<gray>You cannot register a new account while using a VPN, WARP, or Proxy.</gray>\n<dark_gray>Please disconnect from your VPN/WARP and register your account directly.</dark_gray>";

    private final Set<String> whitelistedIps = ConcurrentHashMap.newKeySet();
    private final Set<String> whitelistedPlayersConfig = ConcurrentHashMap.newKeySet();
    private final List<CidrRange> cloudflareCidrs = new java.util.concurrent.CopyOnWriteArrayList<>();
    private final List<CidrRange> customCidrs = new java.util.concurrent.CopyOnWriteArrayList<>();

    public AntiVpnManager(BharatLogin plugin) {
        this.plugin = plugin;
        this.logger = plugin.getLogger();
        this.configFile = plugin.getDataDirectory().resolve("antivpn.yml");
    }

    public synchronized void load() {
        try {
            if (!Files.exists(plugin.getDataDirectory())) {
                Files.createDirectories(plugin.getDataDirectory());
            }

            if (!Files.exists(configFile)) {
                try (InputStream in = getClass().getResourceAsStream("/antivpn.yml")) {
                    if (in != null) {
                        Files.copy(in, configFile);
                        logger.info("[AntiVPN] Created default antivpn.yml configuration.");
                    }
                }
            }

            Yaml yaml = new Yaml();
            Map<String, Object> data;
            try (InputStream in = Files.newInputStream(configFile)) {
                data = yaml.load(in);
            }
            if (data == null) {
                data = new HashMap<>();
            }

            this.enabled = (boolean) data.getOrDefault("enabled", true);
            this.kickMessage = (String) data.getOrDefault("kick-message",
                    "<gradient:#FF416C:#FF4B2B>✕ VPN / PROXY DETECTED</gradient>\n\n<white>Please disconnect from your VPN or proxy to play on BharatMC.</white>\n\n<gray>If you believe this is a mistake, please reach out to our team on Discord:</gray>\n<gradient:#00C9FF:#92FE9D>discord.gg/bharatmc</gradient>");

            Map<String, Object> regCfg = getMap(data, "registration");
            if (regCfg != null) {
                this.blockVpnOnRegistration = (boolean) regCfg.getOrDefault("block-vpn", true);
                this.allowCloudflareRegistration = (boolean) regCfg.getOrDefault("allow-cloudflare-registration", false);
                this.registrationKickMessage = (String) regCfg.getOrDefault("kick-message",
                        "<gradient:#FF416C:#FF4B2B>✕ REGISTRATION RESTRICTED</gradient>\n\n<gray>You cannot register a new account while using a VPN, WARP, or Proxy.</gray>\n<dark_gray>Please disconnect from your VPN/WARP and register your account directly.</dark_gray>");
            }

            Map<String, Object> lookupCfg = getMap(data, "lookup");
            if (lookupCfg != null) {
                this.lookupUrl = (String) lookupCfg.getOrDefault("url", "https://blackbox.ipinfo.app/lookup/{ip}");
                this.timeoutMs = ((Number) lookupCfg.getOrDefault("timeout-ms", 2000)).intValue();
                int days = ((Number) lookupCfg.getOrDefault("cache-days", 7)).intValue();
                this.cacheSeconds = Math.max(3600, days * 86400);
            }

            Map<String, Object> cfCfg = getMap(data, "cloudflare");
            this.cloudflareCidrs.clear();
            if (cfCfg != null) {
                this.whitelistCloudflare = (boolean) cfCfg.getOrDefault("whitelist-cloudflare-ranges", true);
                boolean autoFetch = (boolean) cfCfg.getOrDefault("auto-fetch-latest", false);

                @SuppressWarnings("unchecked")
                List<String> cfRanges = (List<String>) cfCfg.getOrDefault("ranges", Collections.emptyList());
                // First load fallback ranges from config
                for (String cidr : cfRanges) {
                    try {
                        cloudflareCidrs.add(new CidrRange(cidr.trim()));
                    } catch (Exception e) {
                        logger.warn("[AntiVPN] Invalid Cloudflare CIDR in config: {}", cidr);
                    }
                }

                // If auto-fetch-latest is enabled, asynchronously download latest ranges from Cloudflare
                if (whitelistCloudflare && autoFetch) {
                    fetchCloudflareRangesAsync();
                }
            }

            // Whitelisted IPs and custom CIDRs
            this.whitelistedIps.clear();
            this.customCidrs.clear();
            @SuppressWarnings("unchecked")
            List<String> ips = (List<String>) data.getOrDefault("whitelisted-ips", Collections.emptyList());
            if (ips != null) {
                for (String entry : ips) {
                    if (entry == null) continue;
                    String trimmed = entry.trim();
                    if (trimmed.contains("/")) {
                        try {
                            customCidrs.add(new CidrRange(trimmed));
                        } catch (Exception e) {
                            logger.warn("[AntiVPN] Invalid CIDR in whitelisted-ips: {}", trimmed);
                        }
                    } else {
                        whitelistedIps.add(trimmed);
                    }
                }
            }

            // Whitelisted players in config.yml / antivpn.yml
            this.whitelistedPlayersConfig.clear();
            @SuppressWarnings("unchecked")
            List<String> players = (List<String>) data.getOrDefault("whitelisted-players", Collections.emptyList());
            if (players != null) {
                for (String p : players) {
                    if (p != null && !p.isBlank()) {
                        whitelistedPlayersConfig.add(p.trim().toLowerCase());
                    }
                }
            }

            logger.info("[AntiVPN] Loaded configuration: enabled={}, cloudflareBypass={}, whitelistedIps={}, configWhitelistedPlayers={}",
                    enabled, whitelistCloudflare, whitelistedIps.size() + customCidrs.size(), whitelistedPlayersConfig.size());

        } catch (Exception e) {
            logger.error("[AntiVPN] Failed to load antivpn.yml!", e);
        }
    }

    public synchronized void reload() {
        load();
    }

    public boolean isEnabled() {
        return enabled;
    }

    public synchronized void setEnabled(boolean enabled) {
        this.enabled = enabled;
        try {
            if (Files.exists(configFile)) {
                String content = Files.readString(configFile, StandardCharsets.UTF_8);
                Pattern pattern = Pattern.compile("(?m)^enabled:.*$");
                if (pattern.matcher(content).find()) {
                    content = pattern.matcher(content).replaceFirst("enabled: " + enabled);
                } else {
                    content = "enabled: " + enabled + "\n" + content;
                }
                Files.writeString(configFile, content, StandardCharsets.UTF_8);
                logger.info("[AntiVPN] Updated enabled state to {} in antivpn.yml", enabled);
            }
        } catch (Exception e) {
            logger.error("[AntiVPN] Failed to persist enabled state to antivpn.yml", e);
        }
    }

    public String getKickMessage() {
        return kickMessage;
    }

    /**
     * Checks if an IP or player username is exempted from VPN checks.
     */
    public boolean isExempt(String username, String ip) {
        if (!enabled) {
            return true;
        }

        // 1. Direct IP or localhost whitelist
        if ("127.0.0.1".equals(ip) || "0:0:0:0:0:0:0:1".equals(ip) || whitelistedIps.contains(ip)) {
            return true;
        }

        // 2. Custom CIDR check
        for (CidrRange cidr : customCidrs) {
            if (cidr.matches(ip)) {
                return true;
            }
        }

        // 3. Cloudflare / WARP IP check
        if (whitelistCloudflare) {
            for (CidrRange cidr : cloudflareCidrs) {
                if (cidr.matches(ip)) {
                    return true;
                }
            }
        }

        // 4. Config player whitelist (case-insensitive)
        if (username != null && whitelistedPlayersConfig.contains(username.toLowerCase())) {
            return true;
        }

        // 5. Database player bypass whitelist (supports Premium and Cracked usernames)
        if (username != null && plugin.getDatabaseManager() != null && plugin.getDatabaseManager().isAvailable()) {
            if (plugin.getDatabaseManager().isVpnWhitelisted(username)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Checks if a player attempting to /register is blocked due to VPN/proxy usage.
     * Always returns false (not blocked) if blockVpnOnRegistration is disabled.
     */
    public boolean isRegistrationVpnBlocked(String username, String ip) {
        if (!blockVpnOnRegistration) {
            return false;
        }

        // 1. Direct IP or localhost whitelist
        if ("127.0.0.1".equals(ip) || "0:0:0:0:0:0:0:1".equals(ip) || whitelistedIps.contains(ip)) {
            return false;
        }

        // 2. Custom CIDR whitelist
        for (CidrRange cidr : customCidrs) {
            if (cidr.matches(ip)) {
                return false;
            }
        }

        // 3. Database & Config player whitelist (explicitly granted by staff)
        if (username != null) {
            if (whitelistedPlayersConfig.contains(username.toLowerCase())) {
                return false;
            }
            if (plugin.getDatabaseManager() != null && plugin.getDatabaseManager().isVpnWhitelisted(username)) {
                return false;
            }
        }

        // 4. Cloudflare check (if allowed for registration)
        if (allowCloudflareRegistration) {
            for (CidrRange cidr : cloudflareCidrs) {
                if (cidr.matches(ip)) {
                    return false;
                }
            }
        }

        // 5. Check if the IP is a VPN or Proxy
        return isVpnOrProxy(ip);
    }

    public String getRegistrationKickMessage() {
        return registrationKickMessage;
    }

    public boolean isBlockVpnOnRegistration() {
        return blockVpnOnRegistration;
    }

    /**
     * Performs VPN check (with Redis caching). Returns true if blocked (VPN detected).
     */
    public boolean isVpnOrProxy(String ip) {
        if (plugin.getRedisManager() == null) {
            return false;
        }

        String vpnKey = "auth:vpn:" + ip;
        String vpnCached = plugin.getRedisManager().withCommands(cmd -> cmd.get(vpnKey));

        if (vpnCached == null) {
            try {
                String targetUrl = lookupUrl.replace("{ip}", ip);
                URL url = new URL(targetUrl);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestProperty("User-Agent", "BharatMC-AntiVPN/5.0");
                conn.setConnectTimeout(timeoutMs);
                conn.setReadTimeout(timeoutMs);

                if (conn.getResponseCode() == 200) {
                    try (InputStream in = conn.getInputStream()) {
                        String result = new String(in.readAllBytes(), StandardCharsets.UTF_8).trim();
                        vpnCached = "Y".equalsIgnoreCase(result) ? "Y" : "N";
                        final String finalVpn = vpnCached;
                        plugin.getRedisManager().execute(cmd -> cmd.setex(vpnKey, cacheSeconds, finalVpn));
                    }
                }
            } catch (Exception e) {
                logger.debug("[AntiVPN] Error performing IP lookup for {}: {}", ip, e.getMessage());
            }
        }

        return "Y".equals(vpnCached);
    }

    /**
     * Asynchronously downloads latest official IPv4 and IPv6 CIDR blocks from Cloudflare.
     */
    public void fetchCloudflareRangesAsync() {
        java.util.concurrent.CompletableFuture.runAsync(() -> {
            try {
                List<String> ipv4 = downloadCidrs("https://www.cloudflare.com/ips-v4");
                List<String> ipv6 = downloadCidrs("https://www.cloudflare.com/ips-v6");

                List<CidrRange> fetched = new ArrayList<>();
                for (String cidr : ipv4) {
                    try { fetched.add(new CidrRange(cidr.trim())); } catch (Exception ignored) {}
                }
                for (String cidr : ipv6) {
                    try { fetched.add(new CidrRange(cidr.trim())); } catch (Exception ignored) {}
                }

                // Add essential Cloudflare 1.1.1.1 WARP client pools which Cloudflare deliberately omits from /ips-v4
                try { fetched.add(new CidrRange("104.28.0.0/14")); } catch (Exception ignored) {}
                try { fetched.add(new CidrRange("8.29.230.0/23")); } catch (Exception ignored) {}

                if (!fetched.isEmpty()) {
                    cloudflareCidrs.clear();
                    cloudflareCidrs.addAll(fetched);
                    logger.info("[AntiVPN] Successfully auto-fetched {} live Cloudflare CIDR blocks (including WARP pools).", fetched.size());
                }
            } catch (Exception e) {
                logger.warn("[AntiVPN] Failed to auto-fetch latest Cloudflare IP ranges (using config defaults): {}", e.getMessage());
            }
        });
    }

    private List<String> downloadCidrs(String endpoint) throws Exception {
        URL url = new URL(endpoint);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestProperty("User-Agent", "BharatMC-AntiVPN/5.0");
        conn.setConnectTimeout(3000);
        conn.setReadTimeout(3000);
        if (conn.getResponseCode() == 200) {
            try (InputStream in = conn.getInputStream()) {
                String text = new String(in.readAllBytes(), StandardCharsets.UTF_8);
                return Arrays.stream(text.split("\\r?\\n"))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty() && s.contains("/"))
                        .toList();
            }
        }
        return Collections.emptyList();
    }

    @SuppressWarnings("unchecked")
    private static Map<String, Object> getMap(Map<String, Object> map, String key) {
        if (map == null) return null;
        Object val = map.get(key);
        return (val instanceof Map) ? (Map<String, Object>) val : null;
    }

    /**
     * IP CIDR parsing and matching for both IPv4 and IPv6.
     */
    public static class CidrRange {
        private final InetAddress network;
        private final int prefixLength;
        private final boolean isIpv4;

        public CidrRange(String cidr) throws Exception {
            String[] parts = cidr.split("/");
            if (parts.length != 2) {
                throw new IllegalArgumentException("Invalid CIDR: " + cidr);
            }
            this.network = InetAddress.getByName(parts[0].trim());
            this.prefixLength = Integer.parseInt(parts[1].trim());
            this.isIpv4 = network.getAddress().length == 4;
            int maxBits = isIpv4 ? 32 : 128;
            if (prefixLength < 0 || prefixLength > maxBits) {
                throw new IllegalArgumentException("Prefix length out of range: " + prefixLength);
            }
        }

        public boolean matches(String ipStr) {
            try {
                InetAddress target = InetAddress.getByName(ipStr);
                byte[] targetBytes = target.getAddress();
                byte[] netBytes = network.getAddress();

                if (targetBytes.length != netBytes.length) {
                    return false;
                }

                BigInteger targetInt = new BigInteger(1, targetBytes);
                BigInteger netInt = new BigInteger(1, netBytes);

                int totalBits = targetBytes.length * 8;
                int shift = totalBits - prefixLength;

                BigInteger targetPrefix = targetInt.shiftRight(shift);
                BigInteger netPrefix = netInt.shiftRight(shift);

                return targetPrefix.equals(netPrefix);
            } catch (Exception e) {
                return false;
            }
        }
    }
}
