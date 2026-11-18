const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const path = require('path');

async function testSub() {
  const ssh = new NodeSSH();
  const keyPath = path.join(process.env.USERPROFILE, '.ssh', 'id_ed25519');
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    privateKeyPath: keyPath,
    port: 22
  });

  console.log('--- Testing Bookmark/Subscription Independence ---');
  
  // 1. Add Bookmark with notes
  await ssh.execCommand('curl -s -X POST -H "Authorization: Bearer <TOKEN>" -H "Content-Type: application/json" -d \'{"notes":"test note"}\' http://127.0.0.1:8888/forum/posts/2/bookmark');
  
  // 2. Subscribe
  await ssh.execCommand('curl -s -X POST -H "Authorization: Bearer <TOKEN>" http://127.0.0.1:8888/forum/posts/2/subscription');
  
  // 3. Verify
  const res = await ssh.execCommand('curl -s -H "Authorization: Bearer <TOKEN>" http://127.0.0.1:8888/forum/posts/2/bookmark');
  console.log('Bookmark Check:', res.stdout);

  // 4. Unsubscribe
  await ssh.execCommand('curl -s -X DELETE -H "Authorization: Bearer <TOKEN>" http://127.0.0.1:8888/forum/posts/2/subscription');
  
  // 5. Verify Bookmark still exists
  const res2 = await ssh.execCommand('curl -s -H "Authorization: Bearer <TOKEN>" http://127.0.0.1:8888/forum/posts/2/bookmark');
  console.log('Bookmark Check (after unsubscribe):', res2.stdout);

  ssh.dispose();
}

testSub().catch(console.error);
