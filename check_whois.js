const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');

async function checkWhois() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  console.log('=== WHOIS BHARATMC.NET ===');
  let res = await ssh.execCommand('whois bharatmc.net');
  let res = await ssh.execCommand('apt-get install -y whois >/dev/null 2>&1 && whois bharatmc.net');
  console.log(res.stdout || res.stderr);

  ssh.dispose();
}

checkWhois().catch(console.error);

