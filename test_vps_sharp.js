const sharp = require('/var/www/bharatmc-backend/backend/node_modules/sharp');
const svg = `<svg xmlns="http://www.w3.org/2000/svg" width="100" height="100"><rect width="100" height="100" fill="blue"/></svg>`;

sharp(Buffer.from(svg))
  .png()
  .toBuffer()
  .then(buf => console.log('VPS SHARP SVG CONVERSION SUCCESS, Bytes:', buf.length))
  .catch(err => console.error('VPS SHARP ERROR:', err.message));

