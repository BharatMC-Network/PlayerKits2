const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const ssh = new NodeSSH();

async function main() {
    await ssh.connect({
        host: '157.15.98.189',
        username: 'root',
        password: 'AtPWsUQvnh3cFlcjrhM3'
    });
    console.log("Compiling BharatMCSocial with JDK 25...");
    const cmd = `
        export JAVA_HOME=/opt/java/jdk-25.0.5+8
        export PATH=$JAVA_HOME/bin:$PATH
        java -version
        cd /tmp/build-social/BharatMCSocial
        mvn clean package -DskipTests
    `;
    const r = await ssh.execCommand(cmd);
    console.log("OUT:\n", r.stdout.slice(-1200));
    if (r.stderr) console.log("ERR:\n", r.stderr);

    if (r.code === 0) {
        console.log("Fetching compiled bharatmc-social-1.0.0.jar...");
        await ssh.getFile(
            'd:/BharatMC/BharatMC V5.0/build_artifacts/bharatmc-social-1.0.0.jar',
            '/tmp/build-social/BharatMCSocial/target/bharatmc-social-1.0.0.jar'
        );
        console.log("✅ JAR DOWNLOADED SUCCESSFULLY!");
    }

    ssh.dispose();
}
main().catch(console.error);

