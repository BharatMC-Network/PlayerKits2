const { Client } = require("pg");
const fs = require("fs");
const path = require("path");
let envPath = path.resolve(__dirname, "../.env.production");
if (!fs.existsSync(envPath)) envPath = path.resolve(__dirname, ".env.production");
const env = fs.readFileSync(envPath, "utf8");
const url = env.match(/DATABASE_URL="?([^"\n]+)/)[1];
const client = new Client({ connectionString: url });
client.connect().then(async () => {
  const count = await client.query('SELECT count(*) FROM security_audit_logs');
  console.log("Total rows:", count.rows[0]);
  const r = await client.query('SELECT id, action, details, "createdAt", user_id FROM security_audit_logs ORDER BY "createdAt" DESC LIMIT 10');
  console.log("Recent 10 rows:", r.rows);
  const oldest = await client.query('SELECT id, action, "createdAt" FROM security_audit_logs ORDER BY "createdAt" ASC LIMIT 5');
  console.log("Oldest 5 rows:", oldest.rows);
  const actions = await client.query('SELECT action, count(*) FROM security_audit_logs GROUP BY action ORDER BY count(*) DESC LIMIT 10');
  console.log("Top actions:", actions.rows);
  await client.end();
}).catch(console.error);
