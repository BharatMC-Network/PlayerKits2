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

  const res = await ssh.execCommand(`curl -s https://bharatmc.net/ | grep -o 'assets/js/index-[^.]*\\.js'`);
  console.log('LIVE HTTPS HTML SCRIPT:', res.stdout || res.stderr);

  ssh.dispose();
}

main().catch(console.error);
