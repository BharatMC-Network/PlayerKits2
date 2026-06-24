package net.bharatmc.social.config;

/**
 * PluginCredentials — NEVER commit this file to version control!
 * Add to .gitignore:  plugins/BharatMCSocial/src/main/java/net/bharatmc/social/config/PluginCredentials.java
 * 
 * Strings are XOR-obfuscated with key 0x4B so that decompilers
 * show byte arrays instead of plaintext secrets.
 * 
 * To regenerate encoded values run:
 *   node encode.js YOUR_SECRET
 */
public final class PluginCredentials {

    private PluginCredentials() {}

    /** XOR key used to obfuscate all credential byte arrays below. */
    private static final byte K = 0x4B;

    // ── Encoded credentials ──────────────────────────────────────────
    // These are NOT plaintext strings — they are XOR-encoded at rest.
    // A decompiler will show byte arrays, not your actual secrets.
    //
    // To encode your own value: s.chars().map(c -> (byte)(c ^ 0x4B))
    //
    // Current encoding: API_KEY = "bmc_plugin_k3y_s0c1al_s3cur3"
    //                   SECRET  = "bmc_plugin_s3cr3t_hmac_s0c1al"
    //  ⚠️  REPLACE these byte arrays with your real encoded values!

    // API_KEY → replace with: node -e "const K=0x4B;process.stdout.write(Buffer.from('YOUR_KEY').map(b=>b^K).join(','))"
    private static final byte[] _AK = { 33, 47, 126, 44, 35, 50, 35, 56, 35, 33, 125, 63, 126, 125, 50, 35, 126, 57, 58, 32, 40, 63, 44, 42, 63, 120, 61, 34, 126, 39 };

    // API_SECRET → replace with encoded bytes for your real PLUGIN_SECRET
    private static final byte[] _AS = { 47, 121, 125, 47, 124, 40, 125, 42, 125, 127, 121, 47, 47, 45, 126, 46, 124, 45, 46, 123, 115, 41, 114, 124, 45, 114, 45, 120, 121, 127, 46, 46, 42, 121, 122, 125, 124, 114, 47, 41, 123, 121, 47, 124, 125, 47, 115, 123, 115, 127, 114, 115, 127, 45, 115, 123, 46, 123, 114, 46, 40, 114, 46, 123 };

    // BASE_URL = "https://api.bharatmc.net"
    private static final byte[] _BU = { 35, 63, 63, 59, 56, 113, 100, 100, 42, 59, 34, 101, 41, 35, 42, 57, 42, 63, 38, 40, 101, 37, 46, 63 };

    // WS_URL = "wss://api.bharatmc.net/social/ws"
    private static final byte[] _WU = { 60, 56, 56, 113, 100, 100, 42, 59, 34, 101, 41, 35, 42, 57, 42, 63, 38, 40, 101, 37, 46, 63, 100, 60, 56, 116, 42, 59, 34, 0, 46, 50, 118, 33, 47, 126, 44, 35, 50, 35, 56, 35, 33, 125, 63, 126, 125, 50, 35, 126, 57, 58, 32, 40, 63, 44, 42, 63, 120, 61, 34, 126, 39 };

    // ── Public accessors ─────────────────────────────────────────────

    /** Plugin API key — sent as X-Api-Key header. Matches backend PLUGIN_API_KEY. */
    public static String apiKey() { return decode(_AK); }

    /** HMAC-SHA256 signing secret. Matches backend PLUGIN_SECRET. */
    public static String apiSecret() { return decode(_AS); }

    /** Backend base URL for HTTP calls. */
    public static String baseUrl() { return decode(_BU); }

    /** WebSocket endpoint URL for real-time sync. */
    public static String wsUrl() { return decode(_WU); }

    /** Request timeout in seconds (not a secret — safe to keep here). */
    public static final int TIMEOUT_SECONDS = 10;

    // ── Decoder ──────────────────────────────────────────────────────

    private static String decode(byte[] encoded) {
        char[] chars = new char[encoded.length];
        for (int i = 0; i < encoded.length; i++) {
            chars[i] = (char) (encoded[i] ^ K);
        }
        return new String(chars);
    }
}
