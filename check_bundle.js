const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const path = require('path');
async function test() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    privateKeyPath: path.join(process.env.USERPROFILE, '.ssh', 'id_ed25519'),
    port: 22
  });
  const res = await ssh.execCommand('grep -c "Available Offers" /var/www/bharatmc-backend/frontend/dist/assets/js/CheckoutPage-wTQ7MwJC.js');
  console.log('Available Offers occurrences:', res.stdout.trim());
  ssh.dispose();
}
test();

