const crypto = require('crypto');

// Let's test the database ciphertext for MSG 3!
// MSG 3:
// sender_name: RoizPlayz (7895b490-318f-43db-9f1c-5e7d9d786558)
// receiver_name: brdShado (dbfb788c-e78a-343f-ba34-9f3db55129c0)
// web_ciphertext: 7jIf07p9
// web_iv: VAB5p48lhVI9gB0b
// web_auth_tag: g2sCSQnMT0hr7Bc1KvYg0Q==
//
// In Java MessageRouter.java:
// UUID tempWebUuid = UUID.nameUUIDFromBytes(("web:" + finalRecipientUuid).getBytes());
// keyManager.cacheRemotePublicKey(tempWebUuid, keys.get("web_public_key").getAsString());
// webEncrypted = keyManager.encrypt(senderUuid, tempWebUuid, plaintext);
//
// notice:
// senderKP = getOrGenerateKeyPair(senderUuid); // RoizPlayz GAME keypair in Velocity
// recipientPub = recipient's web_public_key (brdShado's web public key)
// sharedSecret = ECDH(RoizPlayz's GAME private key, brdShado's WEB public key)
// aesKey = deriveAesKey(sharedSecret) // SHA-256("BharatMCSocial-E2EKey-v1" + sharedSecret)
//
// And on the browser:
// brdShado is logged into the browser.
// brdShado's browser has brdShado's WEB private key!
// Who sent the message? RoizPlayz!
// Which key of RoizPlayz was used to encrypt it? RoizPlayz's GAME key!
// So to decrypt it, brdShado's browser must compute:
// sharedSecret = ECDH(brdShado's WEB private key, RoizPlayz's GAME public key)
// aesKey = deriveAesKey(sharedSecret)
// And then AES-GCM decrypt!

console.log("Mathematically:");
console.log("ECDH(A_priv, B_pub) === ECDH(B_priv, A_pub)");
console.log("Here: A = RoizPlayz (Game), B = brdShado (Web)");
console.log("Roiz encrypted using: ECDH(Roiz_Game_priv, brdShado_Web_pub)");
console.log("brdShado web can decrypt using: ECDH(brdShado_Web_priv, Roiz_Game_pub)");

