const { NodeSSH } = require('node-ssh');

async function main() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  console.log('--- Calling dossier debug endpoint ---');
  let res = await ssh.execCommand('curl -s "http://127.0.0.1:8888/monetization/dossier/zodiplayz"');
  console.log('DOSSIER ENDPOINT:\n' + res.stdout);

  console.log('--- PM2 backend logs ---');
  res = await ssh.execCommand('pm2 logs bmc-backend --lines 25 --nostream');
  console.log(res.stdout);

  ssh.dispose();
}

main().catch(console.error);
