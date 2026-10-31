const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const ssh = new NodeSSH();

async function main() {
    await ssh.connect({
        host: '157.15.98.189',
        username: 'root',
        password: 'AtPWsUQvnh3cFlcjrhM3'
    });
    const r = await ssh.execCommand('docker ps --format "table {{.ID}}\t{{.Names}}\t{{.Image}}\t{{.Status}}"');
    console.log("DOCKER CONTAINERS:\n", r.stdout);

    ssh.dispose();
}
main().catch(console.error);

