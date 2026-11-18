const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const path = require('path');

async function test() {
  const ssh = new NodeSSH();
  const keyPath = path.join(process.env.USERPROFILE, '.ssh', 'id_ed25519');
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    privateKeyPath: keyPath,
    port: 22
  });

  const cmd = `node -e "
    const { PrismaClient } = require('./backend/node_modules/@prisma/client');
    const prisma = new PrismaClient();
    async function r() {
      const s = await prisma.system_settings.findMany({
        where: { category: 'staff_recruitment' }
      });
      console.log('staff_recruitment settings in DB:', s);
      await prisma.\\$disconnect();
    }
    r();
  "`;

  let res = await ssh.execCommand(cmd, { cwd: '/var/www/bharatmc-backend' });
  console.log(res.stdout || res.stderr);

  ssh.dispose();
}
test().catch(console.error);
