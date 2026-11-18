const connectionManager = require('/var/www/bharatmc-backend/backend/services/ConnectionManagerService').default;

async function check() {
  await connectionManager.initialize();
  const pool = connectionManager.getPool('luckperms');
  const res = await pool.query(`
    SELECT * FROM luckperms_user_permissions 
    WHERE permission LIKE '%mythic%'
  `);
  console.log('=== PERMISSIONS MATCHING MYTHIC ===');
  console.log(res.rows);

  const actions = await pool.query(`
    SELECT * FROM luckperms_actions 
    WHERE action LIKE '%mythic%' OR acted_name LIKE '%Eku%'
    ORDER BY time DESC
  `);
  console.log('=== ACTIONS MATCHING MYTHIC / EKU ===');
  console.log(actions.rows);
}

check().finally(() => process.exit(0));

