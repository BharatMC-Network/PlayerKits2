const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const ssh = new NodeSSH();

async function main() {
    await ssh.connect({
        host: '157.15.98.189',
        username: 'root',
        password: 'AtPWsUQvnh3cFlcjrhM3'
    });
    console.log("Connected! Building frontend on VPS...");
    const r = await ssh.execCommand('cd /var/www/bharatmc-backend/frontend && npm run build');
    console.log("BUILD OUT:\n", r.stdout);
    if (r.stderr) console.log("BUILD ERR:\n", r.stderr);
    ssh.dispose();
}
main().catch(console.error);

