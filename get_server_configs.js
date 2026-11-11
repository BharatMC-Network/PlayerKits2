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

  const cmd = `node -e '
const { PrismaClient } = require("@prisma/client");
const prisma = new PrismaClient();
async function run() {
  const configs = await prisma.discord_server_configs.findMany();
  console.log("SERVER_CONFIGS:", JSON.stringify(configs, null, 2));
}
run().finally(() => prisma.$disconnect());
'`;

  const res = await ssh.execCommand(cmd, { cwd: '/var/www/bharatmc-backend/backend' });
  console.log('STDOUT:\n', res.stdout);
  if (res.stderr) console.log('STDERR:\n', res.stderr);
  ssh.dispose();
}
main();
