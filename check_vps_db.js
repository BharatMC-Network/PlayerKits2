const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const ssh = new NodeSSH();

async function main() {
    await ssh.connect({
        host: '157.15.98.189',
        username: 'root',
        password: 'AtPWsUQvnh3cFlcjrhM3'
    });
    const u = await ssh.execCommand("sudo -u postgres psql -d bharatmc_main -c \"SELECT id, minecraft_username, uuid, player_uuid FROM users WHERE lower(minecraft_username) IN ('brdshado', 'roizplayz', 'neni_nitobe');\"");
    console.log("PLAYERS IN USERS:\n", u.stdout);

    ssh.dispose();
}
main().catch(console.error);
