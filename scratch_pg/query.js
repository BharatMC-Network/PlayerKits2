const { Client } = require('pg');

const client = new Client({
  host: '129.154.245.197',
  port: 5432,
  database: 'bharatmc',
  user: 'brdshado',
  password: 'Roiz@#$780',
});

async function run() {
  try {
    await client.connect();
    
    // Check columns
    const columns = await client.query(`SELECT column_name FROM information_schema.columns WHERE table_name = 'users';`);
    console.log("Columns:", columns.rows.map(r => r.column_name).join(", "));
    
    // Count users with email
    const res = await client.query(`SELECT COUNT(*) as count FROM users WHERE email IS NOT NULL AND email != '';`);
    console.log(`Users with email ID: ${res.rows[0].count}`);
    
  } catch (err) {
    console.error('Error executing query', err.stack);
  } finally {
    await client.end();
  }
}

run();
