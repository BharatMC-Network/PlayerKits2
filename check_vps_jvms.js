const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const ssh = new NodeSSH();

async function main() {
    await ssh.connect({
        host: '157.15.98.189',
        username: 'root',
        password: 'AtPWsUQvnh3cFlcjrhM3'
    });
    // Check available Java installations
    const r = await ssh.execCommand('update-java-alternatives -l || ls -d /usr/lib/jvm/*');
    console.log("JAVA ON VPS:\n", r.stdout);

    ssh.dispose();
}
main().catch(console.error);

