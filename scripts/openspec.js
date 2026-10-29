#!/usr/bin/env node
const fs = require('fs');
const path = require('path');

const args = process.argv.slice(2);
const command = args[0] || 'status';
const openspecDir = path.join(process.cwd(), 'openspec');
const changesDir = path.join(openspecDir, 'changes');

if (!fs.existsSync(openspecDir)) fs.mkdirSync(openspecDir, { recursive: true });
if (!fs.existsSync(changesDir)) fs.mkdirSync(changesDir, { recursive: true });

switch (command) {
    case 'status':
    case 'list': {
        const changes = fs.readdirSync(changesDir, { withFileTypes: true })
            .filter(d => d.isDirectory())
            .map(d => d.name);
        console.log(`\x1b[36mOpenSpec Active Changes (${changes.length}):\x1b[0m`);
        changes.forEach(c => console.log(`  - \x1b[32m${c}\x1b[0m`));
        break;
    }
    case 'change': {
        const sub = args[1];
        const name = args[2];
        if (sub === 'new' && name) {
            const target = path.join(changesDir, name);
            if (!fs.existsSync(target)) fs.mkdirSync(target, { recursive: true });
            fs.writeFileSync(path.join(target, 'proposal.md'), `# Change: ${name}\n\n## Why\n\n## Scope\n`);
            fs.writeFileSync(path.join(target, 'tasks.md'), `# Tasks: ${name}\n\n- [ ] Initial planning\n`);
            console.log(`\x1b[32mCreated change proposal: openspec/changes/${name}\x1b[0m`);
        } else {
            console.log('Usage: openspec change new <feature-name>');
        }
        break;
    }
    default:
        console.log(`OpenSpec CLI v1.0.0\nCommands:\n  openspec list\n  openspec status\n  openspec change new <name>`);
}
