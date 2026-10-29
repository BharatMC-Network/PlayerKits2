const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const ssh = new NodeSSH();
(async () => {
  try {
    await ssh.connect({
      host: '157.15.98.189',
      username: 'root',
      password: 'AtPWsUQvnh3cFlcjrhM3'
    });
    const res = await ssh.execCommand(`su - postgres -c "psql -d bharatmc_main -c \\"SELECT id, minecraft_username, server, command, status, source, group_id, created_at, executed_at FROM queued_commands WHERE LOWER(minecraft_username) = 'roizplayz' AND status = 'Pending';\\""`);
    console.log(res.stdout);

    ssh.dispose();
  } catch (e) {
    console.error(e);
  }
})();

