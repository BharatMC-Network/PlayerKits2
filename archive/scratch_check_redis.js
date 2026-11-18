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

  const res = await ssh.execCommand('grep -E "^bind|^port|^requirepass" /etc/redis/redis.conf');
  console.log('--- REDIS CONFIG ON VPS ---');
  console.log(res.stdout);

  const res2 = await ssh.execCommand('redis-cli ping');
  console.log('--- REDIS PING ---', res2.stdout);

  ssh.dispose();
}

test().catch(console.error);

