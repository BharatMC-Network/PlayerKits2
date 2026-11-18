const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');

async function run() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  const cmd = `su - postgres -c "psql -d luckperms -c \\"SELECT id, permission, value, server, world, contexts FROM luckperms_user_permissions WHERE uuid = '7895b490-318f-43db-9f1c-5e7d9d786558';\\""`;
  const res = await ssh.execCommand(cmd);
  console.log('--- USER PERMISSIONS ---');
  console.log(res.stdout);

  const res2 = await ssh.execCommand(`git -C /var/www/bharatmc status -s; git -C /var/www/bharatmc/backend status -s`);
  console.log('--- VPS GIT STATUS ---');
  console.log(res2.stdout);

  ssh.dispose();
}

run().catch(console.error);
