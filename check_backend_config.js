const { NodeSSH } = require('node-ssh');

async function main() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  console.log('--- Checking backend package.json scripts and .env PORT ---');
  let res = await ssh.execCommand('cat /var/www/bharatmc-backend/backend/package.json | grep -A 10 "scripts"');
  console.log(res.stdout);

  res = await ssh.execCommand('grep -i "PORT=" /var/www/bharatmc-backend/backend/.env');
  console.log(res.stdout);

  console.log('--- Checking listening ports on VPS ---');
  res = await ssh.execCommand('ss -tulpn | grep -E "node|pm2"');
  console.log(res.stdout);

  ssh.dispose();
}

main().catch(console.error);
