const { NodeSSH } = require(require('path').resolve('./bmc/backend/node_modules/node-ssh'));
const path = require('path');

async function checkVersions() {
    const ssh = new NodeSSH();
    await ssh.connect({
        host: '157.15.98.189',
        username: 'root',
        privateKeyPath: path.join(process.env.USERPROFILE, '.ssh', 'id_ed25519')
    });
    
    const remoteScript = [
        'const { PrismaClient } = require("/var/www/bharatmc-backend/backend/node_modules/@prisma/client");',
        'const p = new PrismaClient();',
        'async function run() {',
        '  const sample = await p.player_sessions.findMany({ take: 5, select: { minecraft_username: true, client_version: true, protocol_version: true, player_type: true } });',
        '  const counts = await p.$queryRaw`SELECT client_version, protocol_version, player_type, count(*)::int FROM player_sessions GROUP BY client_version, protocol_version, player_type LIMIT 10`;',
        '  console.log("SAMPLE:", JSON.stringify(sample));',
        '  console.log("COUNTS:", JSON.stringify(counts));',
        '  process.exit(0);',
        '}',
        'run().catch(e => { console.error(e); process.exit(1); });'
    ].join('\n');
    
    await ssh.execCommand('cat << \'EOF\' > /tmp/check_ver.js\n' + remoteScript + '\nEOF');
    const res = await ssh.execCommand('node /tmp/check_ver.js');
    console.log(res.stdout || res.stderr);
    await ssh.execCommand('rm -f /tmp/check_ver.js');
    ssh.dispose();
}
checkVersions().catch(console.error);
