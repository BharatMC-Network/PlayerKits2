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

  const res = await ssh.execCommand(`cd /var/www/bharatmc-backend/backend && npx tsx -e "
    require('dotenv').config({ path: '.env.production' });
    require('dotenv').config({ path: '.env' });
    const jwt = require('jsonwebtoken');
    const axios = require('axios');
    const secret = process.env.JWT_SECRET;
    const token = jwt.sign({ id: 69, username: 'roizplayz', minecraft_username: 'roizplayz', role: 'owner', is_creator: true }, secret);
    async function test() {
      try {
        const [r1, r2, r3, r4] = await Promise.all([
          axios.put('http://127.0.0.1:8888/admin/creator/settings/quota', {
            quota: {
              frequency: 'weekly',
              target_videos: 4,
              grace_period_days: 3,
              supported_platforms: ['youtube', 'instagram'],
              min_duration_seconds: 60,
              reminder_days_before: 2,
              auto_suspension_on_miss: false,
              require_facecam_or_voice: false,
              require_bharatmc_gameplay: true
            }
          }, { headers: { Authorization: 'Bearer ' + token } }),
          axios.put('http://127.0.0.1:8888/admin/creator/settings/program', {
            program: {
              min_subscribers_youtube: 500,
              min_followers_instagram: 1000,
              allow_self_coupons: false,
              escrow_period_days: 14,
              minimum_cashout_inr: 500,
              coin_conversion_bonus_pct: 20,
              enable_discord_broadcast: true,
              broadcast_webhook_url: '',
              auto_review_notifications: true
            }
          }, { headers: { Authorization: 'Bearer ' + token } }),
          axios.put('http://127.0.0.1:8888/admin/creator/settings/media-permissions', {
            mediaPermissions: {
              can_review_applications: true,
              can_assign_ranks: true,
              can_review_videos: true,
              can_broadcast_discord: true,
              can_view_analytics: true
            }
          }, { headers: { Authorization: 'Bearer ' + token } }),
          axios.put('http://127.0.0.1:8888/admin/creator/commission-config', {
            tiers: [
              { name: 'Tier 1', minSales: 0, commissionPct: 5, discountPct: 5 },
              { name: 'Tier 2', minSales: 50, commissionPct: 7, discountPct: 7 },
              { name: 'Tier 3', minSales: 200, commissionPct: 10, discountPct: 10 }
            ]
          }, { headers: { Authorization: 'Bearer ' + token } })
        ]);
        console.log('ALL 4 PROMISES RESOLVED OK! Statuses:', r1.status, r2.status, r3.status, r4.status);
      } catch (err) {
        console.error('PROMISE ERROR:', err.response?.status, err.response?.data || err.message);
      }
      process.exit(0);
    }
    test();
  "`);
  console.log(res.stdout || res.stderr);

  ssh.dispose();
}

main().catch(console.error);
