const fs = require('fs');
const path = require('path');

const searchDir = 'd:/BharatMC/BharatMC V5.0/Plugins/Bharat-core';
const keywords = ['claim', '/claim', 'Claim'];

function walk(dir) {
    let results = [];
    const list = fs.readdirSync(dir);
    list.forEach(file => {
        const fullPath = path.join(dir, file);
        const stat = fs.statSync(fullPath);
        if (stat && stat.isDirectory()) {
            results = results.concat(walk(fullPath));
        } else if (file.endsWith('.java')) {
            results.push(fullPath);
        }
    });
    return results;
}

console.log('Searching for claim inside Bharat-core files...');
const files = walk(searchDir);
files.forEach(file => {
    try {
        const content = fs.readFileSync(file, 'utf8');
        keywords.forEach(kw => {
            if (content.includes(kw)) {
                console.log(`Match found for '${kw}' in ${file}`);
            }
        });
    } catch (e) {
        // ignore
    }
});
