const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const path = require('path');
async function run() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    privateKeyPath: path.join(process.env.USERPROFILE, '.ssh', 'id_ed25519'),
    port: 22
  });
  console.log('1. Backend logs:');
  const backendLogs = await ssh.execCommand('pm2 logs bmc-backend --lines 40 --nostream');
  console.log(backendLogs.stdout || backendLogs.stderr);

  console.log('2. Listening sockets:');
  const ss = await ssh.execCommand('ss -tulpn');
  console.log(ss.stdout);

  ssh.dispose();
}
run().catch(console.error);

