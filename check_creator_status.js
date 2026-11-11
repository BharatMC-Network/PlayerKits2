const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');

async function main() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: process.env.VPS_ROOT_PASSWORD || 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  const remoteScript = `
const { PrismaClient } = require("@prisma/client");
const prisma = new PrismaClient();
(async () => {
  const user = await prisma.users.findUnique({ where: { id: 576 } });
  console.log("User found:", user ? user.minecraft_username : null);

  const existingCoupons = await prisma.coupons.count({
    where: { creator_user_id: user.id, is_creator: true }
  });
  console.log("Existing coupons count:", existingCoupons);

  const upperCode = "PIANO";
  const existing = await prisma.coupons.findFirst({
    where: { code: { equals: upperCode, mode: "insensitive" } }
  });
  console.log("Existing code check:", existing);

  try {
    const coupon = await prisma.coupons.create({
      data: {
        code: upperCode,
        type: "percentage",
        value: 10,
        uses: 0,
        is_active: true,
        is_public: false,
        is_creator: true,
        users: { connect: { id: user.id } },
        is_referral: true,
        referrer_user_id: user.id,
        referral_commission_type: "percentage",
        display_name: (user.minecraft_username || "Creator") + "'s Creator Code",
        description: "Support " + (user.minecraft_username || "Creator") + " with 10% off!"
      }
    });
    console.log("SUCCESS CREATING COUPON:", coupon);
  } catch (err) {
    console.error("COUPON CREATION ERROR:", err.message);
  }

  process.exit(0);
})();
`;
  await ssh.execCommand(`cat << 'EOF' > /var/www/bharatmc-backend/backend/test_coupon.js\n${remoteScript}\nEOF`);
  const res = await ssh.execCommand('node /var/www/bharatmc-backend/backend/test_coupon.js');
  console.log(res.stdout || res.stderr);
  await ssh.execCommand('rm -f /var/www/bharatmc-backend/backend/test_coupon.js');
  ssh.dispose();
}
main();
