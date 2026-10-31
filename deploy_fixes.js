const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const fs = require('fs');
const ssh = new NodeSSH();

async function main() {
    await ssh.connect({
        host: '157.15.98.189',
        username: 'root',
        password: 'AtPWsUQvnh3cFlcjrhM3'
    });
    console.log("Connected to VPS!");

    // 1. Upload updated TabSocial.tsx
    console.log("Uploading TabSocial.tsx...");
    await ssh.putFile(
        'd:/BharatMC/BharatMC V5.0/bmc/frontend/src/components/profile/TabSocial.tsx',
        '/var/www/bharatmc-backend/frontend/src/components/profile/TabSocial.tsx'
    );

    // 2. Upload updated socialRoutes.ts
    console.log("Uploading socialRoutes.ts...");
    await ssh.putFile(
        'd:/BharatMC/BharatMC V5.0/bmc/backend/routes/socialRoutes.ts',
        '/var/www/bharatmc-backend/backend/routes/socialRoutes.ts'
    );

    // 3. Build frontend on VPS
    console.log("Running npm run build on VPS frontend...");
    const buildRes = await ssh.execCommand('cd /var/www/bharatmc-backend/frontend && npm run build');
    console.log("Vite Build Output:", buildRes.stdout ? buildRes.stdout.slice(-500) : "");
    if (buildRes.code !== 0) {
        console.error("Vite build failed:", buildRes.stderr);
        ssh.dispose();
        return;
    }

    // 4. Restart services
    console.log("Restarting bmc-backend and bmc-frontend...");
    const pm2Res = await ssh.execCommand('pm2 restart bmc-backend bmc-frontend');
    console.log("PM2 Output:\n", pm2Res.stdout);

    ssh.dispose();
    console.log("🚀 Complete deployment successful!");
}
main().catch(console.error);

