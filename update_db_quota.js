const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');
const path = require('path');

async function main() {
  const ssh = new NodeSSH();
  const keyPath = path.join(process.env.USERPROFILE, '.ssh', 'id_ed25519');
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    privateKeyPath: keyPath,
    port: 22
  });

  const quotaVal = JSON.stringify({
    label: "2 videos / week",
    frequency: "weekly",
    target_videos: 2,
    grace_period_days: 3,
    supported_platforms: ["youtube", "instagram"],
    min_duration_seconds: 60,
    reminder_days_before: 2,
    auto_suspension_on_miss: false,
    require_facecam_or_voice: false,
    require_bharatmc_gameplay: true
  });

  const sql = `UPDATE system_settings SET setting_value = '${quotaVal.replace(/'/g, "''")}' WHERE category = 'creator' AND setting_key = 'quota_criteria';`;
  const res = await ssh.execCommand(`sudo -u postgres psql -d bharatmc_main -c "${sql.replace(/"/g, '\\"')}"`);
  console.log('UPDATE RESULT:', res.stdout || res.stderr);

  // Clear Redis cache
  await ssh.execCommand(`redis-cli del "creator:quota_criteria" "system_setting:creator:quota_criteria"`);

  // Verify
  const verify = await ssh.execCommand(`sudo -u postgres psql -d bharatmc_main -t -A -c "SELECT setting_value FROM system_settings WHERE category = 'creator' AND setting_key = 'quota_criteria';"`);
  console.log('NEW VALUE IN DB:', verify.stdout || verify.stderr);

  ssh.dispose();
}

main().catch(console.error);
