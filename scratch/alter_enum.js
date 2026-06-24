const { Client } = require('pg');

async function run() {
    const client = new Client({
        host: 'db.sryel.com',
        port: 5432,
        database: 'bharatmc',
        user: 'brdshado',
        password: 'Brahmdev5612',
    });

    try {
        await client.connect();
        console.log('✅ Connected to database db.sryel.com');

        // Check current enum values
        const res = await client.query(`
            SELECT enumlabel 
            FROM pg_enum 
            WHERE enumtypid = 'enum_wallet_transactions_transaction_type'::regtype;
        `);
        console.log('Current Enum Values:', res.rows.map(r => r.enumlabel));

        const requiredValues = ['ingame_spend', 'ingame_earn', 'plugin_transaction'];
        
        for (const val of requiredValues) {
            if (!res.rows.map(r => r.enumlabel).includes(val)) {
                console.log(`Adding missing enum value: ${val}`);
                // Note: ALTER TYPE ADD VALUE cannot run inside a transaction block, 
                // pg executes it in autocommit mode which is perfect here.
                await client.query(`ALTER TYPE enum_wallet_transactions_transaction_type ADD VALUE '${val}';`);
                console.log(`✅ Successfully added ${val}`);
            } else {
                console.log(`Enum value ${val} already exists.`);
            }
        }

        console.log('🎉 Migration completed successfully!');
    } catch (err) {
        console.error('❌ Error during migration:', err);
    } finally {
        await client.end();
    }
}

run();
