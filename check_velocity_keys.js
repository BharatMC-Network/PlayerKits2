const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const ssh = new NodeSSH();

async function main() {
    await ssh.connect({
        host: '157.15.98.189',
        username: 'root',
        password: 'AtPWsUQvnh3cFlcjrhM3'
    });
    const r = await ssh.execCommand('find / -name "*bharatmcsocial*" -o -name "*bharatmc-social*" 2>/dev/null');
    console.log("FILES:\n", r.stdout);

    ssh.dispose();
}
main().catch(console.error);
