const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');

async function main() {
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
  const t = await prisma.personalized_offer_templates.findMany();
  console.log("TEMPLATES:", JSON.stringify(t, null, 2));
  const d = await prisma.player_monetization_dossier.findFirst({ where: { minecraft_username: "zodiplayz" } });
  console.log("ZODI DOSSIER:", JSON.stringify(d, null, 2));
  process.exit(0);
})();
'`;
  const res = await ssh.execCommand(cmd);
  console.log(res.stdout || res.stderr);
  ssh.dispose();
}
main();

