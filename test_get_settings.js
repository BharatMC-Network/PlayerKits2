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

  const res = await ssh.execCommand(`cd /var/www/bharatmc-backend/backend && npx tsx -e "
    require('dotenv').config({ path: '.env.production' });
    require('dotenv').config({ path: '.env' });
    const jwt = require('jsonwebtoken');
    const axios = require('axios');
    const secret = process.env.JWT_SECRET;
    const token = jwt.sign({ id: 69, username: 'roizplayz', minecraft_username: 'roizplayz', role: 'owner', is_creator: true }, secret);
    async function test() {
      try {
        const resp = await axios.get('http://127.0.0.1:8888/admin/creator/settings', {
          headers: { Authorization: 'Bearer ' + token }
        });
        console.log('GET SETTINGS SUCCESS:', JSON.stringify(resp.data, null, 2));
      } catch (err) {
        console.error('GET ERROR:', err.response?.status, err.response?.data || err.message);
      }
      process.exit(0);
    }
    test();
  "`);
  console.log(res.stdout || res.stderr);

  ssh.dispose();
}

main().catch(console.error);
