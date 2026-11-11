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

  const script = `
const { PrismaClient } = require("@prisma/client");
const prisma = new PrismaClient();
async function run() {
  const orders = await prisma.orders.findMany({
    where: { order_type: "prepaid_code_purchase" },
    orderBy: { id: "desc" },
    take: 5
  });
  console.log("PREPAID ORDERS:", JSON.stringify(orders, null, 2));

  const allRecent = await prisma.orders.findMany({
    orderBy: { id: "desc" },
    take: 5,
    select: { id: true, status: true, payment_status: true, payment_method: true, order_type: true, price: true, currency: true, products: true, created_at: true }
  });
  console.log("ALL RECENT ORDERS:", JSON.stringify(allRecent, null, 2));

  const giftCards = await prisma.gift_cards.findMany({
    orderBy: { id: "desc" },
    take: 10
  });
  console.log("GIFT CARDS:", JSON.stringify(giftCards, null, 2));
}
run().then(() => prisma.$disconnect());
`;

  const res = await ssh.execCommand(`node -e '${script.replace(/'/g, "'\\''")}'`, { cwd: '/var/www/bharatmc-backend/backend' });
  console.log("STDOUT:\n", res.stdout);
  console.log("STDERR:\n", res.stderr);
  ssh.dispose();
}

main().catch(console.error);
