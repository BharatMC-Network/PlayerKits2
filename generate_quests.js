const fs = require('fs');

const tiers = [
    {name: 'Vote', color: '&a', key: 'vote', baseCoin: 1, baseShard: 50},
    {name: 'Common', color: '&7', key: 'common', baseCoin: 2, baseShard: 100},
    {name: 'Rare', color: '&b', key: 'rare', baseCoin: 5, baseShard: 250},
    {name: 'Epic', color: '&d', key: 'epic', baseCoin: 10, baseShard: 500},
    {name: 'Legendary', color: '&e', key: 'legendary', baseCoin: 25, baseShard: 1000},
    {name: 'Ultimate', color: '&6', key: 'ultimate', baseCoin: 100, baseShard: 2500},
    {name: 'Emperor', color: '&4', key: 'emperor', baseCoin: 350, baseShard: 5000}
];

const tasks_pool = [
    {name: 'Woodcutter', type: 'blockbreak', block: 'OAK_LOG', amount_base: 32},
    {name: 'Miner', type: 'blockbreak', block: 'STONE', amount_base: 128},
    {name: 'Slayer', type: 'mobs', mob: 'ZOMBIE', amount_base: 15},
    {name: 'Archer', type: 'mobs', mob: 'SKELETON', amount_base: 10},
    {name: 'Farmer', type: 'blockbreak', block: 'WHEAT', amount_base: 64},
    {name: 'Fisher', type: 'fishing', amount_base: 5},
    {name: 'Capitalist', type: 'money', amount_base: 1000},
    {name: 'Excavator', type: 'blockbreak', block: 'DIRT', amount_base: 256},
    {name: 'Hunter', type: 'mobs', mob: 'SPIDER', amount_base: 15},
    {name: 'Creeper Bane', type: 'mobs', mob: 'CREEPER', amount_base: 5},
    {name: 'Lumberjack', type: 'blockbreak', block: 'SPRUCE_LOG', amount_base: 32},
    {name: 'Digger', type: 'blockbreak', block: 'SAND', amount_base: 128},
    {name: 'Gem Hunter', type: 'blockbreak', block: 'DIAMOND_ORE', amount_base: 1},
    {name: 'Gold Rush', type: 'blockbreak', block: 'GOLD_ORE', amount_base: 5},
    {name: 'Iron Worker', type: 'blockbreak', block: 'IRON_ORE', amount_base: 16}
];

function getRandomTasks(num) {
    const shuffled = [...tasks_pool].sort(() => 0.5 - Math.random());
    return shuffled.slice(0, num);
}

const rewardTypes = ['key', 'coins', 'shards'];

let yaml_output = ['quests:'];
let java_arrays = [];

for (let i = 0; i < tiers.length; i++) {
    let tier = tiers[i];
    let tier_idx = i + 1;
    let java_array = `    private final String[] tier${tier_idx}Quests = {`;
    let quest_ids = [];
    
    for (let j = 0; j < 15; j++) {
        let q_id = `${tier.key}_quest_${j+1}`;
        quest_ids.push(`"${q_id}"`);
        
        let num_tasks = tier_idx <= 2 ? 1 : (tier_idx <= 4 ? 2 : (tier_idx <= 6 ? 3 : 4));
        let selected_tasks = getRandomTasks(num_tasks);
        
        // Pick a random reward type
        let rewardType = rewardTypes[Math.floor(Math.random() * rewardTypes.length)];
        let titleName = "Key";
        let loreReward = `a ${tier.name} Key`;
        let rewardCommand = `console: crates key give {player} ${tier.key} 1`;
        
        if (rewardType === 'coins') {
            titleName = "Coins";
            let maxExtra = tier.baseCoin >= 350 ? 150 : Math.floor(tier.baseCoin * 0.5);
            let coinAmt = tier.baseCoin + Math.floor(Math.random() * maxExtra);
            loreReward = `${coinAmt} BMC Coins`;
            rewardCommand = `console: bmc give {player} ${coinAmt}`;
        } else if (rewardType === 'shards') {
            titleName = "Shards";
            let shardAmt = tier.baseShard + Math.floor(Math.random() * (tier.baseShard * 0.5));
            loreReward = `${shardAmt} Shards`;
            rewardCommand = `console: shards give {player} ${shardAmt}`;
        }
        
        yaml_output.push(`  ${q_id}:`);
        yaml_output.push(`    display:`);
        yaml_output.push(`      name: "${tier.color}${tier.name} ${titleName} Quest #${j+1}"`);
        yaml_output.push(`      lore:`);
        yaml_output.push(`        - "&7Complete tasks to earn ${loreReward}!"`);
        yaml_output.push(`    tasks:`);
        
        selected_tasks.forEach((t, idx) => {
            let multiplier = tier_idx * 1.5;
            let amt = Math.floor(t.amount_base * multiplier);
            if (amt === 0) amt = 1;
            yaml_output.push(`      task${idx+1}:`);
            yaml_output.push(`        type: "${t.type}"`);
            yaml_output.push(`        amount: ${amt}`);
            if (t.block) yaml_output.push(`        block: "${t.block}"`);
            if (t.mob) yaml_output.push(`        mob: "${t.mob}"`);
        });
        
        yaml_output.push(`    rewards:`);
        yaml_output.push(`      - "${rewardCommand}"`);
        yaml_output.push('');
    }
    
    java_array += quest_ids.join(', ') + '};';
    java_arrays.push(java_array);
}

fs.writeFileSync('D:\\BharatMC\\BharatMC V5.0\\Plugins\\BharatSync\\pinata_quests_template.yml', yaml_output.join('\n'));
fs.writeFileSync('D:\\BharatMC\\BharatMC V5.0\\java_arrays.txt', java_arrays.join('\n'));
console.log('Done generating mixed rewards!');
