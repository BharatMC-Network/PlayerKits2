const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const ssh = new NodeSSH();

async function main() {
    await ssh.connect({
        host: '157.15.98.189',
        username: 'root',
        password: 'AtPWsUQvnh3cFlcjrhM3'
    });
    console.log("Compiling SocialStreamConsumer.java directly with javac...");
    const r = await ssh.execCommand('javac -cp "/tmp/build-social/bharatmc-login-5.0.0.jar:/tmp/build-social/BharatMCSocial/target/classes" -d /tmp/build-social/BharatMCSocial/target/classes /tmp/build-social/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java');
    console.log("JAVAC OUT:\n", r.stdout);
    if (r.stderr) console.log("JAVAC ERR:\n", r.stderr);

    if (r.code === 0) {
        console.log("Updating bharatmc-social-1.0.0.jar with compiled class...");
        await ssh.execCommand('cd /tmp/build-social/BharatMCSocial/target/classes && jar uf /tmp/build-social/BharatMCSocial/target/bharatmc-social-1.0.0.jar net/bharatmc/social/redis/SocialStreamConsumer*.class');
        await ssh.getFile(
            'd:/BharatMC/BharatMC V5.0/build_artifacts/bharatmc-social-1.0.0.jar',
            '/tmp/build-social/BharatMCSocial/target/bharatmc-social-1.0.0.jar'
        );
        console.log("🎉 Successfully updated bharatmc-social-1.0.0.jar with new stream consumer logic!");
    }

    ssh.dispose();
}
main().catch(console.error);

