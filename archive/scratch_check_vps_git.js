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

  const res1 = await ssh.execCommand('git -C /var/www/bharatmc-backend log -n 1 --oneline');
  console.log('VPS Backend git log:', res1.stdout);

  const res2 = await ssh.execCommand('grep -n "effectiveTargetType" /var/www/bharatmc-backend/backend/controllers/luckpermsController.ts');
  console.log('grep effectiveTargetType:', res2.stdout);

  ssh.dispose();
}

test().catch(console.error);
