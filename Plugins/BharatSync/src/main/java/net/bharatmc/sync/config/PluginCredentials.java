package net.bharatmc.sync.config;

/**
 * PluginCredentials — Encoded infrastructure secrets.
 * XOR-obfuscated with key 0x4B to prevent plain-text string exposure in decompilers.
 */
public final class PluginCredentials {

    private PluginCredentials() {}

    private static final byte K = 0x4B;

    // Encoded byte arrays (XOR key 0x4B)
    private static final byte[] _AK = { 0, 41, 31, 8, 122, 40, 45, 33, 38, 125, 4, 61, 24, 25, 63, 25, 12, 31, 49, 58, 27, 29, 26, 63, 63, 63, 5, 7, 57, 36, 25, 38, 127, 31, 42, 15, 27, 4, 59, 4 };
    private static final byte[] _BU = { 35, 63, 63, 59, 113, 100, 100, 122, 121, 114, 101, 122, 126, 127, 101, 121, 127, 126, 101, 122, 114, 124, 113, 115, 115, 115, 115 };

    public static String apiKey() { return decode(_AK); }
    public static String baseUrl() { return decode(_BU); }

    private static String decode(byte[] encoded) {
        char[] chars = new char[encoded.length];
        for (int i = 0; i < encoded.length; i++) {
            chars[i] = (char) (encoded[i] ^ K);
        }
        return new String(chars);
    }
}
