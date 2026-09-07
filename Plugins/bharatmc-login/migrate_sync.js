const fs = require('fs');
const path = require('path');

const srcDir = 'd:/BharatMC/BharatMC V5.0/Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity';
const destDir = 'd:/BharatMC/BharatMC V5.0/Plugins/bharatmc-login/src/main/java/com/bharatmc/login/sync';

function copyFiles(dir, relativePath = '') {
    const files = fs.readdirSync(dir);
    for (const file of files) {
        const fullPath = path.join(dir, file);
        const relPath = path.join(relativePath, file);
        const stat = fs.statSync(fullPath);

        if (stat.isDirectory()) {
            copyFiles(fullPath, relPath);
        } else if (file.endsWith('.java')) {
            let content = fs.readFileSync(fullPath, 'utf8');
            
            // Rename packages
            content = content.replace(/net\.bharatmc\.sync\.velocity/g, 'com.bharatmc.login.sync');
            
            // Replace main plugin class references
            content = content.replace(/BharatSyncVelocity/g, 'BharatLogin');
            
            // Remove the main plugin class of the old plugin if it matches (so we don't overwrite BharatLogin.java)
            if (file === 'BharatSyncVelocity.java') continue;

            const destPath = path.join(destDir, relPath);
            fs.mkdirSync(path.dirname(destPath), { recursive: true });
            fs.writeFileSync(destPath, content);
        }
    }
}

copyFiles(srcDir);
console.log('Migration script complete!');
