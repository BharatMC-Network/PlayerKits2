const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');

async function trigger() {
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
  // Clear any existing active offer for zodiplayz so the new gamemode-specific offer is created
  await prisma.user_personalized_offers.deleteMany({
    where: { minecraft_username: { equals: "zodiplayz", mode: "insensitive" } }
  });
  console.log("Cleared old offers for zodiplayz.");
  process.exit(0);
})();
'`;
  const res = await ssh.execCommand(cmd);
  console.log(res.stdout || res.stderr);
  ssh.dispose();
}
trigger();

