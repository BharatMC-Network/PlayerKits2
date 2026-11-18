const fs = require('fs');
const env = fs.readFileSync('/var/www/bharatmc-backend/backend/.env', 'utf8');
env.split('\n').forEach(l => {
  const idx = l.indexOf('=');
  if (idx > -1) {
    const k = l.substring(0, idx).trim();
    const v = l.substring(idx + 1).trim().replace(/^["']|["']$/g, '');
    if (k && !process.env[k]) process.env[k] = v;
  }
});

const jwt = require('/var/www/bharatmc-backend/backend/node_modules/jsonwebtoken');
const secret = process.env.JWT_SECRET || 'your-secret-key';
const token = jwt.sign({ id: 1508, minecraft_username: 'BLOODYFANG', is_creator: true }, secret, { expiresIn: '1h' });
const http = require('http');
const req = http.request({
  host: 'localhost',
  port: 8888,
  path: '/api/creator/videos',
  headers: { 'Authorization': 'Bearer ' + token }
}, res => {
  let data = '';
  res.on('data', chunk => data += chunk);
  res.on('end', () => console.log('API RESPONSE /api/creator/videos:', data));
});
req.end();
