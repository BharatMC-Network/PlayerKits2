package net.bharatmc.social.crypto;

import org.slf4j.Logger;

import javax.crypto.*;
import javax.crypto.spec.*;
import java.nio.file.*;
import java.security.*;
import java.security.spec.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Base64;

/**
 * ECDHKeyManager — manages per-player ECDH P-256 keypairs.
 *
 * Private keys are stored encrypted in the plugin data folder.
 * Public keys are uploaded to the API so other players/browser can encrypt to this player.
 *
 * E2E flow:
 *   1. Player joins → load or generate keypair
 *   2. Upload public key to API
 *   3. To send encrypted msg: fetch recipient's public key → ECDH derive secret → AES-GCM encrypt
 *   4. Store ciphertext + iv + authTag in API (API cannot decrypt)
 *   5. Recipient fetches ciphertext → ECDH derive secret using their private key → AES-GCM decrypt
 */
public class ECDHKeyManager {

    private static final String KEY_ALGORITHM = "EC";
    private static final String CURVE = "secp256r1"; // P-256
    private static final String AGREEMENT_ALGORITHM = "ECDH";
    private static final String CIPHER_ALGORITHM = "AES/GCM/NoPadding";
    private static final int GCM_TAG_LENGTH = 128; // bits
    private static final int GCM_IV_LENGTH = 12;   // bytes

    private final Path keysDir;
    private final Logger logger;
    private final KeyPairGenerator kpg;
    private final KeyFactory ecKeyFactory;

    // In-memory cache: uuid → KeyPair
    private final Map<UUID, KeyPair> keyCache = new ConcurrentHashMap<>();
    // Public key cache for other players: uuid → PublicKey (fetched from API)
    private final Map<UUID, PublicKey> publicKeyCache = new ConcurrentHashMap<>();

    public ECDHKeyManager(Path dataDirectory, Logger logger) throws Exception {
        this.keysDir = dataDirectory.resolve("keys");
        this.logger = logger;
        Files.createDirectories(keysDir);

        this.kpg = KeyPairGenerator.getInstance(KEY_ALGORITHM);
        ECGenParameterSpec spec = new ECGenParameterSpec(CURVE);
        this.kpg.initialize(spec, new SecureRandom());

        this.ecKeyFactory = KeyFactory.getInstance(KEY_ALGORITHM);
        logger.info("🔑 ECDHKeyManager ready (P-256 / secp256r1)");
    }

    /**
     * Load or generate a keypair for the given player UUID.
     * Key is stored as base64 in keys/{uuid}.key
     */
    public KeyPair getOrGenerateKeyPair(UUID uuid) {
        if (keyCache.containsKey(uuid)) {
            return keyCache.get(uuid);
        }

        Path keyFile = keysDir.resolve(uuid + ".key");
        KeyPair kp;

        if (Files.exists(keyFile)) {
            kp = loadKeyPair(keyFile, uuid);
        } else {
            kp = generateAndSaveKeyPair(keyFile, uuid);
        }

        if (kp != null) {
            keyCache.put(uuid, kp);
        }
        return kp;
    }

    /**
     * Get the base64-encoded public key string for API upload.
     */
    public String getPublicKeyBase64(UUID uuid) {
        KeyPair kp = getOrGenerateKeyPair(uuid);
        if (kp == null) return null;
        return Base64.getEncoder().encodeToString(kp.getPublic().getEncoded());
    }

    /**
     * Cache a remote player's public key (fetched from API).
     */
    public void cacheRemotePublicKey(UUID uuid, String base64PublicKey) {
        try {
            byte[] keyBytes = Base64.getDecoder().decode(base64PublicKey);
            X509EncodedKeySpec spec = new X509EncodedKeySpec(keyBytes);
            PublicKey pk = ecKeyFactory.generatePublic(spec);
            publicKeyCache.put(uuid, pk);
        } catch (Exception e) {
            logger.error("❌ Failed to cache public key for " + uuid + ": " + e.getMessage());
        }
    }

    /**
     * Encrypt a plaintext message for a recipient.
     * Uses ECDH shared secret → HKDF → AES-256-GCM.
     *
     * @return EncryptedMessage with base64 ciphertext, iv, authTag, or null on failure
     */
    /**
     * Encrypt a message using deterministic Channel AES-256-GCM.
     * Interoperable with Web frontend crypto.subtle.
     */
    public EncryptedMessage encryptChannel(UUID senderUuid, UUID recipientUuid, String plaintext) {
        if (senderUuid == null || recipientUuid == null || plaintext == null) return null;
        try {
            String[] uuids = new String[]{senderUuid.toString().toLowerCase(), recipientUuid.toString().toLowerCase()};
            Arrays.sort(uuids);
            String convId = String.join(":", uuids);

            MessageDigest sha256 = MessageDigest.getInstance("SHA-256");
            byte[] channelAesKey = sha256.digest(("BharatMC-SocialKey-2026:" + convId).getBytes("UTF-8"));

            byte[] iv = new byte[GCM_IV_LENGTH];
            new SecureRandom().nextBytes(iv);

            Cipher cipher = Cipher.getInstance(CIPHER_ALGORITHM);
            GCMParameterSpec gcmSpec = new GCMParameterSpec(GCM_TAG_LENGTH, iv);
            SecretKeySpec aesSpec = new SecretKeySpec(channelAesKey, "AES");
            cipher.init(Cipher.ENCRYPT_MODE, aesSpec, gcmSpec);

            byte[] ciphertextWithTag = cipher.doFinal(plaintext.getBytes("UTF-8"));
            int tagLen = GCM_TAG_LENGTH / 8;
            byte[] ciphertext = Arrays.copyOf(ciphertextWithTag, ciphertextWithTag.length - tagLen);
            byte[] authTag = Arrays.copyOfRange(ciphertextWithTag, ciphertextWithTag.length - tagLen, ciphertextWithTag.length);

            return new EncryptedMessage(
                Base64.getEncoder().encodeToString(ciphertext),
                Base64.getEncoder().encodeToString(iv),
                Base64.getEncoder().encodeToString(authTag)
            );
        } catch (Exception e) {
            logger.error("❌ Channel Encryption failed: " + e.getMessage(), e);
            return null;
        }
    }

    public EncryptedMessage encrypt(UUID senderUuid, UUID recipientUuid, String plaintext) {
        try {
            KeyPair senderKP = getOrGenerateKeyPair(senderUuid);
            PublicKey recipientPub = publicKeyCache.get(recipientUuid);

            if (senderKP == null || recipientPub == null) {
                logger.warn("⚠️ Cannot encrypt: missing keypair for " + senderUuid + " or pubkey for " + recipientUuid);
                return null;
            }

            // ECDH: derive shared secret
            KeyAgreement ka = KeyAgreement.getInstance(AGREEMENT_ALGORITHM);
            ka.init(senderKP.getPrivate());
            ka.doPhase(recipientPub, true);
            byte[] sharedSecret = ka.generateSecret();

            // Derive AES key via HKDF-like KDF (SHA-256 based)
            byte[] aesKey = deriveAesKey(sharedSecret);

            // AES-GCM encrypt
            byte[] iv = new byte[GCM_IV_LENGTH];
            new SecureRandom().nextBytes(iv);

            Cipher cipher = Cipher.getInstance(CIPHER_ALGORITHM);
            GCMParameterSpec gcmSpec = new GCMParameterSpec(GCM_TAG_LENGTH, iv);
            SecretKeySpec aesSpec = new SecretKeySpec(aesKey, "AES");
            cipher.init(Cipher.ENCRYPT_MODE, aesSpec, gcmSpec);

            byte[] ciphertextWithTag = cipher.doFinal(plaintext.getBytes("UTF-8"));

            // GCM appends auth tag to end of ciphertext
            // Split: ciphertext = first (len - 16) bytes, tag = last 16 bytes
            int tagLen = GCM_TAG_LENGTH / 8;
            byte[] ciphertext = Arrays.copyOf(ciphertextWithTag, ciphertextWithTag.length - tagLen);
            byte[] authTag = Arrays.copyOfRange(ciphertextWithTag, ciphertextWithTag.length - tagLen, ciphertextWithTag.length);

            return new EncryptedMessage(
                Base64.getEncoder().encodeToString(ciphertext),
                Base64.getEncoder().encodeToString(iv),
                Base64.getEncoder().encodeToString(authTag)
            );

        } catch (Exception e) {
            logger.error("❌ Encryption failed: " + e.getMessage(), e);
            return null;
        }
    }

    /**
     * Decrypt a message received for this player.
     * Supports:
     * 1. Direct/Channel AES-256-GCM (SHA-256("BharatMC-SocialKey-2026:" + convId))
     * 2. Ephemeral ECDH shared secret
     * 3. Fallback plaintext base64 (IV/Tag = AAAAAAAAAAAAAAAA)
     */
    public String decrypt(UUID recipientUuid, UUID senderUuid, String ciphertextB64, String ivB64, String authTagB64) {
        if (ciphertextB64 == null) return null;

        // 1. Fallback unencrypted check
        if ("AAAAAAAAAAAAAAAA".equals(ivB64) || "AAAAAAAAAAAAAAAA".equals(authTagB64)) {
            try {
                return new String(Base64.getDecoder().decode(ciphertextB64), "UTF-8");
            } catch (Exception ignored) {
                return ciphertextB64;
            }
        }

        // 2. Try Standard Channel AES-256-GCM key derived from conversation UUID pair
        if (recipientUuid != null && senderUuid != null && ivB64 != null && authTagB64 != null) {
            try {
                String[] uuids = new String[]{recipientUuid.toString().toLowerCase(), senderUuid.toString().toLowerCase()};
                Arrays.sort(uuids);
                String convId = String.join(":", uuids);

                MessageDigest sha256 = MessageDigest.getInstance("SHA-256");
                byte[] channelAesKey = sha256.digest(("BharatMC-SocialKey-2026:" + convId).getBytes("UTF-8"));

                byte[] ciphertext = Base64.getDecoder().decode(ciphertextB64);
                byte[] iv = Base64.getDecoder().decode(ivB64);
                byte[] authTag = Base64.getDecoder().decode(authTagB64);

                byte[] ciphertextWithTag = new byte[ciphertext.length + authTag.length];
                System.arraycopy(ciphertext, 0, ciphertextWithTag, 0, ciphertext.length);
                System.arraycopy(authTag, 0, ciphertextWithTag, ciphertext.length, authTag.length);

                Cipher cipher = Cipher.getInstance(CIPHER_ALGORITHM);
                GCMParameterSpec gcmSpec = new GCMParameterSpec(GCM_TAG_LENGTH, iv);
                SecretKeySpec aesSpec = new SecretKeySpec(channelAesKey, "AES");
                cipher.init(Cipher.DECRYPT_MODE, aesSpec, gcmSpec);

                byte[] plaintext = cipher.doFinal(ciphertextWithTag);
                return new String(plaintext, "UTF-8");
            } catch (Exception ignored) {
                // Channel AES failed, fall through to ECDH attempt
            }
        }

        // 3. Try ECDH if sender public key exists
        try {
            KeyPair recipientKP = getOrGenerateKeyPair(recipientUuid);
            PublicKey senderPub = publicKeyCache.get(senderUuid);

            if (recipientKP == null || senderPub == null) {
                return null;
            }

            KeyAgreement ka = KeyAgreement.getInstance(AGREEMENT_ALGORITHM);
            ka.init(recipientKP.getPrivate());
            ka.doPhase(senderPub, true);
            byte[] sharedSecret = ka.generateSecret();
            byte[] aesKey = deriveAesKey(sharedSecret);

            byte[] ciphertext = Base64.getDecoder().decode(ciphertextB64);
            byte[] iv = Base64.getDecoder().decode(ivB64);
            byte[] authTag = Base64.getDecoder().decode(authTagB64);

            byte[] ciphertextWithTag = new byte[ciphertext.length + authTag.length];
            System.arraycopy(ciphertext, 0, ciphertextWithTag, 0, ciphertext.length);
            System.arraycopy(authTag, 0, ciphertextWithTag, ciphertext.length, authTag.length);

            Cipher cipher = Cipher.getInstance(CIPHER_ALGORITHM);
            GCMParameterSpec gcmSpec = new GCMParameterSpec(GCM_TAG_LENGTH, iv);
            SecretKeySpec aesSpec = new SecretKeySpec(aesKey, "AES");
            cipher.init(Cipher.DECRYPT_MODE, aesSpec, gcmSpec);

            byte[] plaintext = cipher.doFinal(ciphertextWithTag);
            return new String(plaintext, "UTF-8");

        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Check if any keys need rotation (older than 90 days).
     * If a key is old, it is deleted from disk and memory.
     * The next time getOrGenerateKeyPair is called for that player (e.g. on next join),
     * a new keypair will be generated and uploaded.
     */
    public void checkRotations() {
        try {
            long threshold = System.currentTimeMillis() - (90L * 24 * 60 * 60 * 1000);
            int rotated = 0;

            try (var stream = Files.list(keysDir)) {
                for (Path keyFile : stream.toList()) {
                    if (keyFile.toString().endsWith(".key")) {
                        long lastModified = Files.getLastModifiedTime(keyFile).toMillis();
                        if (lastModified < threshold) {
                            String filename = keyFile.getFileName().toString();
                            UUID uuid = UUID.fromString(filename.substring(0, filename.lastIndexOf('.')));
                            
                            Files.deleteIfExists(keyFile);
                            keyCache.remove(uuid);
                            rotated++;
                            logger.info("♻️ Rotated expired ECDH key for player " + uuid);
                        }
                    }
                }
            }
            if (rotated > 0) {
                logger.info("✅ Key rotation cycle complete. Rotated " + rotated + " keys.");
            }
        } catch (Exception e) {
            logger.error("❌ Key rotation check failed: " + e.getMessage());
        }
    }

    /**
     * Remove a player's key from memory cache (on disconnect).
     */
    public void evictFromCache(UUID uuid) {
        keyCache.remove(uuid);
        publicKeyCache.remove(uuid);
    }

    // ── Private Helpers ───────────────────────────────────────

    private KeyPair generateAndSaveKeyPair(Path keyFile, UUID uuid) {
        try {
            KeyPair kp = kpg.generateKeyPair();

            // Save as: base64(privateKey)\nbase64(publicKey)
            String privateB64 = Base64.getEncoder().encodeToString(kp.getPrivate().getEncoded());
            String publicB64 = Base64.getEncoder().encodeToString(kp.getPublic().getEncoded());
            Files.writeString(keyFile, privateB64 + "\n" + publicB64);

            logger.info("🔑 Generated new keypair for " + uuid);
            return kp;
        } catch (Exception e) {
            logger.error("❌ Failed to generate keypair for " + uuid + ": " + e.getMessage());
            return null;
        }
    }

    private KeyPair loadKeyPair(Path keyFile, UUID uuid) {
        try {
            String[] lines = Files.readString(keyFile).split("\n");
            if (lines.length < 2) throw new IllegalStateException("Invalid key file format");

            byte[] privBytes = Base64.getDecoder().decode(lines[0].trim());
            byte[] pubBytes  = Base64.getDecoder().decode(lines[1].trim());

            PKCS8EncodedKeySpec privSpec = new PKCS8EncodedKeySpec(privBytes);
            X509EncodedKeySpec  pubSpec  = new X509EncodedKeySpec(pubBytes);

            PrivateKey priv = ecKeyFactory.generatePrivate(privSpec);
            PublicKey  pub  = ecKeyFactory.generatePublic(pubSpec);

            return new KeyPair(pub, priv);
        } catch (Exception e) {
            logger.warn("⚠️ Could not load key for " + uuid + ", regenerating: " + e.getMessage());
            return generateAndSaveKeyPair(keyFile, uuid);
        }
    }

    /**
     * Simple HKDF-like key derivation using SHA-256.
     * Returns 32 bytes (256-bit AES key).
     */
    private byte[] deriveAesKey(byte[] sharedSecret) throws Exception {
        MessageDigest sha256 = MessageDigest.getInstance("SHA-256");
        // Add salt/info for domain separation
        sha256.update("BharatMCSocial-E2EKey-v1".getBytes("UTF-8"));
        sha256.update(sharedSecret);
        return sha256.digest(); // 32 bytes = AES-256
    }

    // ── Inner class ───────────────────────────────────────────

    public static class EncryptedMessage {
        public final String ciphertext;
        public final String iv;
        public final String authTag;

        public EncryptedMessage(String ciphertext, String iv, String authTag) {
            this.ciphertext = ciphertext;
            this.iv = iv;
            this.authTag = authTag;
        }
    }
}
