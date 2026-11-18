const { NodeSSH } = require('node-ssh');

async function deploy() {
  const ssh = new NodeSSH();
  console.log('Connecting to VPS 157.15.98.189...');
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22,
  });
  console.log('Connected to VPS successfully.');

  console.log('Pulling latest code in /var/www/bharatmc-backend...');
  let res = await ssh.execCommand('cd /var/www/bharatmc-backend && git fetch origin main && git reset --hard origin/main');
  console.log('Git fetch/reset output:\n' + res.stdout + '\n' + res.stderr);

  console.log('Installing ioredis in discord-bot...');
  res = await ssh.execCommand('cd /var/www/bharatmc-backend/discord-bot && npm install ioredis');
  console.log('npm install output:\n' + res.stdout + '\n' + res.stderr);

  console.log('Building frontend production bundle...');
  res = await ssh.execCommand('cd /var/www/bharatmc-backend/frontend && NODE_OPTIONS="--max-old-space-size=4096" npm run build');
  console.log('Frontend build result: ' + (res.code === 0 ? 'SUCCESS' : 'FAILED code=' + res.code));
  if (res.stderr && res.code !== 0) console.log(res.stderr);

  console.log('Restarting PM2 processes (bmc-backend, bmc-frontend, discord-bot)...');
  res = await ssh.execCommand('pm2 restart bmc-backend bmc-frontend discord-bot && pm2 save');
  console.log('PM2 restart output:\n' + res.stdout);

  console.log('Checking discord-bot status and logs...');
  res = await ssh.execCommand('sleep 3 && pm2 logs discord-bot --lines 25 --nostream');
  console.log('Discord bot logs:\n' + res.stdout);

  ssh.dispose();
  console.log('Deploy script finished.');
}

deploy().catch(err => {
  console.error('Deploy error:', err);
  process.exit(1);
});
