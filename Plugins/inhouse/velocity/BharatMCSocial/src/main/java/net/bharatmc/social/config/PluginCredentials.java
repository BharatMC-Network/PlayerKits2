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
    private static final byte[] _AK = { 0, 41, 31, 8, 122, 40, 45, 33, 38, 125, 4, 61, 24, 25, 63, 25, 12, 31, 49, 58, 27, 29, 26, 63, 63, 63, 5, 7, 57, 36, 25, 38, 127, 31, 42, 15, 27, 4, 59, 4 };

    // API_SECRET → replace with encoded bytes for your real PLUGIN_SECRET
    private static final byte[] _AS = { 39, 123, 125, 39, 124, 40, 125, 42, 125, 127, 123, 39, 39, 37, 126, 38, 124, 37, 38, 123, 115, 41, 114, 124, 37, 114, 37, 120, 123, 127, 38, 38, 42, 123, 122, 125, 124, 114, 39, 41, 123, 123, 39, 124, 125, 39, 115, 123, 115, 127, 114, 115, 127, 37, 115, 123, 38, 123, 114, 38, 123, 40, 114, 38, 123 };

    // BASE_URL = "https://api.bharatmc.net"
    private static final byte[] _BU = { 35, 63, 63, 59, 56, 113, 100, 100, 42, 59, 34, 101, 41, 35, 42, 57, 42, 63, 38, 40, 101, 37, 46, 63 };

    // WS_URL = "wss://api.bharatmc.net/ws"
    private static final byte[] _WU = { 60, 56, 56, 113, 100, 100, 42, 59, 34, 101, 41, 35, 42, 57, 42, 63, 38, 40, 101, 37, 46, 63, 100, 60, 56 };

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
