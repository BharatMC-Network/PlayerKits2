const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const path = require('path');

async function getChangelogsCategory() {
  const ssh = new NodeSSH();
  const keyPath = path.join(process.env.USERPROFILE, '.ssh', 'id_ed25519');
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    privateKeyPath: keyPath,
    port: 22
  });

  const res = await ssh.execCommand('sudo -u postgres psql -d bharatmc_main -t -c "SELECT id, name, slug FROM forum_categories WHERE name ILIKE \'%Changelogs%\';"');
  console.log(res.stdout || res.stderr);

  ssh.dispose();
}

getChangelogsCategory().catch(console.error);
