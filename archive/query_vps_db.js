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

  const cmd = `node -e '
const { PrismaClient } = require("@prisma/client");
const prisma = new PrismaClient();
async function run() {
  const coupon = await prisma.coupons.findUnique({ where: { code: "OFF15" } });
  console.log("first_time_user_only:", coupon.first_time_user_only);

  const user = await prisma.users.findFirst({
    where: {
      minecraft_username: { contains: "roizplayz", mode: "insensitive" }
    }
  });
  console.log("USER ID:", user?.id, "IGN:", user?.minecraft_username);

  if (user) {
    const ordersCount = await prisma.orders.count({
      where: {
        user_id: user.id,
        status: { equals: "completed", mode: "insensitive" }
      }
    });
    console.log("COMPLETED ORDERS COUNT FOR USER:", ordersCount);

    const allOrders = await prisma.orders.count({
      where: {
        user_id: user.id
      }
    });
    console.log("ALL ORDERS COUNT FOR USER:", allOrders);
  }
}
run().finally(() => prisma.$disconnect());
'`;

  const res = await ssh.execCommand(cmd, { cwd: '/var/www/bharatmc-backend/backend' });
  console.log('STDOUT:\n', res.stdout);
  console.log('STDERR:\n', res.stderr);

  ssh.dispose();
}

main().catch(console.error);
