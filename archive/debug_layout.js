const fs = require('fs');
const content = fs.readFileSync('bmc/frontend/src/pages/admin/AdminLayout.tsx', 'utf8');
const checkoutIdx = content.indexOf("title: 'Checkout'");
console.log('checkoutIdx:', checkoutIdx);
if (checkoutIdx !== -1) {
    console.log(JSON.stringify(content.substring(checkoutIdx - 20, checkoutIdx + 30)));
}

