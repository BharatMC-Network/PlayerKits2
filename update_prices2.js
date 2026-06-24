const fs = require('fs');

let namecolor = fs.readFileSync('Plugins/Bharat-core/src/main/resources/coinshop/namecolor.yml', 'utf8');
namecolor = namecolor.replace(/white:[\s\S]*?price: \d+/, (m) => m.replace(/price: \d+/, 'price: 0'));
namecolor = namecolor.replace(/gray:[\s\S]*?price: \d+/, (m) => m.replace(/price: \d+/, 'price: 0'));
namecolor = namecolor.replace(/yellow:[\s\S]*?price: \d+/, (m) => m.replace(/price: \d+/, 'price: 0'));
fs.writeFileSync('Plugins/Bharat-core/src/main/resources/coinshop/namecolor.yml', namecolor, 'utf8');

let glow = fs.readFileSync('Plugins/Bharat-core/src/main/resources/coinshop/glow.yml', 'utf8');
glow = glow.replace(/white:[\s\S]*?price: \d+/, (m) => m.replace(/price: \d+/, 'price: 0'));
fs.writeFileSync('Plugins/Bharat-core/src/main/resources/coinshop/glow.yml', glow, 'utf8');

let chat = fs.readFileSync('Plugins/Bharat-core/src/main/resources/coinshop/chatcolor.yml', 'utf8');
chat = chat.replace(/white:[\s\S]*?price: \d+/, (m) => m.replace(/price: \d+/, 'price: 0'));
chat = chat.replace(/gray:[\s\S]*?price: \d+/, (m) => m.replace(/price: \d+/, 'price: 0'));
chat = chat.replace(/dark_gray:[\s\S]*?price: \d+/, (m) => m.replace(/price: \d+/, 'price: 0'));
fs.writeFileSync('Plugins/Bharat-core/src/main/resources/coinshop/chatcolor.yml', chat, 'utf8');
console.log("Done");
