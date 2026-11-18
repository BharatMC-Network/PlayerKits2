const fs = require('fs');
const path = require('path');

function searchDir(dir) {
    let entries = [];
    try { entries = fs.readdirSync(dir); } catch (e) { return; }
    for (const f of entries) {
        const full = path.join(dir, f);
        if (f === 'node_modules' || f === '.git' || f === 'dist' || f === 'build') continue;
        const stat = fs.statSync(full);
        if (stat.isDirectory()) {
            searchDir(full);
        } else if (f.endsWith('.ts') || f.endsWith('.tsx') || f.endsWith('.js') || f.endsWith('.json')) {
            const content = fs.readFileSync(full, 'utf8');
            const lower = content.toLowerCase();
            if (lower.includes('join the server') || lower.includes('not registered') || lower.includes('register your account')) {
                const lines = content.split('\n');
                lines.forEach((line, idx) => {
                    const l = line.toLowerCase();
                    if (l.includes('join the server') || l.includes('not registered') || l.includes('register your account')) {
                        console.log(`${full}:${idx+1} -> ${line.trim()}`);
                    }
                });
            }
        }
    }
}

searchDir('./bmc');
searchDir('./Velocity');
searchDir('./Paper-Server');
