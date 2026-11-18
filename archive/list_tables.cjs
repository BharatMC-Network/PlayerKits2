const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const path = require('path');

async function listTables() {
  const ssh = new NodeSSH();
  const keyPath = path.join(process.env.USERPROFILE, '.ssh', 'id_ed25519');
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    privateKeyPath: keyPath,
    port: 22
  });

  const res = await ssh.execCommand('sudo -u postgres psql -d bharatmc_main -t -c "\\dt"');
  console.log(res.stdout || res.stderr);

  ssh.dispose();
}

listTables().catch(console.error);
