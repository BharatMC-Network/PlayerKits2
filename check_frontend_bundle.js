const { NodeSSH } = require('node-ssh');

async function main() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  console.log('--- 1. Check curl on port 5500 for Airdrop text ---');
  let res = await ssh.execCommand('curl -s http://127.0.0.1:5500 | grep -i "index"');
  console.log('HTML entry:\n' + res.stdout);

  console.log('--- 2. Find built js files in /var/www/bharatmc-backend/frontend/dist/assets/js ---');
  res = await ssh.execCommand('ls -lt /var/www/bharatmc-backend/frontend/dist/assets/js/index*');
  console.log(res.stdout);

  console.log('--- 3. Check if GlobalAirdropWidget string is inside newest dist js ---');
  res = await ssh.execCommand('grep -i "SPECIAL AIRDROP" /var/www/bharatmc-backend/frontend/dist/assets/js/index* | head -c 200');
  console.log(res.stdout);

  ssh.dispose();
}

main().catch(console.error);

