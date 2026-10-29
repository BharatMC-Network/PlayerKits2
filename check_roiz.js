const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const ssh = new NodeSSH();
(async () => {
  try {
    await ssh.connect({
      host: '157.15.98.189',
      username: 'root',
      password: 'AtPWsUQvnh3cFlcjrhM3'
    });
    const res = await ssh.execCommand(`su - postgres -c "psql -d bharatmc_main -c \\"SELECT id, player_name, server, command, status, created_at, executed_at FROM queued_commands WHERE LOWER(player_name) = 'roizplayz' ORDER BY id DESC LIMIT 20;\\""`);
    console.log(res.stdout);
    if (res.stderr) console.error('STDERR:', res.stderr);

    const votes = await ssh.execCommand(`su - postgres -c "psql -d bharatmc_main -c \\"SELECT id, username, target_server, delivery_status, created_at, delivered_at FROM votes WHERE LOWER(username) = 'roizplayz' ORDER BY id DESC LIMIT 10;\\""`);
    console.log('--- VOTES ---');
    console.log(votes.stdout);

    ssh.dispose();
  } catch (e) {
    console.error(e);
  }
})();

