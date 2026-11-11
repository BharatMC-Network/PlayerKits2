const { NodeSSH } = require('node-ssh');

async function main() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  console.log('--- 1. Check PM2 logs for bmc-backend ---');
  let res = await ssh.execCommand('pm2 logs bmc-backend --lines 30 --nostream');
  console.log(res.stdout);

  console.log('--- 2. Direct Node script on VPS to generate offer ---');
  res = await ssh.execCommand(`cd /var/www/bharatmc-backend && node -e "
    const PersonalizedOfferService = require('./dist/services/PersonalizedOfferService').default || require('./services/PersonalizedOfferService').default;
    (async () => {
      try {
        const res = await PersonalizedOfferService.getOrGenerateOfferForPlayer('zodiplayz');
        console.log('GENERATED:', JSON.stringify(res, null, 2));
      } catch (err) {
        console.error('ERROR:', err);
      }
      process.exit(0);
    })();
  "`);
  console.log(res.stdout || res.stderr);

  ssh.dispose();
}

main().catch(console.error);
