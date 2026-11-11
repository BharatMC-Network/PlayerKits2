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
  const pools = await prisma.reward_pools.findMany({ include: { reward_pool_items: true } });
  console.log("EXISTING REWARD POOLS:", JSON.stringify(pools, null, 2));
  process.exit(0);
})();
'`;
  const res = await ssh.execCommand(cmd);
  console.log(res.stdout || res.stderr);
  ssh.dispose();
}
check();

