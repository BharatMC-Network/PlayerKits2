const fs = require('fs');

let content = fs.readFileSync('bmc/frontend/src/App.tsx', 'utf8');

// 1. Add Lazy Import
const targetImport = "const AdminRewardPoolsPage = lazy(() => import('./pages/admin/AdminRewardPoolsPage'));";
const newImport = "const AdminRewardPoolsPage = lazy(() => import('./pages/admin/AdminRewardPoolsPage'));\r\nconst AdminAirdropOffersPage = lazy(() => import('./pages/admin/AdminAirdropOffersPage'));";

if (content.includes(targetImport)) {
    content = content.replace(targetImport, newImport);
}

// 2. Add Route under Admin
const targetRoute = `<Route path="reward-pools" element={<PermissionRoute requiredPermission="admin.reward_pools.view"><AdminRewardPoolsPage /></PermissionRoute>} />`;
const newRoute = `<Route path="reward-pools" element={<PermissionRoute requiredPermission="admin.reward_pools.view"><AdminRewardPoolsPage /></PermissionRoute>} />\r\n                                    <Route path="airdrop-offers" element={<PermissionRoute requiredPermission="admin.offers.view"><AdminAirdropOffersPage /></PermissionRoute>} />`;

if (content.includes(targetRoute)) {
    content = content.replace(targetRoute, newRoute);
    fs.writeFileSync('bmc/frontend/src/App.tsx', content, 'utf8');
    console.log('Successfully updated App.tsx with /admin/airdrop-offers route');
} else {
    console.error('Target route not found in App.tsx');
}

