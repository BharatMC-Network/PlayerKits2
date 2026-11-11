const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const path = require('path');

async function main() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    privateKeyPath: path.join(process.env.USERPROFILE, '.ssh', 'id_ed25519')
  });

  const script = `
const { PrismaClient } = require("/var/www/bharatmc-backend/backend/node_modules/@prisma/client");
const prisma = new PrismaClient();
async function run() {
  const receipts = await prisma.$queryRawUnsafe("SELECT * FROM bmc_executed_receipts LIMIT 10");
  console.log("RECEIPTS:", receipts);
}
run().finally(() => prisma.$disconnect());
`;

  await ssh.execCommand('cat << \'EOF\' > /tmp/check_receipts.js\n' + script + '\nEOF\n');
  const res = await ssh.execCommand('node /tmp/check_receipts.js', { cwd: '/var/www/bharatmc-backend/backend' });
  console.log(res.stdout);
  if (res.stderr) console.error(res.stderr);
  process.exit(0);
}
main().catch(console.error);
