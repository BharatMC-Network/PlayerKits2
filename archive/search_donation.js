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

  const cmd = `grep -rn "NEW DONATION" /home /root /var/www /srv 2>/dev/null | head -n 30`;
  const res = await ssh.execCommand(cmd);
  console.log('--- Search Results ---');
  console.log(res.stdout);

  ssh.dispose();
}

main().catch(console.error);
