const { PrismaClient } = require('/var/www/bharatmc-backend/backend/node_modules/@prisma/client');
const p = new PrismaClient();

async function run() {
  const updated = await p.products.update({
    where: { id: 48 },
    data: {
      name: "Children's Day Special Gift Bundle",
      description: "Celebrate Children's Day with an exclusive Mega Gift Bundle! Includes 200 Shards, 10,000 In-game Cash, 1x Party Key, and the exclusive Star Tag!",
      category_id: 8,
      server: "global",
      price: "0",
      price_usd: "0",
      price_inr: "0",
      coin_price: "0",
      pricing_type: "free",
      status: "Active",
      permanent: true,
      subscription: false,
      product_type: "bundle",
      product_period: "seasonal",
      sort_order: 1,
      badge_text: "FREE GIFT",
      custom_url: "childrens-day-gift-bundle",
      custom_fields: JSON.stringify({
        limit_per_user: 1,
        limit_one_per_user: true,
        event: "ChildrensDay2026"
      }),
      tags: [
        "Children's Day",
        "Free Bundle",
        "Shards",
        "Star Tag",
        "Party Key",
        "Money"
      ],
      perks: [
        "200 Shards (credited to /shardshop)",
        "₹10,000 In-Game Cash (/balance)",
        "1x Party Crate Key (/crates)",
        "Exclusive Permanent ★ STAR Tag (/tags)",
        "Instant Network Delivery"
      ],
      commands: [
        "shardsadmin give {ign} 200",
        "eco give {ign} 10000",
        "crate key give {ign} party_key 1",
        "crates key give {ign} party_key 1",
        "lp user {ign} permission set bharatcore.tag.star true",
        "alert <#FFD700><bold>BHARATMC</bold></#FFD700> <white>»</white> <#00E5FF>{{ign}}</#00E5FF> <white>claimed the <#FFA500>Children's Day Gift Bundle</#FFA500>! <gray>(/store)</gray>"
      ],
      executable_commands: [
        "shardsadmin give {ign} 200",
        "eco give {ign} 10000",
        "crate key give {ign} party_key 1",
        "crates key give {ign} party_key 1",
        "lp user {ign} permission set bharatcore.tag.star true",
        "alert <#FFD700><bold>BHARATMC</bold></#FFD700> <white>»</white> <#00E5FF>{{ign}}</#00E5FF> <white>claimed the <#FFA500>Children's Day Gift Bundle</#FFA500>! <gray>(/store)</gray>"
      ],
      features: [
        "200 Shards",
        "10,000 Economy Cash",
        "1x Party Key",
        "Exclusive Star Tag"
      ],
      long_description: "Celebrate Children's Day 2026 on BharatMC with this limited-edition gift bundle! Every player can claim this bundle once for free.",
      visibility_mode: "whitelist",
      visibility_servers: ["global", "survival", "lifesteal"]
    }
  });

  console.log("Updated Product #48 successfully:", JSON.stringify(updated, null, 2));
  await p.$disconnect();
}

run().catch(e => {
  console.error(e);
  process.exit(1);
});
