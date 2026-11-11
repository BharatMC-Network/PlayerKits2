const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const path = require('path');

async function testLot() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    privateKeyPath: path.join(process.env.USERPROFILE, '.ssh', 'id_ed25519'),
    port: 22
  });

  const cmd = `node -e '
const { PrismaClient } = require("@prisma/client");
const prisma = new PrismaClient();
async function testInsert() {
  const lot = await prisma.wallet_coin_lots.create({
    data: {
      user_id: 69,
      lot_type: "PURCHASED",
      initial_coins: 100n,
      remaining_coins: 100n,
      reserved_coins: 0n,
      source_reference_type: "TEST",
      source_reference_id: "test-1"
    }
  });
  console.log("SUCCESS INSERT LOT:", lot.id);
  await prisma.wallet_coin_lots.delete({ where: { id: lot.id } });
  console.log("CLEANED UP TEST LOT");
}
testInsert().finally(() => prisma.$disconnect());
'`;

  const res = await ssh.execCommand(cmd, { cwd: '/var/www/bharatmc-backend/backend' });
  console.log('OUTPUT:', res.stdout || res.stderr);

  ssh.dispose();
}

testLot().catch(console.error);
