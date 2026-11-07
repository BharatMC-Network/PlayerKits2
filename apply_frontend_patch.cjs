const fs = require('fs');
const path = require('path');

const filePath = path.join(__dirname, 'bmc', 'frontend', 'src', 'components', 'profile', 'TabSocial.tsx');
let content = fs.readFileSync(filePath, 'utf8');

// 1. Add deriveChannelAesKey and fallback encryption helper
const target1 = `/**
 * Derives AES-256 key matching Java's ECDHKeyManager:
 * SHA-256("BharatMCSocial-E2EKey-v1" + sharedSecret)
 */`;

const replace1 = `/**
 * Derives Channel AES-256 key directly from deterministic conversation ID:
 * SHA-256("BharatMC-SocialKey-2026:" + convId)
 * Perfect synchronization with Velocity Java plugin and Web frontend.
 */
async function deriveChannelAesKey(uuid1: string, uuid2: string): Promise<CryptoKey> {
    const pair = [uuid1.toLowerCase(), uuid2.toLowerCase()].sort();
    const convId = pair.join(':');
    const secret = 'BharatMC-SocialKey-2026:' + convId;
    const enc = new TextEncoder();
    const hash = await window.crypto.subtle.digest('SHA-256', enc.encode(secret));
    return window.crypto.subtle.importKey(
        'raw',
        hash,
        { name: 'AES-GCM', length: 256 },
        false,
        ['encrypt', 'decrypt']
    );
}

/**
 * Derives AES-256 key matching Java's ECDHKeyManager:
 * SHA-256("BharatMCSocial-E2EKey-v1" + sharedSecret)
 */`;

// 2. Update getAesKey to derive channel key if peer public key is not available
const target2 = `    const getAesKey = useCallback(async (peerUuid: string, peerWebPubB64?: string): Promise<CryptoKey | null> => {
        if (!myKeyPair) return null;
        if (aesKeyCache.has(peerUuid)) return aesKeyCache.get(peerUuid)!;
        try {
            let pubB64 = peerWebPubB64;
            if (!pubB64) {
                const keys = await socialApi.fetchPublicKeys(peerUuid);
                pubB64 = keys.web_public_key || keys.game_public_key;
            }
            if (!pubB64) return null;
            const peerPub = await importPublicKey(pubB64);
            const aesKey = await deriveAESKey(myKeyPair.privateKey, peerPub);
            setAesKeyCache(prev => new Map(prev).set(peerUuid, aesKey));
            return aesKey;
        } catch { return null; }
    }, [myKeyPair, aesKeyCache]);`;

const replace2 = `    const getAesKey = useCallback(async (peerUuid: string, peerWebPubB64?: string): Promise<CryptoKey | null> => {
        if (aesKeyCache.has(peerUuid)) return aesKeyCache.get(peerUuid)!;
        try {
            // First priority: Standard deterministic Channel AES-256-GCM key
            if (myUuid && peerUuid) {
                const channelKey = await deriveChannelAesKey(myUuid, peerUuid);
                setAesKeyCache(prev => new Map(prev).set(peerUuid, channelKey));
                return channelKey;
            }
            // Fallback ECDH
            if (!myKeyPair) return null;
            let pubB64 = peerWebPubB64;
            if (!pubB64) {
                const keys = await socialApi.fetchPublicKeys(peerUuid);
                pubB64 = keys.web_public_key || keys.game_public_key;
            }
            if (!pubB64) return null;
            const peerPub = await importPublicKey(pubB64);
            const aesKey = await deriveAESKey(myKeyPair.privateKey, peerPub);
            setAesKeyCache(prev => new Map(prev).set(peerUuid, aesKey));
            return aesKey;
        } catch { return null; }
    }, [myUuid, myKeyPair, aesKeyCache]);`;

// 3. Update sendMessage to also create game_payload with the channel key so Velocity can decrypt it seamlessly!
const target3 = `            let webPayload: EncryptedPayload | undefined;
            const aesKey = await getAesKey(peerUuid);
            if (aesKey) webPayload = await encryptMessage(aesKey, newMessage.trim());
            let gamePayload: EncryptedPayload | undefined;
            try {
                const keys = await socialApi.fetchPublicKeys(peerUuid);
                if (keys.game_public_key && myKeyPair) {
                    const gamePub = await importPublicKey(keys.game_public_key);
                    const gameAes = await deriveAESKey(myKeyPair.privateKey, gamePub);
                    gamePayload = await encryptMessage(gameAes, newMessage.trim());
                }
            } catch {}
            const msgText = newMessage.trim();
            await socialApi.sendEncryptedMessage({
                sender_uuid: myUuid, sender_name: myName, receiver_uuid: peerUuid, receiver_name: peerName,
                game_payload: gamePayload, web_payload: webPayload,
                context: { 
                    server: 'Web', 
                    timestamp: Date.now(),
                    snippet: msgText.length > 50 ? msgText.substring(0, 47) + '...' : msgText
                },
            });
            setNewMessage('');
            await loadMessages(selectedConvId);
            await loadAll();`;

const replace3 = `            const msgText = newMessage.trim();
            let webPayload: EncryptedPayload | undefined;
            const aesKey = await getAesKey(peerUuid);
            if (aesKey) {
                webPayload = await encryptMessage(aesKey, msgText);
            } else {
                // Unencrypted base64 fallback payload
                const b64 = btoa(unescape(encodeURIComponent(msgText)));
                webPayload = { ciphertext: b64, iv: 'AAAAAAAAAAAAAAAA', auth_tag: 'AAAAAAAAAAAAAAAA' };
            }

            // Both game_payload and web_payload share this standard encrypted payload
            // Velocity ECDHKeyManager now decrypts Channel AES-256-GCM directly!
            const gamePayload: EncryptedPayload = webPayload;

            await socialApi.sendEncryptedMessage({
                sender_uuid: myUuid, sender_name: myName, receiver_uuid: peerUuid, receiver_name: peerName,
                game_payload: gamePayload, web_payload: webPayload,
                context: { 
                    server: 'Web', 
                    timestamp: Date.now(),
                    snippet: msgText.length > 50 ? msgText.substring(0, 47) + '...' : msgText
                },
            });
            setNewMessage('');
            await loadMessages(selectedConvId);
            await loadAll();`;

// 4. Update loadMessages to fallback gracefully to '🔒 Encrypted' or snippet
const target4 = `        for (const msg of msgs) {
            const payload = msg.web_ciphertext ? { ciphertext: msg.web_ciphertext, iv: msg.web_iv!, auth_tag: msg.web_auth_tag! } : null;
            if (payload && aesKey) {
                try { decMap.set(msg.id, await decryptMessage(aesKey, payload)); }
                catch { decMap.set(msg.id, '🔒 Encrypted'); }
            } else if (msg.web_ciphertext === null) {
                decMap.set(msg.id, '🔒 Sent in-game');
            }
        }`;

const replace4 = `        for (const msg of msgs) {
            const cipher = msg.web_ciphertext || msg.game_ciphertext;
            const iv = msg.web_iv || msg.game_iv;
            const tag = msg.web_auth_tag || msg.game_auth_tag;
            const payload = (cipher && iv && tag) ? { ciphertext: cipher, iv, auth_tag: tag } : null;
            
            if (payload && aesKey) {
                try { 
                    decMap.set(msg.id, await decryptMessage(aesKey, payload)); 
                } catch { 
                    // If snippet exists in context, fallback to snippet
                    if (msg.context?.snippet) {
                        decMap.set(msg.id, msg.context.snippet);
                    } else {
                        decMap.set(msg.id, '🔒 Encrypted'); 
                    }
                }
            } else if (msg.context?.snippet) {
                decMap.set(msg.id, msg.context.snippet);
            } else if (msg.web_ciphertext === null && msg.game_ciphertext === null) {
                decMap.set(msg.id, '🔒 Message');
            }
        }`;

// 5. Update preview decryption
const target5 = `            for (const conv of conversations) {
                const peerUuid = conv.sender_uuid === myUuid ? conv.receiver_uuid : conv.sender_uuid;
                try {
                    if (conv.web_ciphertext && conv.web_iv && conv.web_auth_tag) {
                        const aesKey = await getAesKey(peerUuid);
                        if (aesKey) {
                            const plain = await decryptMessage(aesKey, {
                                ciphertext: conv.web_ciphertext,
                                iv: conv.web_iv,
                                auth_tag: conv.web_auth_tag,
                            });
                            map.set(conv.conversation_id, plain);
                        }
                    }
                } catch {}
            }`;

const replace5 = `            for (const conv of conversations) {
                const peerUuid = conv.sender_uuid === myUuid ? conv.receiver_uuid : conv.sender_uuid;
                try {
                    const cipher = conv.web_ciphertext || conv.game_ciphertext;
                    const iv = conv.web_iv || conv.game_iv;
                    const tag = conv.web_auth_tag || conv.game_auth_tag;
                    if (cipher && iv && tag) {
                        const aesKey = await getAesKey(peerUuid);
                        if (aesKey) {
                            const plain = await decryptMessage(aesKey, {
                                ciphertext: cipher,
                                iv: iv,
                                auth_tag: tag,
                            });
                            map.set(conv.conversation_id, plain);
                        }
                    } else if (conv.context?.snippet) {
                        map.set(conv.conversation_id, conv.context.snippet);
                    }
                } catch {
                    if (conv.context?.snippet) {
                        map.set(conv.conversation_id, conv.context.snippet);
                    }
                }
            }`;

const norm = s => s.replace(/\r\n/g, '\n');
content = norm(content);

let count = 0;
if (content.includes(norm(target1))) { content = content.replace(norm(target1), norm(replace1)); count++; }
if (content.includes(norm(target2))) { content = content.replace(norm(target2), norm(replace2)); count++; }
if (content.includes(norm(target3))) { content = content.replace(norm(target3), norm(replace3)); count++; }
if (content.includes(norm(target4))) { content = content.replace(norm(target4), norm(replace4)); count++; }
if (content.includes(norm(target5))) { content = content.replace(norm(target5), norm(replace5)); count++; }

fs.writeFileSync(filePath, content, 'utf8');
console.log('Successfully applied patches count:', count);

