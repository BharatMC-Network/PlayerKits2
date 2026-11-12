const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const path = require('path');

async function main() {
    const ssh = new NodeSSH();
    await ssh.connect({
        host: '157.15.98.189',
        username: 'root',
        privateKeyPath: path.join(process.env.USERPROFILE, '.ssh', 'id_ed25519'),
        port: 22
    });

    console.log('--- 1. Check Git Status & Last Commit on VPS ---');
    let res = await ssh.execCommand('cd /var/www/bharatmc-backend && git log -n 1 --oneline');
    console.log('Commit:', res.stdout);

    console.log('--- 2. Check PM2 status of bmc-backend ---');
    res = await ssh.execCommand('pm2 jlist');
    const apps = JSON.parse(res.stdout);
    for (const a of apps) {
        if (a.name === 'bmc-backend' || a.name === 'bmc-frontend') {
            console.log(`${a.name}: status=${a.pm2_env.status}, uptime=${Math.round((Date.now() - a.pm2_env.pm_uptime)/1000)}s, restarts=${a.pm2_env.restart_time}`);
        }
    }

    console.log('--- 3. Check DB live balances for test users ---');
    res = await ssh.execCommand(`cd /tmp && sudo -u postgres psql -d bharatmc_main -c "SELECT id, minecraft_username, wallet_balance, wallet_purchased_coins, wallet_bonus_coins FROM users WHERE minecraft_username IN ('zodiplayz', 'suryansh_singh54', 'luckyman122');"`);
    console.log(res.stdout);

    ssh.dispose();
}

main().catch(console.error);
