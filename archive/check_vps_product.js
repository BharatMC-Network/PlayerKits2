const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const path = require('path');

async function main() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    privateKeyPath: path.join(process.env.USERPROFILE, '.ssh', 'id_ed25519'),
    port: 22
  });

  const res = await ssh.execCommand('ps aux | grep java');
  console.log('Java processes:', res.stdout);
  console.log('Result:', res.stdout || res.stderr);

  ssh.dispose();
}

main().catch(console.error);
