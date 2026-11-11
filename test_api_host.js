const { NodeSSH } = require('node-ssh');

async function main() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  let res = await ssh.execCommand('curl -sL -H "Host: www.bharatmc.net" "http://127.0.0.1:8888/api/monetization/my-airdrop?username=zodiplayz"');
  console.log('RESPONSE WITH WWW HOST:\n' + res.stdout);

  ssh.dispose();
}

main().catch(console.error);

