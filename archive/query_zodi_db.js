const { Client } = require('pg');
require('dotenv').config({ path: 'bmc/backend/.env' });

const client = new Client({
    connectionString: process.env.DATABASE_URL
});

async function run() {
    await client.connect();
    console.log('Connected to DB');
    const pv = await client.query("SELECT id, minecraft_username, player_uuid, user_id, verification_status, coins FROM player_verifications WHERE LOWER(minecraft_username) LIKE '%zodi%'");
    console.log('PV:', pv.rows);

    const u = await client.query("SELECT id, username, email, minecraft_username, player_uuid, wallet_balance FROM users WHERE LOWER(minecraft_username) LIKE '%zodi%' OR LOWER(username) LIKE '%zodi%'");
    console.log('Users:', u.rows);

    await client.end();
}

run().catch(err => {
    console.error('Error:', err);
    process.exit(1);
});

