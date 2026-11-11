const { NodeSSH } = require('node-ssh');

async function main() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  console.log('--- 1. Check PM2 details for bmc-backend ---');
  let res = await ssh.execCommand('pm2 describe bmc-backend');
  console.log(res.stdout);

  console.log('--- 2. Build or compile backend if required ---');
  res = await ssh.execCommand('cd /var/www/bharatmc-backend && npm run build || npx tsc');
  console.log(res.stdout || res.stderr);

  console.log('--- 3. Restart bmc-backend ---');
  res = await ssh.execCommand('pm2 restart bmc-backend');
  console.log(res.stdout);

  await new Promise(r => setTimeout(r, 3000));

  console.log('--- 4. Check port and test API ---');
  res = await ssh.execCommand('curl -s "http://127.0.0.1:5000/monetization/my-airdrop?username=zodiplayz" || curl -s "http://127.0.0.1:3000/monetization/my-airdrop?username=zodiplayz"');
  console.log('CURL OUTPUT:\n' + res.stdout);

  ssh.dispose();
}

main().catch(console.error);
