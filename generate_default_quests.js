const fs = require('fs');
const path = require('path');

const categories = [
  { id: 'mining', name: 'Mining', color: '&8', item: 'IRON_PICKAXE', actionType: 'blockbreak', target: ['STONE', 'COAL_ORE', 'IRON_ORE', 'GOLD_ORE', 'DIAMOND_ORE'] },
  { id: 'farming', name: 'Farming', color: '&e', item: 'IRON_HOE', actionType: 'blockbreak', target: ['WHEAT', 'CARROTS', 'POTATOES', 'BEETROOTS', 'MELON'] },
  { id: 'hunting', name: 'Hunting', color: '&c', item: 'IRON_SWORD', actionType: 'mobkilling', target: ['ZOMBIE', 'SKELETON', 'SPIDER', 'CREEPER', 'ENDERMAN'] },
  { id: 'woodcutting', name: 'Woodcutting', color: '&6', item: 'IRON_AXE', actionType: 'blockbreak', target: ['OAK_LOG', 'BIRCH_LOG', 'SPRUCE_LOG', 'JUNGLE_LOG', 'ACACIA_LOG'] },
  { id: 'fishing', name: 'Fishing', color: '&b', item: 'FISHING_ROD', actionType: 'fishingcertain', target: ['COD', 'SALMON', 'PUFFERFISH', 'TROPICAL_FISH', 'COD'] }
];

function getRewards(tier) {
    let money = 1000 + (tier * 2000); 
    let keys = [];
    if (tier >= 5 && tier < 10) keys.push('vote 1');
    else if (tier >= 10 && tier < 15) keys.push('common 1');
    else if (tier >= 15 && tier < 18) keys.push('rare 1');
    else if (tier >= 18 && tier < 20) keys.push('epic 1');
    else if (tier === 20) keys.push('legendary 1');
    
    let rewards = [`eco give {player} ${money}`];
    for (let k of keys) {
        rewards.push(`crates key give {player} ${k}`);
    }
    
    if (tier >= 10) {
        rewards.push(`shards give {player} ${Math.floor(tier / 2)}`);
    }
    return rewards;
}

const outDir = 'D:/BharatMC/BharatMC V5.0/Plugins/Quests/bukkit/src/main/resources/resources/bukkit/quests';

// Delete the old invalid files if they exist
if (fs.existsSync(path.join(outDir, 'default_quests.yml'))) fs.unlinkSync(path.join(outDir, 'default_quests.yml'));

let count = 0;
for (const cat of categories) {
    // Create category directory
    const catDir = path.join(outDir, cat.id);
    if (!fs.existsSync(catDir)) fs.mkdirSync(catDir, { recursive: true });

    for (let tier = 1; tier <= 20; tier++) {
        let questId = `${cat.id}-tier-${tier}`;
        let amount = tier * 50; 
        
        let targetIndex = Math.min(Math.floor((tier - 1) / 4), 4);
        let currentTarget = cat.target[targetIndex];
        
        let actionDesc = cat.actionType === 'blockbreak' ? 'Break' : (cat.actionType === 'mobkilling' ? 'Kill' : 'Catch');
        
        let yaml = `display:\n`;
        yaml += `  name: "${cat.color}${cat.name} Quest &7- Tier ${tier}"\n`;
        yaml += `  lore-normal:\n`;
        yaml += `    - "&7Complete tasks to progress in ${cat.name}!"\n`;
        yaml += `    - ""\n`;
        yaml += `    - "&7Task:"\n`;
        yaml += `    - " &8- &7${actionDesc} &f${amount} ${currentTarget.replace('_', ' ').toLowerCase()}&7."\n`;
        yaml += `    - ""\n`;
        yaml += `    - "&7Rewards:"\n`;
        let rewardsList = getRewards(tier);
        for (let r of rewardsList) {
            if (r.startsWith('eco')) yaml += `    - " &8- &a$${r.split(' ')[3]}"\n`;
            else if (r.startsWith('crates')) yaml += `    - " &8- &b1x ${r.split(' ')[4].charAt(0).toUpperCase() + r.split(' ')[4].slice(1)} Key"\n`;
            else if (r.startsWith('shards')) yaml += `    - " &8- &d${r.split(' ')[3]}x Shards"\n`;
        }
        yaml += `  lore-started:\n`;
        yaml += `    - ""\n`;
        yaml += `    - "&7Your Progress:"\n`;
        yaml += `    - " &8- &f{task1:progress}&7/${amount} completed."\n`;
        yaml += `  type: "${cat.item}"\n`;
        
        yaml += `tasks:\n`;
        yaml += `  task1:\n`;
        yaml += `    type: "${cat.actionType}"\n`;
        yaml += `    amount: ${amount}\n`;
        
        if (cat.actionType === 'blockbreak') {
            yaml += `    block: "${currentTarget}"\n`;
        } else if (cat.actionType === 'mobkilling') {
            yaml += `    mob:\n`;
            yaml += `     - "${currentTarget}"\n`;
        } else if (cat.actionType === 'fishingcertain') {
            yaml += `    item: "${currentTarget}"\n`;
        }
        
        yaml += `options:\n`;
        yaml += `  category: "${cat.id}"\n`;
        if (tier > 1) {
            yaml += `  requires:\n`;
            yaml += `    - "${cat.id}_tier_${tier - 1}"\n`;
        }
        
        yaml += `rewards:\n`;
        for (let r of rewardsList) {
            yaml += `  - "console: ${r}"\n`;
        }

        fs.writeFileSync(path.join(catDir, `${questId}.yml`), yaml);
        count++;
    }
}

console.log(`${count} Default Quests generated as individual files in Quests plugin resources!`);
