const { NodeSSH } = require('node-ssh');
const fs = require('fs');
const ssh = new NodeSSH();

(async () => {
  try {
    const key = fs.readFileSync('C:/Users/brdsh/.ssh/id_rsa', 'utf8');
    await ssh.connect({
      host: '157.15.98.189',
      username: 'root',
      privateKey: key
    });
    const cmd = `cd /var/www/bharatmc-backend/backend && node -e 'const { PrismaClient } = require("@prisma/client"); const prisma = new PrismaClient(); (async () => { const t = await prisma.personalized_offer_templates.findMany(); console.log(JSON.stringify(t, null, 2)); process.exit(0); })();'`;
    const res = await ssh.execCommand(cmd);
    console.log(res.stdout || res.stderr);
    ssh.dispose();
  } catch(e) {
    console.error(e.message);
  }
})();

