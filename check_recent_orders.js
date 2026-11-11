const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');

async function checkRecentOrders() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  console.log('=== RECENT ORDERS IN DATABASE ===');
  let res = await ssh.execCommand(`su - postgres -c "psql -d bharatmc_main -c 'SELECT id, minecraft_username, user_id, status, price, created_at FROM orders ORDER BY id DESC LIMIT 10;'"`);
  console.log(res.stdout || res.stderr);

  ssh.dispose();
}

checkRecentOrders().catch(console.error);
