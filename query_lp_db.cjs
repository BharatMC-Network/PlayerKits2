const connectionManager = require('/var/www/bharatmc-backend/backend/services/ConnectionManagerService').default;

async function main() {
  await connectionManager.initialize();
  const pool = connectionManager.getPool('luckperms');
  console.log('LuckPerms pool obtained:', !!pool);
  if (!pool) return;

  const tables = await pool.query(`
    SELECT table_name FROM information_schema.tables WHERE table_schema = 'public'
  `);
  console.log('Tables in luckperms db:', tables.rows.map(r => r.table_name));

  const players = await pool.query(`
    SELECT * FROM luckperms_players WHERE LOWER(username) LIKE '%mreku%'
  `);
  console.log('=== LUCKPERMS PLAYERS (MrEku) ===');
  console.log(players.rows);

  const actions = await pool.query(`
    SELECT * FROM luckperms_actions ORDER BY time DESC LIMIT 5
  `);
  console.log('=== RECENT LUCKPERMS ACTIONS ===');
  console.log(actions.rows);

  const groups = await pool.query(`
    SELECT * FROM luckperms_groups ORDER BY name ASC
  `);
  console.log('=== AVAILABLE GROUPS IN LUCKPERMS ===');
  console.log(groups.rows);

  if (players.rows.length > 0) {
    const userPerms = await pool.query(`
      SELECT * FROM luckperms_user_permissions WHERE uuid = $1
    `, [players.rows[0].uuid]);
    console.log('=== USER PERMISSIONS FOR', players.rows[0].username, '===');
    console.log(userPerms.rows);
  }
}

main().catch(console.error).finally(() => process.exit(0));
