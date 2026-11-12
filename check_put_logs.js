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

  const res = await ssh.execCommand(`grep -i "PUT /admin/creator/settings" /root/.pm2/logs/bmc-backend-out.log | tail -n 20`);
  console.log('PUT LOGS:');
  console.log(res.stdout || res.stderr);

  ssh.dispose();
}

main().catch(console.error);
