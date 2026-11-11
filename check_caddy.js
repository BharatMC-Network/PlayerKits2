const { NodeSSH } = require('node-ssh');

async function main() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  console.log('--- 1. Checking Caddyfile ---');
  let res = await ssh.execCommand('cat /etc/caddy/Caddyfile');
  console.log(res.stdout);

  console.log('--- 2. Testing external URL directly from VPS ---');
  res = await ssh.execCommand('curl -i "https://bharatmc.net/api/monetization/my-airdrop?username=zodiplayz"');
  console.log(res.stdout);

  ssh.dispose();
}

main().catch(console.error);

