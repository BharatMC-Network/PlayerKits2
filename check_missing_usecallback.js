const fs = require('fs');
const path = require('path');

function walk(dir) {
    let files = [];
    fs.readdirSync(dir).forEach(file => {
        const fullPath = path.join(dir, file);
        if (fs.statSync(fullPath).isDirectory()) {
            if (file !== 'node_modules' && file !== 'dist' && file !== '.git') {
                files = files.concat(walk(fullPath));
            }
        } else if (file.endsWith('.tsx') || file.endsWith('.ts')) {
            files.push(fullPath);
        }
    });
    return files;
}

const allFiles = walk('bmc/frontend/src');
const problematic = [];

allFiles.forEach(f => {
    const content = fs.readFileSync(f, 'utf8');
    if (/\buseCallback\b/.test(content)) {
        // check if useCallback is imported or declared
        const hasReactImport = /import\s+[^;]*\buseCallback\b[^;]*from\s+['"]react['"]/.test(content);
        const hasDirectReact = /React\.useCallback/.test(content);
        if (!hasReactImport) {
            // Check if every usage is React.useCallback
            const matches = content.match(/([a-zA-Z0-9_$.]*\buseCallback\b)/g) || [];
            const bareUsage = matches.some(m => m === 'useCallback');
            if (bareUsage) {
                problematic.push(f);
            }
        }
    }
});

console.log('Problematic files with missing useCallback:');
console.log(JSON.stringify(problematic, null, 2));

