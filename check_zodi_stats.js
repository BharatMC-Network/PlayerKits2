const { NodeSSH } = require('node-ssh');

async function main() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  console.log('--- 1. Check user zodiplayz in users table ---');
  let res = await ssh.execCommand(`su - postgres -c "psql -d bharatmc_main -c \\"SELECT id, minecraft_username, uuid, created_at FROM users WHERE minecraft_username ILIKE 'zodiplayz';\\""`);
  console.log(res.stdout);

  console.log('--- 2. Check player_sessions for zodiplayz ---');
  res = await ssh.execCommand(`su - postgres -c "psql -d bharatmc_main -c \\"SELECT COUNT(*), SUM(duration) FROM player_sessions WHERE minecraft_username ILIKE 'zodiplayz';\\""`);
  console.log(res.stdout);

  ssh.dispose();
}

main().catch(console.error);
