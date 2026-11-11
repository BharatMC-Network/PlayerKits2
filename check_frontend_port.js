const { NodeSSH } = require('node-ssh');

async function main() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  console.log('--- 1. Describe PM2 bmc-frontend ---');
  let res = await ssh.execCommand('pm2 describe bmc-frontend');
  console.log(res.stdout);

  console.log('--- 2. What is running on port 5500? ---');
  res = await ssh.execCommand('ss -tulpn | grep 5500');
  console.log(res.stdout);

  console.log('--- 3. What is package.json of frontend on VPS? ---');
  res = await ssh.execCommand('cat /var/www/bharatmc-backend/frontend/package.json | grep -A 10 "scripts"');
  console.log(res.stdout);

  ssh.dispose();
}

main().catch(console.error);

