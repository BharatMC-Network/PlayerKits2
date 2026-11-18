const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');

async function inspectAccounts() {
  const ssh = new NodeSSH();
  try {
    await ssh.connect({
      host: '157.15.98.189',
      username: 'root',
      password: 'AtPWsUQvnh3cFlcjrhM3',
      port: 22
    });

    console.log("=== WALLET_ACCOUNTS TABLE SCHEMA ===");
    const resSchema = await ssh.execCommand('sudo -u postgres psql -d bharatmc_main -c "\\d wallet_accounts"');
    console.log(resSchema.stdout);

    console.log("=== ALL RECORDS IN WALLET_ACCOUNTS ===");
    const resRows = await ssh.execCommand('sudo -u postgres psql -d bharatmc_main -c "SELECT * FROM wallet_accounts ORDER BY id ASC;"');
    console.log(resRows.stdout);

    console.log("=== POST_WALLET_JOURNAL FUNCTION DEFINITION ===");
    const resProc = await ssh.execCommand('sudo -u postgres psql -d bharatmc_main -c "\\df+ post_wallet_journal"');
    console.log(resProc.stdout);

    ssh.dispose();
  } catch (err) {
    console.error(err);
  }
}

inspectAccounts();
