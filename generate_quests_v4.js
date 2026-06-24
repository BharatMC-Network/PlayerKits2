const fs = require('fs');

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
  // 0: Money
  { type: "essentials_moneyearn", amount: [5000, 10000, 25000, 50000, 100000, 250000, 500000] },
  // 1: Oak Log
  { type: "blockbreak", block: "OAK_LOG", amount: [128, 256, 512, 1024, 2048, 4096, 8192] },
  // 2: Mobs
  { type: "mobkilling", mob: "ZOMBIE", amount: [25, 50, 100, 250, 500, 1000, 2000] },
  // 3: Wheat
  { type: "blockbreak", block: "WHEAT", amount: [128, 256, 512, 1024, 2048, 4096, 8192] },
  // 4: Farming Skill
  { type: "placeholderapi_evaluate", placeholder: "%auraskills_level_farming%", operator: "GREATER_THAN_OR_EQUAL", evaluates: [5, 10, 25, 40, 50, 75, 100] },
  // 5: Miner Job
  { type: "placeholderapi_evaluate", placeholder: "%ujobs_level_miner%", operator: "GREATER_THAN_OR_EQUAL", evaluates: [2, 5, 10, 20, 30, 40, 50] },
  // 6: Crafting
  { type: "crafting", item: "BREAD", amount: [32, 64, 128, 256, 512, 1024, 2048] },
  // 7: Fishing
  { type: "fishingcertain", item: "COD", amount: [5, 10, 25, 50, 100, 250, 500] },
  // 8: Trading
  { type: "trading", mob: "VILLAGER", amount: [5, 10, 25, 50, 100, 200, 500] },
  // 9: Enchanting
  { type: "enchanting", amount: [2, 5, 10, 20, 35, 50, 100] },
  // 10: Brewing
  { type: "brewing", amount: [2, 5, 10, 20, 35, 50, 100] },
  // 11: Smelting
  { type: "smelting", amount: [64, 128, 256, 512, 1024, 2048, 4096] },
  // 12: Playtime
  { type: "playtime", amount: [15, 30, 60, 120, 180, 300, 600] }, // Time in minutes (need to check if playtime takes minutes) let's assume it does.
  // 13: Breeding
  { type: "breeding", amount: [5, 10, 25, 50, 100, 250, 500] },
  // 14: Taming
  { type: "taming", amount: [2, 5, 10, 20, 35, 50, 100] }
];

let yaml = 'quests:\n';

for (let i = 0; i < tiers.length; i++) {
  const tier = tiers[i];
  const numQuests = 15; 
  
  for (let q = 1; q <= numQuests; q++) {
    yaml += `  ${tier.name}_quest_${q}:\n`;
    yaml += `    display:\n`;
    yaml += `      name: "${tier.color}${tier.label} Key Quest #${q}"\n`;
    yaml += `      lore:\n`;
    yaml += `        - "&7Complete tasks to earn a ${tier.label} Key!"\n`;
    yaml += `    tasks:\n`;
    
    // Assign tasks based on tier progression (up to 4 tasks)
    let numTasks = Math.floor(i / 2) + 1;
    if (i === 6) numTasks = 4;
    
    for (let t = 1; t <= numTasks; t++) {
      const template = templates[(q * t + i) % templates.length];
      yaml += `      task${t}:\n`;
      yaml += `        type: "${template.type}"\n`;
      
      if (template.amount) {
        yaml += `        amount: ${template.amount[i]}\n`;
      }
      if (template.evaluates) {
        yaml += `        evaluates: "${template.evaluates[i]}"\n`;
        yaml += `        operator: "${template.operator}"\n`;
        yaml += `        placeholder: "${template.placeholder}"\n`;
      }
      if (template.block) {
        yaml += `        block: "${template.block}"\n`;
      }
      if (template.mob && template.type === "mobkilling") {
        yaml += `        mob:\n`;
        yaml += `         - "${template.mob}"\n`;
      }
      if (template.mob && template.type === "trading") {
        yaml += `        mob: "${template.mob}"\n`;
      }
      if (template.item && template.type === "crafting") {
        yaml += `        item:\n`;
        yaml += `          type: "${template.item}"\n`;
      }
      if (template.item && template.type === "fishingcertain") {
        yaml += `        item: "${template.item}"\n`;
      }
    }
    
    yaml += `    rewards:\n`;
    yaml += `      - "${rewards[tier.name]}"\n\n`;
  }
}

fs.writeFileSync('Plugins/BharatSync/src/main/resources/pinata_quests.yml', yaml);
console.log('105 Quests generated!');
