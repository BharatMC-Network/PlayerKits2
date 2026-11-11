const { execSync } = require('child_process');
const fs = require('fs');

const remoteScript = `
const { PrismaClient } = require('/var/www/bharatmc-backend/backend/node_modules/@prisma/client');
const prisma = new PrismaClient();
async function run() {
  const p = await prisma.products.findFirst({ where: { slug: 'custom-rank-survival' } });
  console.log('NAME:', p.name);
  console.log('KIT_ITEMS count:', Array.isArray(p.kit_preview_items) ? p.kit_preview_items.length : 0);
  console.log(JSON.stringify(p.kit_preview_items, null, 2));
}
run().finally(() => process.exit(0));
`;

fs.writeFileSync('temp_check.js', remoteScript);
execSync('scp -i C:/Users/brdsh/.ssh/id_ed25519 temp_check.js root@157.15.98.189:/tmp/check_kit.js');
const res = execSync('ssh -i C:/Users/brdsh/.ssh/id_ed25519 root@157.15.98.189 "node /tmp/check_kit.js"').toString();
console.log(res);
fs.unlinkSync('temp_check.js');
