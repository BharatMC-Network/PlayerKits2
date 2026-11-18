const { NodeSSH } = require('./bmc/backend/node_modules/node-ssh');

async function ensurePluginTables() {
  const ssh = new NodeSSH();
  await ssh.connect({
    host: '157.15.98.189',
    username: 'root',
    password: 'AtPWsUQvnh3cFlcjrhM3',
    port: 22
  });

  const ddl = `
    CREATE TABLE IF NOT EXISTS public.bmc_executed_receipts (
        job_uuid VARCHAR(36) PRIMARY KEY,
        command_id INT NOT NULL,
        player_uuid VARCHAR(36),
        player_name VARCHAR(32),
        command TEXT NOT NULL,
        status VARCHAR(16) NOT NULL,
        lease_expires_at BIGINT NOT NULL,
        claim_id VARCHAR(64),
        attempts INT NOT NULL DEFAULT 1,
        executed_at BIGINT,
        created_at BIGINT NOT NULL
    );
    CREATE INDEX IF NOT EXISTS idx_receipts_status_lease ON public.bmc_executed_receipts (status, lease_expires_at);
    CREATE INDEX IF NOT EXISTS idx_receipts_command_id ON public.bmc_executed_receipts (command_id);

    CREATE TABLE IF NOT EXISTS public.bmc_player_claim_bank (
        claim_uuid VARCHAR(36) PRIMARY KEY,
        player_uuid VARCHAR(36) NOT NULL,
        player_name VARCHAR(32) NOT NULL,
        reward_type VARCHAR(32) NOT NULL,
        item_id VARCHAR(64) NOT NULL,
        quantity INT NOT NULL,
        claim_status VARCHAR(16) NOT NULL,
        claimed_at BIGINT,
        created_at BIGINT NOT NULL
    );
    CREATE INDEX IF NOT EXISTS idx_claim_bank_player_status ON public.bmc_player_claim_bank (player_uuid, claim_status);
  `;

  const escaped = ddl.replace(/'/g, "'\\''");
  const res = await ssh.execCommand(`sudo -u postgres psql -d bharatmc_main -c '${escaped}'`);
  console.log(res.stdout || res.stderr);
  ssh.dispose();
}

ensurePluginTables().catch(console.error);
