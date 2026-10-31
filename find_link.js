const fs = require('fs');
const path = require('path');

function search(dir, pattern) {
  if (!fs.existsSync(dir)) return;
  const files = fs.readdirSync(dir, { withFileTypes: true });
  for (const f of files) {
    if (['node_modules', '.git', 'dist', 'build', '.gradle', 'target'].includes(f.name)) continue;
    const full = path.join(dir, f.name);
    if (f.isDirectory()) search(full, pattern);
    else if (/\.(ts|js|java)$/.test(f.name)) {
      try {
        const c = fs.readFileSync(full, 'utf8');
        if (pattern.test(c)) console.log(full);
      } catch (e) {}
    }
  }
}

console.log('--- Search /link in Plugins ---');
search('Plugins', /discord_link|discord.*code|link.*discord/i);
console.log('--- Search in discord-bot ---');
search('bmc/discord-bot', /link/i);
search('bmc/bmc-tickets', /link/i);

