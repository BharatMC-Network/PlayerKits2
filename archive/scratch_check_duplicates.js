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

  const res1 = await ssh.execCommand(`su - postgres -c "psql -d luckperms -c \\"SELECT uuid, permission, server, count(*) FROM luckperms_user_permissions GROUP BY uuid, permission, server HAVING count(*) > 1 LIMIT 10;\\""`);
  console.log('DUPLICATES IN luckperms_user_permissions:');
  console.log(res1.stdout);

  const res2 = await ssh.execCommand(`su - postgres -c "psql -d luckperms -c \\"\\d luckperms_user_permissions;\\""`);
  console.log('SCHEMA OF luckperms_user_permissions:');
  console.log(res2.stdout);

  ssh.dispose();
}

test().catch(console.error);
