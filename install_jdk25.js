const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const ssh = new NodeSSH();

async function main() {
    await ssh.connect({
        host: '157.15.98.189',
        username: 'root',
        password: 'AtPWsUQvnh3cFlcjrhM3'
    });
    console.log("Installing OpenJDK 25 via apt...");
    await ssh.execCommand('DEBIAN_FRONTEND=noninteractive apt-get update && DEBIAN_FRONTEND=noninteractive apt-get install -y openjdk-25-jdk openjdk-25-jre || DEBIAN_FRONTEND=noninteractive apt-get install -y openjdk-21-jdk');
    const r = await ssh.execCommand('ls -d /usr/lib/jvm/*');
    console.log("JVMS NOW:\n", r.stdout);

    ssh.dispose();
}
main().catch(console.error);

