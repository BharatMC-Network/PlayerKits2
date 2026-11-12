const { Client } = require('ssh2');
const fs = require('fs');

const conn = new Client();
conn.on('ready', () => {
    conn.exec('grep -o "..Video Quota Progress[^}]*" /var/www/bharatmc-backend/frontend/dist/assets/js/UserProfilePage-*.js', (err, stream) => {
        let out = '';
        stream.on('data', d => out += d);
        stream.on('close', () => {
            console.log('OUTPUT:', out);
            conn.end();
        });
    });
}).connect({
    host: '157.15.98.189',
    port: 22,
    username: 'root',
    privateKey: fs.readFileSync('C:/Users/brdsh/.ssh/id_rsa')
});
