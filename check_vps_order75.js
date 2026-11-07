const { NodeSSH } = require('node-ssh');
const ssh = new NodeSSH();

async function check() {
    try {
        await ssh.connect({
            host: '157.15.98.189',
            username: 'root',
            password: 'AtPWsUQvnh3cFlcjrhM3',
            port: 22
        });
        console.log("Connected to VPS.");

        // Check Order 75
        const orderRes = await ssh.execCommand(`sudo -u postgres psql -d bharatmc -c "SELECT id, minecraft_username, status, claim_status, commands_processed, products FROM orders WHERE id = 75;"`);
        console.log("=== ORDER 75 ===");
        console.log(orderRes.stdout);

        // Check Queued Commands
        const queueRes = await ssh.execCommand(`sudo -u postgres psql -d bharatmc -c "SELECT id, order_id, command, server, status, player_ign FROM queued_commands WHERE order_id = 75;"`);
        console.log("=== QUEUED COMMANDS FOR 75 ===");
        console.log(queueRes.stdout);

        // Check LuckPerms players table for roizplayz
        const lpPlayerRes = await ssh.execCommand(`sudo -u postgres psql -d bharatmc -c "SELECT * FROM luckperms_players WHERE LOWER(username) = 'roizplayz';"`);
        console.log("=== LUCKPERMS PLAYERS (roizplayz) ===");
        console.log(lpPlayerRes.stdout);

        // Check LuckPerms permissions
        const lpPermsRes = await ssh.execCommand(`sudo -u postgres psql -d bharatmc -c "SELECT p.* FROM luckperms_user_permissions p JOIN luckperms_players u ON p.uuid = u.uuid WHERE LOWER(u.username) = 'roizplayz';"`);
        console.log("=== LUCKPERMS PERMISSIONS (roizplayz) ===");
        console.log(lpPermsRes.stdout);

        // Check pm2 logs for order 75
        const logRes = await ssh.execCommand(`tail -n 100 /root/.pm2/logs/bmc-backend-out.log | grep -E "(75|roizplayz|Celestial|CommandQueue)" | tail -n 20`);
        console.log("=== BACKEND LOGS ===");
        console.log(logRes.stdout);

        ssh.dispose();
    } catch (err) {
        console.error("Error:", err);
        ssh.dispose();
    }
}

check();

