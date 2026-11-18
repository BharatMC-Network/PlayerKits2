const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const path = require('path');

async function deploy() {
  const ssh = new NodeSSH();
  const keyPath = path.join(process.env.USERPROFILE, '.ssh', 'id_ed25519');
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    privateKeyPath: keyPath,
    port: 22
  });

  console.log('--- Deploying to VPS ---');
  await ssh.execCommand('cd /var/www/bharatmc-backend && git fetch origin && git reset --hard origin/main && npm install && npx prisma generate && pm2 restart bmc-backend');

  ssh.dispose();
}

deploy().catch(console.error);
