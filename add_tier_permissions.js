const { PrismaClient } = require('@prisma/client');
const p = new PrismaClient();
async function run() {
  const adminRole = await p.roles.findUnique({ where: { name: 'admin' } });
  if (adminRole && Array.isArray(adminRole.permissions)) {
    const perms = new Set(adminRole.permissions);
    perms.add('admin.tiers.view');
    perms.add('admin.tiers.edit');
    perms.add('admin.tiers.manage');
    await p.roles.update({
      where: { name: 'admin' },
      data: { permissions: Array.from(perms) }
    });
    console.log('Successfully updated admin role permissions!');
  }
}
run().finally(() => p.$disconnect());
