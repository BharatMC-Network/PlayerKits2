const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const ssh = new NodeSSH();
(async () => {
  try {
    await ssh.connect({
      host: '157.15.98.189',
      username: 'root',
      password: 'AtPWsUQvnh3cFlcjrhM3'
    });
    const schema = await ssh.execCommand(`su - postgres -c "psql -d bharatmc_main -c \\"\\d queued_commands\\""`);
    console.log(schema.stdout);

    const res = await ssh.execCommand(`su - postgres -c "psql -d bharatmc_main -c \\"SELECT * FROM queued_commands ORDER BY id DESC LIMIT 15;\\""`);
    console.log(res.stdout);

    const votes = await ssh.execCommand(`su - postgres -c "psql -d bharatmc_main -c \\"\\d votes\\""`);
    console.log(votes.stdout);

    ssh.dispose();
  } catch (e) {
    console.error(e);
  }
})();

