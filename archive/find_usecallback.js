const { NodeSSH } = require('node-ssh');

async function main() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  console.log('--- 1. Check git diff on VPS frontend ---');
  let res = await ssh.execCommand('cd /var/www/bharatmc-backend/frontend && git diff HEAD~2 HEAD --name-only');
  console.log(res.stdout);

  console.log('--- 2. Inspect git diff for useCallback ---');
  res = await ssh.execCommand('cd /var/www/bharatmc-backend/frontend && git diff HEAD~5 HEAD | grep -E "^\\+.*useCallback"');
  console.log(res.stdout);

  console.log('--- 3. Find missing import in src/components/navigation/Navbar.tsx or others ---');
  res = await ssh.execCommand('grep -rn "useCallback" /var/www/bharatmc-backend/frontend/src/components/navigation/ | head -n 30');
  console.log(res.stdout);

  res = await ssh.execCommand('grep -rn "useCallback" /var/www/bharatmc-backend/frontend/src/components/profile/ | head -n 30');
  console.log(res.stdout);

  ssh.dispose();
}

main().catch(console.error);

