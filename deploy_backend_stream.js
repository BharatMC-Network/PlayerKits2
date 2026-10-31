const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const ssh = new NodeSSH();

async function main() {
    await ssh.connect({
        host: '157.15.98.189',
        username: 'root',
        password: 'AtPWsUQvnh3cFlcjrhM3'
    });
    console.log("Connected to VPS!");
    const r = await ssh.execCommand('which javac || which mvn');
    console.log("JAVA ON VPS:", r.stdout);

    // Upload socialRoutes.ts to VPS backend
    console.log("Uploading updated socialRoutes.ts with Redis stream publishing...");
    await ssh.putFile(
        'd:/BharatMC/BharatMC V5.0/bmc/backend/routes/socialRoutes.ts',
        '/var/www/bharatmc-backend/backend/routes/socialRoutes.ts'
    );

    const pm2 = await ssh.execCommand('pm2 restart bmc-backend');
    console.log("PM2 Backend Restart:\n", pm2.stdout);

    ssh.dispose();
}
main().catch(console.error);

