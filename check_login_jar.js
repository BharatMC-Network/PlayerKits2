const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const ssh = new NodeSSH();

async function main() {
    await ssh.connect({
        host: '157.15.98.189',
        username: 'root',
        password: 'AtPWsUQvnh3cFlcjrhM3'
    });
    // Check classes in the uploaded jar
    const r = await ssh.execCommand('jar tf /tmp/build-social/bharatmc-login-5.0.0.jar | grep -i BharatLoginAPI');
    console.log("CLASSES IN 5.0.0:\n", r.stdout);

    // Upload 5.0.0-all.jar and check
    await ssh.putFile(
        'd:/BharatMC/BharatMC V5.0/build_artifacts/bharatmc-login-5.0.0-all.jar',
        '/tmp/build-social/bharatmc-login-5.0.0-all.jar'
    );
    const r2 = await ssh.execCommand('jar tf /tmp/build-social/bharatmc-login-5.0.0-all.jar | grep -i BharatLoginAPI');
    console.log("CLASSES IN 5.0.0-all:\n", r2.stdout);

    ssh.dispose();
}
main().catch(console.error);

