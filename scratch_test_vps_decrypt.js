const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const path = require('path');

async function main() {
  const ssh = new NodeSSH();
  const keyPath = path.join(process.env.USERPROFILE, '.ssh', 'id_ed25519');
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    privateKeyPath: keyPath,
    port: 22
  });

  const script = `
const crypto = require('crypto');
const { PrismaClient } = require('@prisma/client');
const prisma = new PrismaClient();
require('dotenv').config();

async function run() {
  const masterSecret = process.env.GIFT_CARD_SECRET || process.env.JWT_SECRET || 'fallback_gift_secret_bmc_99';
  console.log('HAS GIFT_CARD_SECRET:', !!process.env.GIFT_CARD_SECRET);
  console.log('HAS JWT_SECRET:', !!process.env.JWT_SECRET);

  const order128 = await prisma.orders.findUnique({ where: { id: 128 } });
  const p = typeof order128.products === 'string' ? JSON.parse(order128.products) : order128.products;
  const p0 = Array.isArray(p) ? p[0] : p;
  const expectedHash = p0.claim_token_hash;
  const encryptedCode = p0.encrypted_code;

  console.log('Encrypted code:', encryptedCode);
  const [ivHex, tagHex, encHex] = encryptedCode.split(':');
  const encKey = crypto.createHmac('sha256', masterSecret).update(expectedHash).digest();
  try {
    const decipher = crypto.createDecipheriv('aes-256-gcm', encKey, Buffer.from(ivHex, 'hex'));
    decipher.setAuthTag(Buffer.from(tagHex, 'hex'));
    let dec = decipher.update(encHex, 'hex', 'utf8');
    dec += decipher.final('utf8');
    console.log('DECRYPTED CODE FOR 128:', dec);
  } catch (e) {
    console.error('Decryption failed on VPS:', e.message);
  }

  const order127 = await prisma.orders.findUnique({ where: { id: 127 } });
  const p127 = typeof order127.products === 'string' ? JSON.parse(order127.products) : order127.products;
  const p127_0 = Array.isArray(p127) ? p127[0] : p127;
  const expectedHash127 = p127_0.claim_token_hash;
  const [iv127, tag127, enc127] = p127_0.encrypted_code.split(':');
  const encKey127 = crypto.createHmac('sha256', masterSecret).update(expectedHash127).digest();
  try {
    const decipher = crypto.createDecipheriv('aes-256-gcm', encKey127, Buffer.from(iv127, 'hex'));
    decipher.setAuthTag(Buffer.from(tag127, 'hex'));
    let dec = decipher.update(enc127, 'hex', 'utf8');
    dec += decipher.final('utf8');
    console.log('DECRYPTED CODE FOR 127:', dec);
  } catch (e) {
    console.error('Decryption 127 failed on VPS:', e.message);
  }
}
run().finally(() => prisma.$disconnect());
`;

  const res = await ssh.execCommand(`node -e '${script.replace(/'/g, "'\\''")}'`, { cwd: '/var/www/bharatmc-backend/backend' });
  console.log("STDOUT:\n", res.stdout);
  console.log("STDERR:\n", res.stderr);
  ssh.dispose();
}

main().catch(console.error);
