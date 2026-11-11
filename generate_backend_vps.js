const { NodeSSH } = require('node-ssh');

async function main() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  console.log('--- 1. Running prisma generate in /backend ---');
  let res = await ssh.execCommand('cd /var/www/bharatmc-backend/backend && npx prisma generate');
  console.log(res.stdout || res.stderr);

  console.log('--- 2. Restarting bmc-backend ---');
  res = await ssh.execCommand('pm2 restart bmc-backend');
  console.log(res.stdout);

  await new Promise(r => setTimeout(r, 3500));

  console.log('--- 3. Calling /monetization/my-airdrop?username=zodiplayz ---');
  res = await ssh.execCommand('curl -s "http://127.0.0.1:8888/monetization/my-airdrop?username=zodiplayz"');
  console.log('API RESPONSE:\n' + res.stdout);

  console.log('\n--- 4. Checking PostgreSQL user_personalized_offers ---');
  res = await ssh.execCommand(`su - postgres -c "psql -d bharatmc_main -c \\"SELECT offer_code, minecraft_username, price_inr, status, expires_at FROM user_personalized_offers;\\""`);
  console.log('DB OFFERS:\n' + res.stdout);

  console.log('\n--- 5. Checking PostgreSQL player_monetization_dossier ---');
  res = await ssh.execCommand(`su - postgres -c "psql -d bharatmc_main -c \\"SELECT minecraft_username, spending_tier, lifetime_spent_inr, days_active, total_playtime_hours, blackout_until, last_resort_eligible FROM player_monetization_dossier WHERE minecraft_username ILIKE 'zodiplayz';\\""`);
  console.log('DB DOSSIER:\n' + res.stdout);

  ssh.dispose();
}

main().catch(console.error);
