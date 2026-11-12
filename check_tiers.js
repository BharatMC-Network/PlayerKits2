const { PrismaClient } = require('@prisma/client');
const p = new PrismaClient();
async function main() {
  const perms = await p.permission.findMany({ where: { name: { contains: 'tier' } } });
  console.log('Perms:', perms);
}
main().finally(() => p.$disconnect());
