const { NodeSSH } = require('node-ssh');

async function main() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  const res = await ssh.execCommand(`su - postgres -c "psql -d bharatmc_main -c \\"SELECT id, minecraft_username, uuid FROM users WHERE minecraft_username ILIKE '%zodi%' LIMIT 5;\\""`);
  console.log('OUTPUT:\n' + res.stdout);
  ssh.dispose();
}

main().catch(console.error);
