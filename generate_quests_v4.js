const fs = require('fs');
const path = require('path');

const tiers = [
  { name: 'vote', color: '&a', label: 'Vote' },
  { name: 'common', color: '&7', label: 'Common' },
  { name: 'rare', color: '&b', label: 'Rare' },
  { name: 'epic', color: '&d', label: 'Epic' },
  { name: 'legendary', color: '&e', label: 'Legendary' },
  { name: 'ultimate', color: '&6', label: 'Ultimate' },
  { name: 'emperor', color: '&4', label: 'Emperor' }
];

const rewards = {
  vote: 'console: crates key give {player} vote 1',
  common: 'console: crates key give {player} common 1',
  rare: 'console: crates key give {player} rare 1',
  epic: 'console: crates key give {player} epic 1',
  legendary: 'console: crates key give {player} legendary 1',
  ultimate: 'console: crates key give {player} ultimate 1',
  emperor: 'console: crates key give {player} emperor 1'
};

const templates = [
  { type: "essentials_moneyearn", amount: [5000, 10000, 25000, 50000, 100000, 250000, 500000] },
  { type: "blockbreak", block: "OAK_LOG", amount: [128, 256, 512, 1024, 2048, 4096, 8192] },
  { type: "mobkilling", mob: "ZOMBIE", amount: [25, 50, 100, 250, 500, 1000, 2000] },
  { type: "blockbreak", block: "WHEAT", amount: [128, 256, 512, 1024, 2048, 4096, 8192] },
  { type: "placeholderapi_evaluate", placeholder: "%auraskills_level_farming%", operator: "GREATER_THAN_OR_EQUAL", evaluates: [5, 10, 25, 40, 50, 75, 100] },
  { type: "placeholderapi_evaluate", placeholder: "%ujobs_level_miner%", operator: "GREATER_THAN_OR_EQUAL", evaluates: [2, 5, 10, 20, 30, 40, 50] },
  { type: "crafting", item: "BREAD", amount: [32, 64, 128, 256, 512, 1024, 2048] },
  { type: "fishingcertain", item: "COD", amount: [5, 10, 25, 50, 100, 250, 500] },
  { type: "trading", mob: "VILLAGER", amount: [5, 10, 25, 50, 100, 200, 500] },
  { type: "enchanting", amount: [2, 5, 10, 20, 35, 50, 100] },
  { type: "brewing", amount: [2, 5, 10, 20, 35, 50, 100] },
  { type: "smelting", amount: [64, 128, 256, 512, 1024, 2048, 4096] },
  { type: "playtime", amount: [15, 30, 60, 120, 180, 300, 600] }, 
  { type: "breeding", amount: [5, 10, 25, 50, 100, 250, 500] },
  { type: "taming", amount: [2, 5, 10, 20, 35, 50, 100] }
];

const outDir = 'D:/BharatMC/BharatMC V5.0/Plugins/Quests/bukkit/src/main/resources/resources/bukkit/quests';
if (fs.existsSync(path.join(outDir, 'pinata_quests.yml'))) fs.unlinkSync(path.join(outDir, 'pinata_quests.yml'));

let count = 0;
for (let i = 0; i < tiers.length; i++) {
  const tier = tiers[i];
  const numQuests = 15; 
  
  const catDir = path.join(outDir, 'pinata');
  if (!fs.existsSync(catDir)) fs.mkdirSync(catDir, { recursive: true });

  for (let q = 1; q <= numQuests; q++) {
    let questId = `${tier.name}_quest_${q}`;
    let yaml = `display:\n`;
    yaml += `  name: "${tier.color}${tier.label} Key Quest #${q}"\n`;
    yaml += `  lore-normal:\n`;
    yaml += `    - "&7Complete tasks to earn a ${tier.label} Key!"\n`;
    yaml += `tasks:\n`;
    
    let numTasks = Math.floor(i / 2) + 1;
    if (i === 6) numTasks = 4;
    
    for (let t = 1; t <= numTasks; t++) {
      const template = templates[(q * t + i) % templates.length];
      yaml += `  task${t}:\n`;
      yaml += `    type: "${template.type}"\n`;
      
      if (template.amount) {
        yaml += `    amount: ${template.amount[i]}\n`;
      }
      if (template.evaluates) {
        yaml += `    evaluates: "${template.evaluates[i]}"\n`;
        yaml += `    operator: "${template.operator}"\n`;
        yaml += `    placeholder: "${template.placeholder}"\n`;
      }
      if (template.block) {
        yaml += `    block: "${template.block}"\n`;
      }
      if (template.mob && template.type === "mobkilling") {
        yaml += `    mob:\n`;
        yaml += `     - "${template.mob}"\n`;
      }
      if (template.mob && template.type === "trading") {
        yaml += `    mob: "${template.mob}"\n`;
      }
      if (template.item && template.type === "crafting") {
        yaml += `    item:\n`;
        yaml += `      type: "${template.item}"\n`;
      }
      if (template.item && template.type === "fishingcertain") {
        yaml += `    item: "${template.item}"\n`;
      }
    }
    
    yaml += `options:\n`;
    yaml += `  category: "pinata"\n`;
    
    yaml += `rewards:\n`;
    yaml += `  - "${rewards[tier.name]}"\n`;

    fs.writeFileSync(path.join(catDir, `${questId}.yml`), yaml);
    count++;
  }
}

console.log(`${count} Pinata Quests generated as individual files in Quests plugin resources!`);
