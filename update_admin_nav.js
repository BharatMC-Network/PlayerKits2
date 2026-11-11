const fs = require('fs');

let content = fs.readFileSync('bmc/frontend/src/pages/admin/AdminLayout.tsx', 'utf8');
const searchStr = "{ name: 'Orders', path: '/admin/orders', icon: FiShoppingCart, requiredPermission: 'admin.orders.view' },";
const replaceStr = "{ name: 'Orders', path: '/admin/orders', icon: FiShoppingCart, requiredPermission: 'admin.orders.view' },\r\n            { name: 'Airdrop Drops & Gifts', path: '/admin/airdrop-offers', icon: FiZap, requiredPermission: 'admin.offers.view' },";

if (content.includes(searchStr)) {
    content = content.replace(searchStr, replaceStr);
    fs.writeFileSync('bmc/frontend/src/pages/admin/AdminLayout.tsx', content, 'utf8');
    console.log('Successfully updated AdminLayout.tsx');
} else {
    console.error('Target not found in AdminLayout.tsx');
}

