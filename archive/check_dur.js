const { NodeSSH } = require(require('path').resolve('./bmc/backend/node_modules/node-ssh'));
const path = require('path');

async function check() {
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
        '  const all = await p.$queryRaw`SELECT COUNT(*)::int as sessions, COUNT(DISTINCT player_uuid)::int as players, ROUND(AVG(duration)::numeric,1)::float as avg_sec, ROUND((SUM(duration)/3600.0)::numeric,1)::float as hours FROM player_sessions WHERE login_time >= NOW() - INTERVAL \'24 hours\'`;',
        '  const gameplay = await p.$queryRaw`SELECT COUNT(*)::int as sessions, ROUND(AVG(duration)::numeric,1)::float as avg_sec, ROUND((SUM(duration)/3600.0)::numeric,1)::float as hours FROM player_sessions WHERE login_time >= NOW() - INTERVAL \'24 hours\' AND server_name NOT IN (\'lobby\', \'auth-limbo\', \'proxy_drop\')`;',
        '  const perPlayer = await p.$queryRaw`SELECT ROUND(AVG(tot)::numeric / 60.0, 1)::float as avg_mins, ROUND(PERCENTILE_CONT(0.5) WITHIN GROUP (ORDER BY tot)::numeric / 60.0, 1)::float as median_mins FROM (SELECT player_uuid, SUM(duration) as tot FROM player_sessions WHERE login_time >= NOW() - INTERVAL \'24 hours\' GROUP BY player_uuid) sub`;',
        '  console.log("ALL:", JSON.stringify(all));',
        '  console.log("GAMEPLAY:", JSON.stringify(gameplay));',
        '  console.log("PER_PLAYER:", JSON.stringify(perPlayer));',
        '  process.exit(0);',
        '}',
        'run().catch(e => { console.error(e); process.exit(1); });'
    ].join('\n');
    
    await ssh.execCommand('cat << \'EOF\' > /tmp/check_dur.js\n' + remoteScript + '\nEOF');
    const res = await ssh.execCommand('node /tmp/check_dur.js');
    console.log(res.stdout || res.stderr);
    await ssh.execCommand('rm -f /tmp/check_dur.js');
    ssh.dispose();
}
check().catch(console.error);
