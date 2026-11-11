const { NodeSSH } = require('node-ssh');

async function main() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  console.log('--- Checking distinct login days for zodiplayz ---');
  let res = await ssh.execCommand(`su - postgres -c "psql -d bharatmc_main -c \\"SELECT COUNT(DISTINCT DATE(login_time)) FROM player_sessions WHERE minecraft_username ILIKE 'zodiplayz';\\""`);
  console.log(res.stdout);

  ssh.dispose();
}

main().catch(console.error);
