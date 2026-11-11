const { NodeSSH } = require('node-ssh');

async function main() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  console.log('--- 1. Calling /monetization/my-airdrop?username=zodiplayz on PORT 8888 ---');
  let res = await ssh.execCommand('curl -s "http://127.0.0.1:8888/monetization/my-airdrop?username=zodiplayz"');
  console.log('RESPONSE:\n' + res.stdout);

  console.log('\n--- 2. Inspecting user_personalized_offers in PostgreSQL ---');
  res = await ssh.execCommand(`su - postgres -c "psql -d bharatmc_main -c \\"SELECT offer_code, minecraft_username, price_inr, anchor_price_inr, status, expires_at FROM user_personalized_offers;\\""`);
  console.log('OFFERS IN DB:\n' + res.stdout);

  console.log('\n--- 3. Inspecting player_monetization_dossier in PostgreSQL ---');
  res = await ssh.execCommand(`su - postgres -c "psql -d bharatmc_main -c \\"SELECT minecraft_username, spending_tier, lifetime_spent_inr, days_active, total_playtime_hours, blackout_until, last_resort_eligible, last_resort_used FROM player_monetization_dossier WHERE minecraft_username ILIKE 'zodiplayz';\\""`);
  console.log('DOSSIER IN DB:\n' + res.stdout);

  ssh.dispose();
}

main().catch(console.error);
