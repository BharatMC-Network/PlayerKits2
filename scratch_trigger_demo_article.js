const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const path = require('path');

async function main() {
  const ssh = new NodeSSH();
  const keyPath = path.join(process.env.USERPROFILE, '.ssh', 'id_ed25519');
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    privateKeyPath: keyPath,
    port: 22
  });

  console.log('1. Pulling latest code on VPS...');
  let res = await ssh.execCommand('cd /var/www/bharatmc-backend && git fetch origin main && git reset --hard origin/main');
  console.log(res.stdout);

  console.log('2. Restarting bmc-backend...');
  res = await ssh.execCommand('pm2 restart bmc-backend');
  console.log(res.stdout);

  console.log('3. Triggering live demonstration article generation via SEO & Content Employee...');
  const triggerScript = `
require('dotenv').config();
const { AutonomousAIFleetDaemon } = require('./jobs/aiFleetDaemon');
async function run() {
  console.log('>>> Triggering SEO employee article writer now...');
  const result = await AutonomousAIFleetDaemon.publishDailyAutonomousArticle();
  console.log('>>> Result from Autonomous Daemon:', result ? JSON.stringify({ id: result.id, title: result.title, slug: result.slug, category: result.category, published: result.published }) : 'NULL');
}
run().then(() => process.exit(0)).catch(err => { console.error('EXEC ERROR:', err); process.exit(1); });
`;

  res = await ssh.execCommand(`npx tsx -e '${triggerScript.replace(/'/g, "'\\''")}'`, { cwd: '/var/www/bharatmc-backend/backend' });
  console.log('STDOUT:\n', res.stdout);
  console.log('STDERR:\n', res.stderr);

  ssh.dispose();
}

main().catch(console.error);
