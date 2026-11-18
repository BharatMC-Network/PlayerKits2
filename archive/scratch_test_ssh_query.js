const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const path = require('path');

async function testKey() {
  const ssh = new NodeSSH();
  const keyPath = path.join(process.env.USERPROFILE, '.ssh', 'id_ed25519');
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    privateKeyPath: keyPath,
    port: 22
  });
  console.log('SSH connection successful with id_ed25519!');
  const res = await ssh.execCommand(`su - postgres -c "psql -d luckperms -c \\"SELECT id, permission, value, server, world, contexts FROM luckperms_user_permissions WHERE uuid = '7895b490-318f-43db-9f1c-5e7d9d786558';\\""`);
  console.log('--- USER PERMISSIONS FOR ROIZPLAYZ ---');
  console.log(res.stdout);

  const res2 = await ssh.execCommand(`su - postgres -c "psql -d luckperms -c \\"SELECT * FROM luckperms_players WHERE username ILIKE 'roizplayz';\\""`);
  console.log('--- PLAYER RECORD ---');
  console.log(res2.stdout);

  const res3 = await ssh.execCommand(`git -C /var/www/bharatmc status -s; git -C /var/www/bharatmc/backend status -s`);
  console.log('--- VPS GIT STATUS ---');
  console.log(res3.stdout);

  ssh.dispose();
}
testKey().catch(console.error);
