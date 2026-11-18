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

  console.log('--- TEST 1: CURL FROM VPS TO 157.15.98.189:443 ---');
  let res = await ssh.execCommand('curl -w "\nTime: %{time_total}s\n" -s -o /dev/null -k -H "Host: bharatmc.net" https://157.15.98.189/');
  console.log(res.stdout);

  console.log('--- TEST 2: CURL FROM VPS VIA CLOUDFLARE PUBLIC IP ---');
  res = await ssh.execCommand('curl -w "\nTime: %{time_total}s\n" -s -o /dev/null https://bharatmc.net/');
  console.log(res.stdout);

  ssh.dispose();
}

run().catch(console.error);
