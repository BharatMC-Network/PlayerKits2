const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const ssh = new NodeSSH();

async function main() {
    await ssh.connect({
        host: '157.15.98.189',
        username: 'root',
        password: 'AtPWsUQvnh3cFlcjrhM3'
    });
    console.log("Connected to VPS!");
    const r = await ssh.execCommand('mvn -version || gradle -version');
    console.log("BUILD TOOLS ON VPS:\n", r.stdout);

    ssh.dispose();
}
main().catch(console.error);

