const { PrismaClient } = require('@prisma/client');
const p = new PrismaClient();
async function run() {
  const users = await p.users.findMany({
    where: { role: { in: ['owner', 'admin', 'developer'] } },
    select: { id: true, minecraft_username: true, role: true, role_id: true }
  });
  console.log('Users:', users);
  const roles = await p.roles.findMany({ select: { id: true, name: true, permissions: true, can_access_admin: true } });
  console.log('Roles:', JSON.stringify(roles, null, 2));
}
run().finally(() => p.$disconnect());
