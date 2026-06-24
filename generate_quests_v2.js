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
  { type: "money", amount: [5000, 10000, 25000, 50000, 100000, 250000, 500000] },
  { type: "blockbreak", block: "OAK_LOG", amount: [128, 256, 512, 1024, 2048, 4096, 8192] },
  { type: "mobs", mob: "ZOMBIE", amount: [25, 50, 100, 250, 500, 1000, 2000] },
  { type: "blockbreak", block: "WHEAT", amount: [128, 256, 512, 1024, 2048, 4096, 8192] },
  { type: "skill_level", skill: "farming", level: [5, 10, 25, 40, 50, 75, 100] },
  { type: "job_level", job: "miner", level: [2, 5, 10, 20, 30, 40, 50] },
  { type: "skill_level", skill: "foraging", level: [5, 10, 25, 40, 50, 75, 100] }
];

let yaml = 'quests:\n';

for (let i = 0; i < tiers.length; i++) {
  const tier = tiers[i];
  const numQuests = 7; // 7 quests per tier
  
  for (let q = 1; q <= numQuests; q++) {
    yaml += `  ${tier.name}_quest_${q}:\n`;
    yaml += `    display:\n`;
    yaml += `      name: "${tier.color}${tier.label} Key Quest #${q}"\n`;
    yaml += `      lore:\n`;
    yaml += `        - "&7Complete tasks to earn a ${tier.label} Key!"\n`;
    yaml += `    tasks:\n`;
    
    // Assign 1 to 4 tasks based on tier progression (0-1: 1 task, 2-3: 2 tasks, 4-5: 3 tasks, 6: 4 tasks)
    let numTasks = Math.floor(i / 2) + 1;
    if (i === 6) numTasks = 4;
    
    for (let t = 1; t <= numTasks; t++) {
      const template = templates[(q + t) % templates.length];
      yaml += `      task${t}:\n`;
      yaml += `        type: "${template.type}"\n`;
      
      if (template.amount) {
        yaml += `        amount: ${template.amount[i]}\n`;
      }
      if (template.level) {
        yaml += `        level: ${template.level[i]}\n`;
      }
      if (template.block) {
        yaml += `        block: "${template.block}"\n`;
      }
      if (template.mob) {
        yaml += `        mob: "${template.mob}"\n`;
      }
      if (template.skill) {
        yaml += `        skill: "${template.skill}"\n`;
      }
      if (template.job) {
        yaml += `        job: "${template.job}"\n`;
      }
    }
    
    yaml += `    rewards:\n`;
    yaml += `      - "${rewards[tier.name]}"\n\n`;
  }
}

fs.writeFileSync('Plugins/BharatSync/src/main/resources/pinata_quests.yml', yaml);
console.log('Quests generated!');
