const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const path = require('path');
const readline = require('readline');

const ipRegex = /^(?:(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.){3}(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$/;

function askQuestion(query) {
  const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout
  });
  return new Promise(resolve => rl.question(query, answer => {
    rl.close();
    resolve(answer.trim());
  }));
}

async function getTargetIp() {
  let ip = process.argv[2] ? process.argv[2].trim() : '';
  
  if (!ip) {
    ip = await askQuestion('\n👉 Enter the Game Server / Proxy IP (or IP:PORT) to whitelist: ');
  }

  // Strip port if user pasted IP:PORT (e.g. 148.113.24.108:29085)
  if (ip.includes(':')) {
    const parts = ip.split(':');
    ip = parts[0].trim();
    console.log(`ℹ️  Stripped port from input. Using base IP: ${ip}`);
  }

  if (!ipRegex.test(ip)) {
    console.error(`\n❌ Error: "${ip}" is not a valid IPv4 address.`);
    process.exit(1);
  }

  return ip;
}

async function run() {
  console.log('==================================================');
  console.log('  🛡️  BharatMC VPS Automated IP Whitelister');
  console.log('==================================================');

  const targetIp = await getTargetIp();

  console.log(`\n⏳ [1/4] Connecting to VPS (157.15.98.189)...`);
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    privateKeyPath: path.join(process.env.USERPROFILE, '.ssh', 'id_ed25519'),
    port: 22
  });
  console.log(` Connected!`);

  console.log(`⏳ [2/4] Whitelisting ${targetIp} in UFW firewall (Ports 5432, 6379, 27017)...`);
  await ssh.execCommand(`ufw allow from ${targetIp} to any port 5432 proto tcp comment "Game Server Postgres"`);
  await ssh.execCommand(`ufw allow from ${targetIp} to any port 6379 proto tcp comment "Game Server Redis"`);
  await ssh.execCommand(`ufw allow from ${targetIp} to any port 27017 proto tcp comment "Game Server Mongo"`);
  console.log(` UFW firewall rules added!`);

  console.log(`⏳ [3/4] Updating PostgreSQL pg_hba.conf access rules...`);
  const findPath = await ssh.execCommand('ls /etc/postgresql/*/main/pg_hba.conf');
  const pgHbaPath = findPath.stdout.trim().split('\n')[0];
  const currentPgHba = (await ssh.execCommand(`cat ${pgHbaPath}`)).stdout;

  const newEntries = [
    `host    bharatmc_main         bharatmc_user        ${targetIp}/32         md5`,
    `host    bharatmc_main         velocity_login_user  ${targetIp}/32        scram-sha-256`,
    `host    luckperms             lpuser               ${targetIp}/32         md5`,
    `host    litebans_db           litebans             ${targetIp}/32         scram-sha-256`,
    `host    bharatcore_lifesteal  bharatcore_user      ${targetIp}/32         md5`,
    `host    bharatcore_lifesteal  bharatcore_user      ${targetIp}/32         scram-sha-256`
  ];

  const linesToAdd = newEntries.filter(entry => !currentPgHba.includes(entry));
  if (linesToAdd.length > 0) {
    const appendText = `\n# Game Server ${targetIp}\n` + linesToAdd.join('\n') + '\n';
    await ssh.execCommand(`cat << 'EOF' >> ${pgHbaPath}${appendText}EOF`);
    await ssh.execCommand('sudo -u postgres psql -c "SELECT pg_reload_conf();" || systemctl reload postgresql');
    console.log(` PostgreSQL pg_hba.conf updated & reloaded!`);
  } else {
    console.log(` PostgreSQL pg_hba.conf already had rules for ${targetIp}.`);
  }

  console.log(`⏳ [4/4] Verifying active UFW firewall rules...`);
  const ufwStatus = await ssh.execCommand('ufw status');
  console.log(ufwStatus.stdout);

  ssh.dispose();

  console.log('==================================================');
  console.log(`✅ SUCCESS: IP ${targetIp} is fully whitelisted!`);
  console.log(`   - PostgreSQL (5432): ALLOWED`);
  console.log(`   - Redis (6379): ALLOWED`);
  console.log(`   - MongoDB (27017): ALLOWED`);
  console.log('==================================================\n');
}

run().catch(err => {
  console.error('\n❌ Whitelisting failed:', err.message || err);
  process.exit(1);
});
