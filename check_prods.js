const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');

async function check() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  const cmd = `cd /var/www/bharatmc-backend/backend && node -e '
const { PrismaClient } = require("@prisma/client");
const prisma = new PrismaClient();
(async () => {
  const prods = await prisma.products.findMany({ select: { id: true, name: true, server: true, price_inr: true }, take: 25 });
  console.log("PRODUCTS:", JSON.stringify(prods, null, 2));
  process.exit(0);
})();
'`;
  const res = await ssh.execCommand(cmd);
  console.log(res.stdout || res.stderr);
  ssh.dispose();
}
check();

