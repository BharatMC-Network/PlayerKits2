const fs = require('fs');
const path = require('path');

const searchDir = 'd:/BharatMC/BharatMC V5.0/Plugins';

function walk(dir) {
    let results = [];
    const list = fs.readdirSync(dir);
    list.forEach(file => {
        const fullPath = path.join(dir, file);
        const stat = fs.statSync(fullPath);
        if (stat && stat.isDirectory()) {
            results = results.concat(walk(fullPath));
        } else if (file === 'plugin.yml') {
            results.push(fullPath);
        }
    });
    return results;
}

console.log('Searching for claim command in plugin.yml files...');
const files = walk(searchDir);
files.forEach(file => {
    try {
        const content = fs.readFileSync(file, 'utf8');
        if (content.includes('claim:')) {
            console.log(`Found 'claim:' command in: ${file}`);
            console.log(content.substring(content.indexOf('claim:'), content.indexOf('claim:') + 300));
        }
    } catch (e) {
        // ignore
    }
});
