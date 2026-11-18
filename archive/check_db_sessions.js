const prisma = require('./bmc/backend/shared/config/prisma').default;

async function check() {
    try {
        const uCount = await prisma.users.count();
        const usCount = await prisma.user_sessions.count();
        const psCount = await prisma.player_sessions.count();
        const sampleUsers = await prisma.users.findMany({
            take: 5,
            select: { id: true, minecraft_username: true, email: true }
        });
        const sampleUS = await prisma.user_sessions.findMany({
            take: 5,
            select: { id: true, user_id: true, ip_address: true, is_active: true }
        });
        const samplePS = await prisma.player_sessions.findMany({
            take: 5,
            select: { id: true, user_id: true, minecraft_username: true, server_name: true }
        });
        console.log(JSON.stringify({
            uCount,
            usCount,
            psCount,
            sampleUsers,
            sampleUS,
            samplePS
        }, null, 2));
    } catch (e) {
        console.error(e);
    } finally {
        process.exit(0);
    }
}
check();
