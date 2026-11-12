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
  const articles = await prisma.articles.findMany({
    orderBy: { id: "desc" },
    take: 3,
    select: {
      id: true,
      title: true,
      slug: true,
      category: true,
      published: true,
      author: true,
      created_at: true
    }
  });
  console.log("RECENT ARTICLES:", JSON.stringify(articles, null, 2));
}
run().finally(() => prisma.$disconnect());
`;

  const res = await ssh.execCommand(`node -e '${script.replace(/'/g, "'\\''")}'`, { cwd: '/var/www/bharatmc-backend/backend' });
  console.log("STDOUT:\n", res.stdout);
  console.log("STDERR:\n", res.stderr);
  ssh.dispose();
}

main().catch(console.error);
