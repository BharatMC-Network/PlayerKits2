import yaml
from collections import OrderedDict

# Read the file
with open(r'Plugins\Bharat-core\src\main\resources\coinshop\tags.yml', 'r', encoding='utf-8') as f:
    content = f.read()

header, tags_section = content.split('\ntags:\n', 1)

# load the tags section
data = yaml.safe_load("tags:\n" + tags_section)
all_tags = data.get('tags', {})

categories = {
    "Common": {
        "price": 200,
        "tags": ["noob", "gamer", "grinder", "survival", "rabbit", "fishy", "leaflet", "spring", "minecraft", "maze", "copper", "apple", "pear", "male"]
    },
    "Rare": {
        "price": 468,
        "tags": ["striker", "ace", "trader", "wealthy", "cool", "hype", "dope", "grindr", "doctor", "giraffe", "kuribo", "kirby", "dolphin"]
    },
    "Epic": {
        "price": 828,
        "tags": ["killer", "slayer", "rampage", "hunter", "warrior", "champion", "master", "clout", "danger", "dangerous", "warden", "blade"]
    },
    "Legendary": {
        "price": 1188,
        "tags": ["god", "assassin", "reaper", "legend", "lifesteal", "prison", "skyblock", "xmas", "halloween", "easter", "santa"]
    },
    "Mythic": {
        "price": 2000,
        "tags": ["mythic", "immortal", "hacker", "rich", "verified", "iq200", "apostle", "vindicator", "keyall", "poseidon", "premium"]
    }
}

new_tags_yml = header + "\n" + "# ---------------------------------------------\n" + "# Tag definitions\n" + "# ---------------------------------------------\n" + "tags:\n"

for cat_name, cat_data in categories.items():
    price = cat_data["price"]
    new_tags_yml += f"  # ================= {cat_name.upper()} TAGS: {price} Coins =================\n"
    for tag_id in cat_data["tags"]:
        if tag_id in all_tags:
            tag_obj = all_tags[tag_id]
            # Update price
            tag_obj["price"] = price
            
            # Serialize this tag object manually to keep it clean
            new_tags_yml += f"  {tag_id}:\n"
            new_tags_yml += f'    name: "{tag_obj["name"]}"\n'
            new_tags_yml += f'    tag-string: "{tag_obj["tag-string"]}"\n'
            new_tags_yml += f'    permission: "{tag_obj.get("permission", "bharatcore.tag." + tag_id)}"\n'
            new_tags_yml += f'    price: {price}\n'
            
            if "lore" in tag_obj:
                new_tags_yml += f'    lore:\n'
                for l in tag_obj["lore"]:
                    new_tags_yml += f'      - "{l}"\n'
            
            if "commands" in tag_obj:
                new_tags_yml += f'    commands:\n'
                for c in tag_obj["commands"]:
                    new_tags_yml += f'      - "{c}"\n'
            new_tags_yml += "\n"

with open(r'Plugins\Bharat-core\src\main\resources\coinshop\tags.yml', 'w', encoding='utf-8') as f:
    f.write(new_tags_yml)

print("Done")
