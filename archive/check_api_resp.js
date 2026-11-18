const { NodeSSH } = require(require('path').resolve('./bmc/backend/node_modules/node-ssh'));

async function main() {
    const ssh = new NodeSSH();
    await ssh.connect({
        host: '157.15.98.189',
        username: 'root',
        privateKeyPath: 'C:/Users/brdsh/.ssh/id_ed25519'
    });

    const grep = await ssh.execCommand('grep -rn "cluster:proxies" /home /var /root /etc 2>/dev/null | head -n 30');
    console.log('GREP CLUSTER:PROXIES ON VPS:\n', grep.stdout);

    ssh.dispose();
}

main().catch(console.error);
