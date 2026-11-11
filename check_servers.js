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
  const sessions = await prisma.player_sessions.groupBy({
    by: ["server_name"],
    _count: true,
    where: { minecraft_username: { equals: "zodiplayz", mode: "insensitive" } }
  });
  console.log("ZODI SESSIONS:", JSON.stringify(sessions));
  const allServers = await prisma.player_sessions.groupBy({
    by: ["server_name"],
    _count: true
  });
  console.log("ALL SERVERS IN SESSIONS:", JSON.stringify(allServers));
  process.exit(0);
})();
'`;
  const res = await ssh.execCommand(cmd);
  console.log(res.stdout || res.stderr);
  ssh.dispose();
}
check();

