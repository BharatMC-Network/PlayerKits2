const { NodeSSH } = require('node-ssh');

async function main() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  console.log('Testing /api/monetization/my-airdrop?username=zodiplayz directly via Caddy proxy...');
  let res = await ssh.execCommand('curl -s -H "Host: bharatmc.net" "http://127.0.0.1:8888/api/monetization/my-airdrop?username=zodiplayz"');
  console.log('RESPONSE:\n' + res.stdout);

  ssh.dispose();
}

main().catch(console.error);

