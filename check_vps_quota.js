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

  const res = await ssh.execCommand(`grep -o 'Video Quota Progress[^<]*' /var/www/bharatmc-backend/frontend/dist/assets/js/UserProfilePage-*.js`);
  console.log('DIST MATCHES:');
  console.log(res.stdout || res.stderr);

  const res2 = await ssh.execCommand(`pm2 status`);
  console.log('PM2 STATUS:');
  console.log(res2.stdout || res2.stderr);

  ssh.dispose();
}

main().catch(console.error);
