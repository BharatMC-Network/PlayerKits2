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
const { PrismaClient } = require("@prisma/client");
const prisma = new PrismaClient();
async function run() {
  const order128 = await prisma.orders.findUnique({ where: { id: 128 } });
  console.log("ORDER 128:", JSON.stringify(order128, null, 2));

  const order127 = await prisma.orders.findUnique({ where: { id: 127 } });
  console.log("ORDER 127:", JSON.stringify(order127, null, 2));
}
run().finally(() => prisma.$disconnect());
`;

  const res = await ssh.execCommand(`node -e '${script.replace(/'/g, "'\\''")}'`, { cwd: '/var/www/bharatmc-backend/backend' });
  console.log("STDOUT:\n", res.stdout);
  console.log("STDERR:\n", res.stderr);
  ssh.dispose();
}

main().catch(console.error);
