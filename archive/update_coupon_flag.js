const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const path = require('path');

async function main() {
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
async function run() {
  const updated = await prisma.coupons.update({
    where: { code: "OFF15" },
    data: { first_time_user_only: false }
  });
  console.log("UPDATED COUPON:", updated.code, "first_time_user_only =", updated.first_time_user_only);
}
run().finally(() => prisma.$disconnect());
'`;

  const res = await ssh.execCommand(cmd, { cwd: '/var/www/bharatmc-backend/backend' });
  console.log('STDOUT:', res.stdout);
  console.log('STDERR:', res.stderr);
  ssh.dispose();
}

main().catch(console.error);
