const crypto = require('crypto');

// 1. Generate EC key pair (P-256) like Java and Browser
const alice = crypto.generateKeyPairSync('ec', { namedCurve: 'prime256v1' });
const bob = crypto.generateKeyPairSync('ec', { namedCurve: 'prime256v1' });

// Java logic:
const ecdhBob = crypto.createECDH('prime256v1');
// compute shared secret
const aliceShared = crypto.diffieHellman({
    privateKey: alice.privateKey,
    publicKey: bob.publicKey
});

// Java deriveAesKey:
const sha256 = crypto.createHash('sha256');
sha256.update(Buffer.from('BharatMCSocial-E2EKey-v1', 'utf8'));
sha256.update(aliceShared);
const aesKeyJava = sha256.digest();

// Java encrypt:
const iv = crypto.randomBytes(12);
const cipher = crypto.createCipheriv('aes-256-gcm', aesKeyJava, iv);
let ct = cipher.update('Hello from Java!', 'utf8');
ct = Buffer.concat([ct, cipher.final()]);
const tag = cipher.getAuthTag();

console.log('Plaintext:', 'Hello from Java!');
console.log('Ciphertext b64:', ct.toString('base64'));
console.log('IV b64:', iv.toString('base64'));
console.log('Tag b64:', tag.toString('base64'));

// Bob decrypt in JS using matching derivation:
const bobShared = crypto.diffieHellman({
    privateKey: bob.privateKey,
    publicKey: alice.publicKey
});
const sha256Bob = crypto.createHash('sha256');
sha256Bob.update(Buffer.from('BharatMCSocial-E2EKey-v1', 'utf8'));
sha256Bob.update(bobShared);
const aesKeyBob = sha256Bob.digest();

const decipher = crypto.createDecipheriv('aes-256-gcm', aesKeyBob, iv);
decipher.setAuthTag(tag);
let decrypted = decipher.update(ct, null, 'utf8');
decrypted += decipher.final('utf8');
console.log('Decrypted successfully:', decrypted);

