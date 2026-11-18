
const { prisma } = require('./bmc/backend/shared/config/prisma');

async function run() {
    const subs = await prisma.creator_video_submissions.findMany({
        take: 10,
        orderBy: { created_at: 'desc' }
    });
    console.log(JSON.stringify(subs, null, 2));
    await prisma.$disconnect();
}
run();
