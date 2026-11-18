const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const path = require('path');

async function query() {
  const ssh = new NodeSSH();
  const keyPath = path.join(process.env.USERPROFILE, '.ssh', 'id_ed25519');
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    privateKeyPath: keyPath,
    port: 22
  });

  const res = await ssh.execCommand('sudo -u postgres psql -d bharatmc_main -c "SELECT * FROM forum_bookmarks LIMIT 5;"');
  console.log(res.stdout || res.stderr);

  ssh.dispose();
}

query().catch(console.error);
