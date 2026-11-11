const { PrismaClient } = require('/var/www/bharatmc-backend/backend/node_modules/@prisma/client');
const prisma = new PrismaClient();

async function main() {
  const queued = await prisma.queued_commands.findMany({
    where: {
      minecraft_username: { contains: 'Eku', mode: 'insensitive' }
    },
    take: 15,
    orderBy: { id: 'desc' }
  });
  console.log('=== QUEUED COMMANDS ===');
  console.log(queued.map(q => ({
    id: q.id,
    user: q.minecraft_username,
    cmd: q.command,
    status: q.status,
    server: q.server,
    order_id: q.order_id,
    attempts: q.execution_attempts,
    failure: q.failure_reason,
    created: q.created_at,
    time: q.execution_time
  })));

  // Check order 126 items
  const order126 = await prisma.orders.findUnique({
    where: { id: 126 },
    include: { order_items: true }
  });
  console.log('=== ORDER 126 DETAILS ===');
  console.log(JSON.stringify(order126, null, 2));
}

main().catch(console.error).finally(() => prisma.$disconnect());
