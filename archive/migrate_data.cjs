const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const path = require('path');

async function migrate() {
  const ssh = new NodeSSH();
  const keyPath = path.join(process.env.USERPROFILE, '.ssh', 'id_ed25519');
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    privateKeyPath: keyPath,
    port: 22
  });

  console.log('--- Migrating existing subscriptions ---');
  const res = await ssh.execCommand('sudo -u postgres psql -d bharatmc_main -c "UPDATE forum_bookmarks SET \\"isSubscribed\\" = true WHERE notes = \'watching\';"');
  console.log(res.stdout || res.stderr);

  ssh.dispose();
}

migrate().catch(console.error);
