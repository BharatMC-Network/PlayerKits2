const { NodeSSH } = require('node-ssh');

async function main() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  // Pull latest code and restart backend so new routes and startup migration run
  console.log('1. Pulling latest code on VPS...');
  let res = await ssh.execCommand('cd /var/www/bharatmc-backend && git fetch origin main && git reset --hard origin/main');
  console.log(res.stdout);

  console.log('2. Generating Prisma client on VPS...');
  res = await ssh.execCommand('cd /var/www/bharatmc-backend && npx prisma generate');
  console.log(res.stdout);

  console.log('3. Restarting backend PM2 process...');
  res = await ssh.execCommand('pm2 restart bmc-backend');
  console.log(res.stdout);

  console.log('4. Waiting 4 seconds for migrations to apply...');
  await new Promise(r => setTimeout(r, 4000));

  console.log('5. Triggering offer generation for zodiplayz via API...');
  res = await ssh.execCommand('curl -s "http://localhost:5000/monetization/my-airdrop?username=zodiplayz"');
  console.log('API RESPONSE:\n' + res.stdout);

  console.log('6. Inspecting database tables on VPS...');
  res = await ssh.execCommand(`su - postgres -c "psql -d bharatmc_main -c \\"SELECT offer_code, minecraft_username, price_inr, status, expires_at FROM user_personalized_offers WHERE minecraft_username ILIKE 'zodiplayz';\\""`);
  console.log('DB OFFERS:\n' + res.stdout);

  res = await ssh.execCommand(`su - postgres -c "psql -d bharatmc_main -c \\"SELECT minecraft_username, spending_tier, lifetime_spent_inr, days_active, total_playtime_hours, blackout_until, last_resort_eligible FROM player_monetization_dossier WHERE minecraft_username ILIKE 'zodiplayz';\\""`);
  console.log('DB DOSSIER:\n' + res.stdout);

  ssh.dispose();
}

main().catch(console.error);
