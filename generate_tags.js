const fs = require('fs');
const yaml = require('js-yaml');

const filePath = 'Plugins/Bharat-core/src/main/resources/coinshop/tags.yml';
const content = fs.readFileSync(filePath, 'utf8').replace(/\r\n/g, '\n');

const splitToken = '\ntags:\n';
const parts = content.split(splitToken);
const header = parts[0];
const tagsSection = 'tags:\n' + parts[1];

let data;
try {
    data = yaml.load(tagsSection);
} catch (e) {
    console.error("YAML parse error:", e);
    process.exit(1);
}

const allTags = data.tags || {};

const categories = {
    "Common": {
        price: 200,
        tags: ["noob", "gamer", "grinder", "survival", "rabbit", "fishy", "leaflet", "spring", "minecraft", "maze", "copper", "apple", "pear", "male"]
    },
    "Rare": {
        price: 468,
        tags: ["striker", "ace", "trader", "wealthy", "cool", "hype", "dope", "grindr", "doctor", "giraffe", "kuribo", "kirby", "dolphin"]
    },
    "Epic": {
        price: 828,
        tags: ["killer", "slayer", "rampage", "hunter", "warrior", "champion", "master", "clout", "danger", "dangerous", "warden", "blade"]
    },
    "Legendary": {
        price: 1188,
        tags: ["god", "assassin", "reaper", "legend", "lifesteal", "prison", "skyblock", "xmas", "halloween", "easter", "santa"]
    },
    "Mythic": {
        price: 2000,
        tags: ["mythic", "immortal", "hacker", "rich", "verified", "iq200", "apostle", "vindicator", "keyall", "poseidon", "premium"]
    }
};

let newTagsYml = header + "\n# ---------------------------------------------\n# Tag definitions\n# ---------------------------------------------\ntags:\n";

for (const [catName, catData] of Object.entries(categories)) {
    const price = catData.price;
    newTagsYml += `  # ================= ${catName.toUpperCase()} TAGS: ${price} Coins =================\n`;
    for (const tagId of catData.tags) {
        if (allTags[tagId]) {
            const tagObj = allTags[tagId];
            
            newTagsYml += `  ${tagId}:\n`;
            newTagsYml += `    name: '${tagObj.name.replace(/'/g, "''")}'\n`;
            newTagsYml += `    tag-string: "${tagObj['tag-string'].replace(/"/g, '\\"')}"\n`;
            newTagsYml += `    permission: "${tagObj.permission || ('bharatcore.tag.' + tagId)}"\n`;
            newTagsYml += `    price: ${price}\n`;
            
            if (tagObj.lore) {
                newTagsYml += `    lore:\n`;
                for (const l of tagObj.lore) {
                    newTagsYml += `      - "${l.replace(/"/g, '\\"')}"\n`;
                }
            }
            
            if (tagObj.commands) {
                newTagsYml += `    commands:\n`;
                for (const c of tagObj.commands) {
                    newTagsYml += `      - "${c.replace(/"/g, '\\"')}"\n`;
                }
            }
            newTagsYml += "\n";
        } else {
            console.log("Warning: missing tag", tagId);
        }
    }
}

fs.writeFileSync(filePath, newTagsYml, 'utf8');
console.log("Done");
