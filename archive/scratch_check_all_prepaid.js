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
  const allPrepaid = await prisma.orders.findMany({
    where: { order_type: "prepaid_code_purchase" },
    orderBy: { id: "desc" },
    take: 15
  });
  console.log("ALL PREPAID ORDERS (TOTAL " + allPrepaid.length + "):");
  allPrepaid.forEach(o => {
    const p = typeof o.products === "string" ? JSON.parse(o.products) : o.products;
    const p0 = Array.isArray(p) ? p[0] : p;
    console.log("ID:", o.id, "STATUS:", o.status, "PAYMENT_STATUS:", o.payment_status, "PRICE:", o.price, "ISSUED_CODE_ID:", p0?.issued_code_id, "LAST4:", p0?.code_last4, "HAS_ENC:", !!p0?.encrypted_code, "CREATED:", o.created_at);
  });
}
run().finally(() => prisma.$disconnect());
`;

  const res = await ssh.execCommand(`node -e '${script.replace(/'/g, "'\\''")}'`, { cwd: '/var/www/bharatmc-backend/backend' });
  console.log("STDOUT:\n", res.stdout);
  console.log("STDERR:\n", res.stderr);
  ssh.dispose();
}

main().catch(console.error);
