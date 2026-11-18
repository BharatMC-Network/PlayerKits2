const { PrismaClient } = require('/var/www/bharatmc-backend/backend/node_modules/@prisma/client');
const prisma = new PrismaClient();

async function check() {
  const enums = await prisma.$queryRawUnsafe(`
    SELECT enumlabel FROM pg_enum 
    WHERE enumtypid = 'enum_security_audit_logs_severity'::regtype
  `);
  console.log('Enum labels:', enums);
}

check().catch(console.error).finally(() => prisma.$disconnect());
