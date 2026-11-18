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

  console.log('1. Pulling latest frontend and backend code on VPS...');
  let res = await ssh.execCommand('cd /var/www/bharatmc-backend && git fetch origin main && git reset --hard origin/main');
  console.log(res.stdout);

  console.log('2. Building production frontend bundle on VPS...');
  res = await ssh.execCommand('cd /var/www/bharatmc-backend/frontend && NODE_OPTIONS="--max-old-space-size=4096" npm run build');
  console.log(res.stdout || res.stderr);

  console.log('3. Restarting PM2 bmc-frontend & bmc-backend...');
  res = await ssh.execCommand('pm2 restart bmc-frontend bmc-backend');
  console.log(res.stdout);

  ssh.dispose();
  console.log('✅ VPS Deployment Completed Successfully!');
}

main().catch(console.error);

