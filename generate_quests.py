import random
import sys
import os

tiers = [
    {'name': 'Vote', 'color': '&a', 'key': 'vote'},
    {'name': 'Common', 'color': '&7', 'key': 'common'},
    {'name': 'Rare', 'color': '&b', 'key': 'rare'},
    {'name': 'Epic', 'color': '&d', 'key': 'epic'},
    {'name': 'Legendary', 'color': '&e', 'key': 'legendary'},
    {'name': 'Ultimate', 'color': '&6', 'key': 'ultimate'},
    {'name': 'Emperor', 'color': '&4', 'key': 'emperor'}
]

tasks_pool = [
    {'name': 'Woodcutter', 'type': 'blockbreak', 'block': 'OAK_LOG', 'amount_base': 32},
    {'name': 'Miner', 'type': 'blockbreak', 'block': 'STONE', 'amount_base': 128},
    {'name': 'Slayer', 'type': 'mobs', 'mob': 'ZOMBIE', 'amount_base': 15},
    {'name': 'Archer', 'type': 'mobs', 'mob': 'SKELETON', 'amount_base': 10},
    {'name': 'Farmer', 'type': 'blockbreak', 'block': 'WHEAT', 'amount_base': 64},
    {'name': 'Fisher', 'type': 'fishing', 'amount_base': 5},
    {'name': 'Capitalist', 'type': 'money', 'amount_base': 1000},
    {'name': 'Excavator', 'type': 'blockbreak', 'block': 'DIRT', 'amount_base': 256},
    {'name': 'Hunter', 'type': 'mobs', 'mob': 'SPIDER', 'amount_base': 15},
    {'name': 'Creeper Bane', 'type': 'mobs', 'mob': 'CREEPER', 'amount_base': 5},
    {'name': 'Lumberjack', 'type': 'blockbreak', 'block': 'SPRUCE_LOG', 'amount_base': 32},
    {'name': 'Digger', 'type': 'blockbreak', 'block': 'SAND', 'amount_base': 128},
    {'name': 'Gem Hunter', 'type': 'blockbreak', 'block': 'DIAMOND_ORE', 'amount_base': 1},
    {'name': 'Gold Rush', 'type': 'blockbreak', 'block': 'GOLD_ORE', 'amount_base': 5},
    {'name': 'Iron Worker', 'type': 'blockbreak', 'block': 'IRON_ORE', 'amount_base': 16}
]

yaml_output = ['quests:']
java_arrays = []

for i, tier in enumerate(tiers):
    tier_idx = i + 1
    java_array = f'    private final String[] tier{tier_idx}Quests = {{'
    quest_ids = []
    
    for j in range(15):
        q_id = f'{tier["key"]}_quest_{j+1}'
        quest_ids.append(f'"{q_id}"')
        
        # Pick 1 task for tier 1-2, 2 for 3-4, 3 for 5-6, 4 for 7
        num_tasks = 1 if tier_idx <= 2 else (2 if tier_idx <= 4 else (3 if tier_idx <= 6 else 4))
        selected_tasks = random.sample(tasks_pool, num_tasks)
        
        yaml_output.append(f'  {q_id}:')
        yaml_output.append(f'    display:')
        yaml_output.append(f'      name: "{tier["color"]}{tier["name"]} Key Quest #{j+1}"')
        yaml_output.append(f'      lore:')
        yaml_output.append(f'        - "&7Complete tasks to earn a {tier["name"]} Key!"')
        yaml_output.append(f'    tasks:')
        
        for idx, t in enumerate(selected_tasks):
            multiplier = tier_idx * 1.5
            amt = int(t['amount_base'] * multiplier)
            if amt == 0: amt = 1
            yaml_output.append(f'      task{idx+1}:')
            yaml_output.append(f'        type: "{t["type"]}"')
            yaml_output.append(f'        amount: {amt}')
            if 'block' in t: yaml_output.append(f'        block: "{t["block"]}"')
            if 'mob' in t: yaml_output.append(f'        mob: "{t["mob"]}"')
            
        yaml_output.append(f'    rewards:')
        yaml_output.append(f'      - "console: crates key give {{player}} {tier["key"]} 1"')
        yaml_output.append('')
        
    java_array += ', '.join(quest_ids) + '};'
    java_arrays.append(java_array)

with open('pinata_quests_generated.yml', 'w') as f:
    f.write('\n'.join(yaml_output))

with open('java_arrays.txt', 'w') as f:
    f.write('\n'.join(java_arrays))
print('Done!')
