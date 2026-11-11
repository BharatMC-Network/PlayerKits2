const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const path = require('path');

async function fixPermissions() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    privateKeyPath: path.join(process.env.USERPROFILE, '.ssh', 'id_ed25519'),
    port: 22
  });

  const sql = `
    GRANT ALL PRIVILEGES ON TABLE wallet_coin_lots TO bharatmc_user;
    GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO bharatmc_user;
    GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO bharatmc_user;
    ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON TABLES TO bharatmc_user;
    ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON SEQUENCES TO bharatmc_user;
  `;

  const res = await ssh.execCommand(`sudo -u postgres psql -d bharatmc_main -c "${sql.replace(/\n/g, ' ')}"`);
  console.log('GRANT RESULT:\n', res.stdout || res.stderr);

  ssh.dispose();
}

fixPermissions().catch(console.error);
