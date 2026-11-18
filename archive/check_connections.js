const { PrismaClient } = require('/var/www/bharatmc-backend/backend/node_modules/@prisma/client');
const prisma = new PrismaClient();

async function main() {
    const rows = await prisma.system_settings.findMany({
        where: {
            category: { in: ['db_connections', 'db_connections_gamemodes'] }
        }
    });
    console.log('Total settings count:', rows.length);
    for (const r of rows) {
        console.log('--------------------------------------------------');
        console.log(`Category: ${r.category} | Key: ${r.setting_key}`);
        console.log(`Value type: ${typeof r.setting_value}`);
        console.log(`Value:`, r.setting_value);
    }
}

main().catch(console.error).finally(() => prisma.$disconnect());
