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
  await prisma.player_monetization_dossier.updateMany({
    where: { minecraft_username: { equals: "zodiplayz", mode: "insensitive" } },
    data: {
      last_offer_presented_at: null,
      offers_ignored_count: 0,
      blackout_until: null,
      active_offer_id: null
    }
  });
  console.log("Reset dossier cooldown for zodiplayz");
  process.exit(0);
})();
'`;
  const res = await ssh.execCommand(cmd);
  console.log(res.stdout || res.stderr);
  ssh.dispose();
}
trigger();

