const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');

async function main() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  const queryCode = `
    const { PrismaClient } = require('@prisma/client');
    const p = new PrismaClient();
    async function run() {
      const total = await p.orders.count();
      const guest = await p.orders.count({ where: { user_id: null } });
      const completedTotal = await p.orders.count({ where: { status: 'COMPLETED' } });
      const completedGuest = await p.orders.count({ where: { status: 'COMPLETED', user_id: null } });
      const users = await p.users.count();
      console.log(JSON.stringify({
        totalOrders: total,
        guestOrders: guest,
        guestOrderPercent: total > 0 ? (guest * 100 / total).toFixed(1) + '%' : '0%',
        completedTotal,
        completedGuest,
        completedGuestPercent: completedTotal > 0 ? (completedGuest * 100 / completedTotal).toFixed(1) + '%' : '0%',
        totalUsers: users
      }, null, 2));
      process.exit(0);
    }
    run().catch(e => { console.error(e); process.exit(1); });
  `;

  const res = await ssh.execCommand(`node -e "${queryCode.replace(/\n/g, ' ')}"`, { cwd: '/var/www/bharatmc-backend/backend' });
  console.log(res.stdout || res.stderr);
  ssh.dispose();
}

main().catch(console.error);
