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

  const cmd = `cd /var/www/bharatmc-backend/backend && node -e "
    require('dotenv').config();
    const { PrismaClient } = require('@prisma/client');
    const db = new PrismaClient();
    async function test() {
      // Find a user by ID
      const user = await db.users.findFirst({
        where: { id: 3660 }
      });
      console.log('User 3660:', user?.id, user?.minecraft_username);

      // What does this query return for user 3660?
      const userId = user?.id;
      const mcUsername = user?.minecraft_username;

      const sessions = await db.user_sessions.findMany({
        where: { user_id: userId },
        orderBy: { created_at: 'desc' },
        take: 50
      });
      console.log('sessions count:', sessions.length);

      const playerSessions = await db.player_sessions.findMany({
        where: {
          OR: [
            ...(userId ? [{ user_id: userId }] : []),
            ...(mcUsername ? [{ minecraft_username: { equals: mcUsername, mode: 'insensitive' } }] : [])
          ]
        },
        orderBy: { login_time: 'desc' },
        take: 50
      });
      console.log('playerSessions count:', playerSessions.length);

      // What about visit_analytics?
      const vaSessions = await db.visit_analytics.findMany({
        where: { user_id: userId },
        take: 5
      });
      console.log('vaSessions count:', vaSessions.length);
    }
    test().then(() => process.exit(0)).catch(e => { console.error(e); process.exit(1); });
  "`;

  const res = await ssh.execCommand(cmd);
  console.log(res.stdout || res.stderr);
  ssh.dispose();
}

main().catch(console.error);
