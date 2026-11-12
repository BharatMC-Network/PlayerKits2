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

  const res1 = await ssh.execCommand(`su - postgres -c "psql -d luckperms -c \\"SELECT time, to_timestamp(time) as date, actor_name, action FROM luckperms_actions WHERE acted_name ILIKE 'roizplayz' ORDER BY time DESC LIMIT 25;\\""`);
  console.log('ACTIONS FOR ROIZPLAYZ:');
  console.log(res1.stdout);

  ssh.dispose();
}

test().catch(console.error);
