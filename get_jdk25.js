const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const ssh = new NodeSSH();

async function main() {
    await ssh.connect({
        host: '157.15.98.189',
        username: 'root',
        password: 'AtPWsUQvnh3cFlcjrhM3'
    });
    console.log("Downloading portable JDK 25 on VPS...");
    const cmd = `
        mkdir -p /opt/java && \
        wget -qO /opt/java/temurin25.tar.gz https://api.adoptium.net/v3/binary/latest/25/ga/linux/x64/jdk/hotspot/normal/eclipse || \
        wget -qO /opt/java/temurin25.tar.gz https://github.com/adoptium/temurin25-binaries/releases/download/jdk-25%2B36/OpenJDK25U-jdk_x64_linux_hotspot_25_36.tar.gz
        cd /opt/java && tar -xzf temurin25.tar.gz
        ls -d /opt/java/*
    `;
    const r = await ssh.execCommand(cmd);
    console.log("OUT:\n", r.stdout);
    if (r.stderr) console.log("ERR:\n", r.stderr);

    ssh.dispose();
}
main().catch(console.error);

