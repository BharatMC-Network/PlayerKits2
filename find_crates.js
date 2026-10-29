const { NodeSSH } = require('node-ssh');
const ssh = new NodeSSH();

async function main() {
  try {
    await ssh.connect({ host: '157.15.98.189', username: 'root', password: 'AtPWsUQvnh3cFlcjrhM3' });
    const res = await ssh.execCommand('find / -name "ExcellentCrates" -type d 2>/dev/null');
    console.log('ExcellentCrates dirs:\n', res.stdout);
    
    // Also look inside /home or /root for server files
    const res2 = await ssh.execCommand('find / -name "*crates*" -maxdepth 4 2>/dev/null');
    console.log('crates search:\n', res2.stdout);
  } catch (e) {
    console.error(e);
  } finally {
    ssh.dispose();
  }
}
main();
