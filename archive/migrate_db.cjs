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

  console.log('--- Applying migration to production database ---');
  // Need to connect to postgres via psql
  const res = await ssh.execCommand('sudo -u postgres psql -d bharatmc_main -c \'ALTER TABLE forum_bookmarks ADD COLUMN IF NOT EXISTS "isSubscribed" BOOLEAN DEFAULT false;\'');
  console.log(res.stdout || res.stderr);

  ssh.dispose();
}

migrate().catch(console.error);
