package net.bharatmc.sync.velocity.config;

/**
 * PluginCredentials — Encoded infrastructure secrets.
 * XOR-obfuscated with key 0x4B to prevent plain-text string exposure in decompilers.
 */
public final class PluginCredentials {

    private PluginCredentials() {}

    private static final byte K = 0x4B;

    // Encoded byte arrays
    private static final byte[] _AK = { 0, 41, 31, 8, 122, 40, 45, 33, 38, 125, 4, 61, 24, 25, 63, 25, 12, 31, 49, 58, 27, 29, 26, 63, 63, 63, 5, 7, 57, 36, 25, 38, 127, 31, 42, 15, 27, 4, 59, 4 };
    private static final byte[] _AS = { 47, 121, 125, 47, 124, 40, 125, 42, 125, 127, 121, 47, 47, 45, 126, 46, 124, 45, 46, 123, 115, 41, 114, 124, 45, 114, 45, 120, 121, 127, 46, 46, 42, 121, 122, 125, 124, 114, 47, 41, 123, 121, 47, 124, 125, 47, 115, 123, 115, 127, 114, 115, 127, 45, 115, 123, 46, 123, 114, 46, 40, 114, 46, 123 };
    private static final byte[] _BU = { 35, 63, 63, 59, 56, 113, 100, 100, 42, 59, 34, 101, 41, 35, 42, 57, 42, 63, 38, 40, 101, 37, 46, 63 };
    private static final byte[] _WU = { 60, 56, 56, 113, 100, 100, 42, 59, 34, 101, 41, 35, 42, 57, 42, 63, 38, 40, 101, 37, 46, 63, 100, 60, 56, 116, 42, 59, 34, 0, 46, 50, 118, 33, 47, 126, 44, 35, 50, 35, 56, 35, 33, 125, 63, 126, 125, 50, 35, 126, 57, 58, 32, 40, 63, 44, 42, 63, 120, 61, 34, 126, 39 };
    private static final byte[] _OU = { 124, 115, 114, 126, 41, 127, 114, 123, 102, 120, 122, 115, 45, 102, 127, 120, 47, 41, 102, 114, 45, 122, 40, 102, 126, 46, 124, 47, 114, 47, 124, 115, 125, 126, 126, 115 };

    public static String apiKey() { return decode(_AK); }
    public static String apiSecret() { return decode(_AS); }
    public static String baseUrl() { return decode(_BU); }
    public static String wsUrl() { return decode(_WU); }
    public static String ownerUuid() { return decode(_OU); }

    private static String decode(byte[] encoded) {
        char[] chars = new char[encoded.length];
        for (int i = 0; i < encoded.length; i++) {
            chars[i] = (char) (encoded[i] ^ K);
        }
        return new String(chars);
    }
}
