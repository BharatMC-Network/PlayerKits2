const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const fs = require('fs');
const path = require('path');
const ssh = new NodeSSH();

async function uploadDir(localDir, remoteDir) {
    const entries = fs.readdirSync(localDir, { withFileTypes: true });
    await ssh.execCommand(`mkdir -p "${remoteDir}"`);
    for (const entry of entries) {
        const fullLocal = path.join(localDir, entry.name);
        const fullRemote = `${remoteDir}/${entry.name}`;
        if (entry.isDirectory()) {
            if (entry.name !== 'target' && entry.name !== '.git') {
                await uploadDir(fullLocal, fullRemote);
            }
        } else {
            await ssh.putFile(fullLocal, fullRemote);
        }
    }
}

async function main() {
    await ssh.connect({
        host: '157.15.98.189',
        username: 'root',
        password: 'AtPWsUQvnh3cFlcjrhM3'
    });
    console.log("Connected to VPS!");

    // 1. Upload bharatmc-login jar to maven local on VPS so dependency resolves
    console.log("Installing bharatmc-login into VPS local maven...");
    await ssh.execCommand('mkdir -p /tmp/build-social');
    await ssh.putFile(
        'd:/BharatMC/BharatMC V5.0/build_artifacts/bharatmc-login-5.0.0.jar',
        '/tmp/build-social/bharatmc-login-5.0.0.jar'
    );
    await ssh.execCommand('mvn install:install-file -Dfile=/tmp/build-social/bharatmc-login-5.0.0.jar -DgroupId=com.bharatmc -DartifactId=bharatmc-login -Dversion=5.0.0 -Dpackaging=jar');

    // 2. Upload BharatMCSocial source
    console.log("Uploading BharatMCSocial source to /tmp/build-social/BharatMCSocial...");
    await uploadDir('d:/BharatMC/BharatMC V5.0/Plugins/inhouse/velocity/BharatMCSocial', '/tmp/build-social/BharatMCSocial');

    // 3. Run mvn package on VPS
    console.log("Running mvn clean package...");
    const mvnRes = await ssh.execCommand('cd /tmp/build-social/BharatMCSocial && mvn clean package -DskipTests');
    console.log("MAVEN OUT:\n", mvnRes.stdout.slice(-1000));
    if (mvnRes.code !== 0) {
        console.error("MAVEN ERR:\n", mvnRes.stderr);
        ssh.dispose();
        return;
    }

    // 4. Download compiled jar back to build_artifacts
    console.log("Downloading built jar back to build_artifacts...");
    await ssh.getFile(
        'd:/BharatMC/BharatMC V5.0/build_artifacts/bharatmc-social-1.0.0.jar',
        '/tmp/build-social/BharatMCSocial/target/bharatmc-social-1.0.0.jar'
    );

    console.log("✅ Successfully built and fetched bharatmc-social-1.0.0.jar!");
    ssh.dispose();
}
main().catch(console.error);

