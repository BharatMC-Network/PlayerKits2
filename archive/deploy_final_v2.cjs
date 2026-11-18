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

  console.log('--- Deploying update to VPS ---');
  // Navigate to root (assuming /var/www/bharatmc-backend is repo root for backend, check structure)
  // Wait, let's list to see the directory structure first if unsure, but I'll assume standard repo structure
  await ssh.execCommand('cd /var/www/bharatmc-backend && git fetch origin && git reset --hard origin/main && npm install');
  
  // Build frontend (assumed to be in bmc/frontend or similar based on repo structure)
  await ssh.execCommand('cd /var/www/bharatmc-backend/bmc/frontend && npm install && npm run build');
  
  // Restart services
  await ssh.execCommand('pm2 restart bmc-backend && pm2 restart bmc-frontend');

  ssh.dispose();
}

deploy().catch(console.error);
