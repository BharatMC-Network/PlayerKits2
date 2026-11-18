const fs = require('fs');
const filePath = 'bmc/backend/server.ts';
let content = fs.readFileSync(filePath, 'utf8');
const isCRLF = content.includes('\r\n');
const lines = content.split(isCRLF ? '\r\n' : '\n');

// Find index of the redirect line
const idx = lines.findIndex(l => l.includes("return res.redirect(301, `${req.protocol}://www.${host}${req.originalUrl}`);"));
if (idx !== -1) {
    const replacement = [
        '        // Use 307 Temporary Redirect for non-GET requests so POST/PUT bodies and HTTP methods are preserved!',
        '        const redirectStatus = (req.method === \'GET\' || req.method === \'HEAD\') ? 301 : 307;',
        '        return res.redirect(redirectStatus, `${req.protocol}://www.${host}${req.originalUrl}`);'
    ];
    lines.splice(idx, 1, ...replacement);
    fs.writeFileSync(filePath, lines.join(isCRLF ? '\r\n' : '\n'), 'utf8');
    console.log('Successfully updated server.ts at line', idx + 1);
} else {
    console.error('Target redirect line not found!');
    process.exit(1);
}

