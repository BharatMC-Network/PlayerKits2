const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const ssh = new NodeSSH();
(async () => {
  try {
    await ssh.connect({
      host: '157.15.98.189',
      username: 'root',
      password: 'AtPWsUQvnh3cFlcjrhM3'
    });
    const res = await ssh.execCommand(`su - postgres -c "psql -d bharatmc_main -c \\"SELECT id, minecraft_username, server, status, command FROM queued_commands WHERE status = 'Pending';\\""`);
    console.log(res.stdout);

    const pendingVotes = await ssh.execCommand(`su - postgres -c "psql -d bharatmc_main -c \\"SELECT id, minecraft_username, metadata->>'pending_command_creation' as pending_cmd, metadata->>'delivery_status' as status FROM votes WHERE metadata->>'pending_command_creation' = 'true';\\""`);
    console.log('Pending votes in votes table:');
    console.log(pendingVotes.stdout);

    ssh.dispose();
  } catch (e) {
    console.error(e);
  }
})();
