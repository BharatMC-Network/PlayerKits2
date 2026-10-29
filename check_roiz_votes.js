const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const ssh = new NodeSSH();

async function main() {
    try {
        await ssh.connect({ host: '157.15.98.189', username: 'root', password: 'AtPWsUQvnh3cFlcjrhM3' });
        const res = await ssh.execCommand("sudo -u postgres psql -d bharatmc_main -c \"SELECT id, minecraft_username, metadata->>'pending_command_creation' as pending, metadata->>'delivery_status' as status, rewards_given FROM votes WHERE lower(minecraft_username) = 'roizplayz' ORDER BY voted_at DESC LIMIT 10;\"");
        console.log(res.stdout);
        const res2 = await ssh.execCommand("sudo -u postgres psql -d bharatmc_main -c \"SELECT id, minecraft_username, status, command, group_id, created_at FROM queued_commands WHERE lower(minecraft_username) = 'roizplayz' ORDER BY id DESC LIMIT 10;\"");
        console.log('Queued Commands:\n' + res2.stdout);
    } catch (e) {
        console.error(e);
    } finally {
        ssh.dispose();
    }
}
main();

