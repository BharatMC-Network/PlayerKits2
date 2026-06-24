const fs = require('fs');

// tags.yml
let content = fs.readFileSync('Plugins/Bharat-core/src/main/resources/coinshop/tags.yml', 'utf8');
content = content.replace(
`  male:
    name: '<#5D36EB><bold>Male Tag'
    tag-string: "&#5D36EBᴍ&#5449E8ᴀ&#4B5BE4ʟ&#4968DFᴇ &#4775DA♂"
    permission: "bharatcore.tag.male"
    price: 200
    lore:
      - "<gray>Click here to select this tag."
    commands:
      - "[givepermission] bharatcore.tag.male"`, 
`  male:
    name: '<#5D36EB><bold>Male Tag'
    tag-string: "&#5D36EBᴍ&#5449E8ᴀ&#4B5BE4ʟ&#4968DFᴇ &#4775DA♂"
    permission: "bharatcore.tag.male"
    price: 0
    lore:
      - "<gray>Click here to select this tag."
    commands:
      - "[givepermission] bharatcore.tag.male"

  female:
    name: '<#FF69B4><bold>Female Tag'
    tag-string: "&#FF69B4ꜰ&#FF85C2ᴇ&#FF9ED0ᴍ&#FFB8DFᴀ&#FFD1EDʟ&#FFEBFBᴇ &#FF69B4♀"
    permission: "bharatcore.tag.female"
    price: 0
    lore:
      - "<gray>Click here to select this tag."
    commands:
      - "[givepermission] bharatcore.tag.female"`);
fs.writeFileSync('Plugins/Bharat-core/src/main/resources/coinshop/tags.yml', content, 'utf8');

// chatcolor.yml
let chat = fs.readFileSync('Plugins/Bharat-core/src/main/resources/coinshop/chatcolor.yml', 'utf8');
chat = chat.replace(/name: "<white><bold>WHITE"[\s\S]*?price: 588/, 'name: "<white><bold>WHITE"\n    color-tag: "<white>"\n    price: 0');
chat = chat.replace(/name: "<gray><bold>GRAY"[\s\S]*?price: 588/, 'name: "<gray><bold>GRAY"\n    color-tag: "<gray>"\n    price: 0');
chat = chat.replace(/name: "<dark_gray><bold>DARK GRAY"[\s\S]*?price: 588/, 'name: "<dark_gray><bold>DARK GRAY"\n    color-tag: "<dark_gray>"\n    price: 0');
fs.writeFileSync('Plugins/Bharat-core/src/main/resources/coinshop/chatcolor.yml', chat, 'utf8');

// glow.yml
let glow = fs.readFileSync('Plugins/Bharat-core/src/main/resources/coinshop/glow.yml', 'utf8');
glow = glow.replace(/name: "<white><bold>WHITE GLOW"[\s\S]*?price: 588/, 'name: "<white><bold>WHITE GLOW"\n    color-tag: "<white>"\n    price: 0');
fs.writeFileSync('Plugins/Bharat-core/src/main/resources/coinshop/glow.yml', glow, 'utf8');

// namecolor.yml
let namecolor = fs.readFileSync('Plugins/Bharat-core/src/main/resources/coinshop/namecolor.yml', 'utf8');
namecolor = namecolor.replace(/name: "<white><bold>WHITE"[\s\S]*?price: 588/, 'name: "<white><bold>WHITE"\n    color-tag: "<white>"\n    price: 0');
namecolor = namecolor.replace(/name: "<gray><bold>GRAY"[\s\S]*?price: 588/, 'name: "<gray><bold>GRAY"\n    color-tag: "<gray>"\n    price: 0');
namecolor = namecolor.replace(/name: "<yellow><bold>YELLOW"[\s\S]*?price: 588/, 'name: "<yellow><bold>YELLOW"\n    color-tag: "<yellow>"\n    price: 0');
fs.writeFileSync('Plugins/Bharat-core/src/main/resources/coinshop/namecolor.yml', namecolor, 'utf8');

console.log("Done");
