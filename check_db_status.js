const { Client } = require('pg');

async function checkDb() {
  const c = new Client({
    host: '157.15.98.189',
    port: 5432,
    user: 'bharatmc_user',
    password: 'BharatMC@#$2580',
    database: 'bharatmc_main',
    connectionTimeoutMillis: 10000,
  });

  const startTime = Date.now();
  console.log('Connecting to PostgreSQL...');
  try {
    await c.connect();
    console.log(`Connected successfully in ${Date.now() - startTime}ms!`);

    const countRes = await c.query('SELECT count(*) FROM pg_stat_activity');
    console.log(`\n=== Total Connections: ${countRes.rows[0].count} ===`);

    const maxConnRes = await c.query("SHOW max_connections");
    console.log(`=== Max Connections Allowed: ${maxConnRes.rows[0].max_connections} ===`);

    const act = await c.query(`
      SELECT pid, client_addr, usename, state, wait_event_type, wait_event, 
             now() - query_start AS duration, query 
      FROM pg_stat_activity 
      WHERE state != 'idle' 
      ORDER BY duration DESC NULLS LAST 
      LIMIT 15
    `);
    console.log('\n=== Active/Working Queries ===');
    console.table(act.rows);

    const idleInTx = await c.query(`
      SELECT pid, client_addr, usename, state, 
             now() - state_change AS idle_duration, query 
      FROM pg_stat_activity 
      WHERE state = 'idle in transaction' 
      ORDER BY idle_duration DESC NULLS LAST 
      LIMIT 10
    `);
    console.log('\n=== Idle in Transaction (Potential Lockers) ===');
    console.table(idleInTx.rows);

    const locks = await c.query(`
      SELECT 
        blocked_locks.pid AS blocked_pid,
        blocked_activity.usename AS blocked_user,
        blocking_locks.pid AS blocking_pid,
        blocking_activity.usename AS blocking_user,
        blocked_activity.query AS blocked_statement,
        blocking_activity.query AS current_statement_in_blocking_process
      FROM pg_catalog.pg_locks blocked_locks
      JOIN pg_catalog.pg_stat_activity blocked_activity ON blocked_activity.pid = blocked_locks.pid
      JOIN pg_catalog.pg_locks blocking_locks 
        ON blocking_locks.locktype = blocked_locks.locktype
        AND blocking_locks.database IS NOT DISTINCT FROM blocked_locks.database
        AND blocking_locks.relation IS NOT DISTINCT FROM blocked_locks.relation
        AND blocking_locks.page IS NOT DISTINCT FROM blocked_locks.page
        AND blocking_locks.tuple IS NOT DISTINCT FROM blocked_locks.tuple
        AND blocking_locks.virtualxid IS NOT DISTINCT FROM blocked_locks.virtualxid
        AND blocking_locks.transactionid IS NOT DISTINCT FROM blocked_locks.transactionid
        AND blocking_locks.classid IS NOT DISTINCT FROM blocked_locks.classid
        AND blocking_locks.objid IS NOT DISTINCT FROM blocked_locks.objid
        AND blocking_locks.objsubid IS NOT DISTINCT FROM blocked_locks.objsubid
        AND blocking_locks.pid != blocked_locks.pid
      JOIN pg_catalog.pg_stat_activity blocking_activity ON blocking_activity.pid = blocking_locks.pid
      WHERE NOT blocked_locks.granted
    `);
    console.log('\n=== Blocked Queries / Locks ===');
    console.table(locks.rows);

    await c.end();
  } catch (err) {
    console.error('Database connection error:', err);
  }
}

checkDb();
