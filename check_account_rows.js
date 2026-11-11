const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');

async function checkAccountRows() {
  const ssh = new NodeSSH();
  try {
    await ssh.connect({
      host: '157.15.98.189',
      username: 'root',
      password: 'AtPWsUQvnh3cFlcjrhM3',
      port: 22
    });

    const res = await ssh.execCommand('sudo -u postgres psql -d bharatmc_main -A -F "|" -c "SELECT account_code, account_name, currency_code, account_type FROM wallet_accounts ORDER BY account_code ASC;"');
    console.log(res.stdout);

    ssh.dispose();
  } catch (err) {
    console.error(err);
  }
}

checkAccountRows();
