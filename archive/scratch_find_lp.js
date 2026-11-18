const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const path = require('path');

async function test() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    privateKeyPath: path.join(process.env.USERPROFILE, '.ssh', 'id_ed25519'),
    port: 22
  });

  const res1 = await ssh.execCommand('find /home /var -name "luckperms.conf" 2>/dev/null; find /home /var -name "LuckPerms" -type d 2>/dev/null');
  console.log('--- LUCKPERMS DIRS / CONFS ---');
  console.log(res1.stdout);

  ssh.dispose();
}

test().catch(console.error);
