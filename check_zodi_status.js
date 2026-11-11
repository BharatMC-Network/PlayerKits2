const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');

async function main() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  const cmd = `cd /var/www/bharatmc-backend/backend && npx ts-node -e "
    import { User } from './models';
    import prisma from './shared/config/prisma';
    async function test() {
      const u = await User.findOne({ where: { minecraft_username: 'zodiplayz' } });
      console.log('Sequelize user zodiplayz:', u ? u.minecraft_username : 'null', 'wallet_balance:', u ? u.wallet_balance : 0);
      const dbUser = await prisma.users.findFirst({ where: { minecraft_username: { equals: 'zodiplayz', mode: 'insensitive' } } });
      console.log('Prisma user wallet_balance:', dbUser?.wallet_balance);
    }
    test();
  "`;

  let res = await ssh.execCommand(cmd);
  console.log(res.stdout || res.stderr);

  ssh.dispose();
}

main().catch(console.error);
