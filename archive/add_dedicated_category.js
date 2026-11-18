const fs = require('fs');

let content = fs.readFileSync('bmc/frontend/src/pages/admin/AdminLayout.tsx', 'utf8');

// 1. Remove from Store Management
content = content.replace(
    `            { name: 'Airdrop Drops & Gifts', path: '/admin/airdrop-offers', icon: FiZap, requiredPermission: 'admin.offers.view' },\r\n`,
    ''
);

// 2. Add dedicated category right above Checkout
const target = `    {\r\n        title: 'Checkout',`;

const newSection = `    {\r\n        title: 'Personalized Sales & Drops',\r\n        items: [\r\n            { name: '🎁 Airdrops & Secret Gifts', path: '/admin/airdrop-offers', icon: FiZap, requiredPermission: 'admin.offers.view' },\r\n        ],\r\n    },\r\n    {\r\n        title: 'Checkout',`;

if (content.includes(target)) {
    content = content.replace(target, newSection);
    fs.writeFileSync('bmc/frontend/src/pages/admin/AdminLayout.tsx', content, 'utf8');
    console.log('Successfully placed in dedicated category Personalized Sales & Drops!');
} else {
    console.error('Target not found');
}
