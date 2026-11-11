const fs = require('fs');
const path = require('path');

function toBase64(file) {
    return 'data:image/png;base64,' + fs.readFileSync(file).toString('base64');
}

const emblemB64 = toBase64('scratch_og/emblem.png');

const slotItems = [
    { it: 'shield', count: '' },
    { it: 'diamond_shovel', count: '' },
    { it: 'diamond_axe', count: '' },
    { it: 'diamond_pickaxe', count: '' },
    { it: 'diamond_sword', count: '' },
    { it: 'diamond_boots', count: '' },
    { it: 'diamond_leggings', count: '' },
    { it: 'diamond_chestplate', count: '' },
    { it: 'diamond_helmet', count: '' },
    { it: 'totem_of_undying', count: '' },
    { it: 'golden_carrot', count: '32' },
    { it: 'cobweb', count: '32' },
    { it: 'cooked_beef', count: '64' },
    { it: 'experience_bottle', count: '64' },
    { it: 'diamond_block', count: '2' },
    { it: 'emerald_block', count: '2' },
    { it: null, count: '' },
    { it: null, count: '' }
];

let slotsSvg = '';
const slotSize = 54;
const gap = 4;
const startX = 545;
const startY = 325;

slotItems.forEach((s, idx) => {
    const col = idx % 9;
    const row = Math.floor(idx / 9);
    const x = startX + col * (slotSize + gap);
    const y = startY + row * (slotSize + gap);

    slotsSvg += `
    <g transform="translate(${x}, ${y})">
      <rect width="${slotSize}" height="${slotSize}" fill="#8B8B8B" />
      <rect x="0" y="0" width="${slotSize}" height="2" fill="#373737" />
      <rect x="0" y="0" width="2" height="${slotSize}" fill="#373737" />
      <rect x="0" y="${slotSize - 2}" width="${slotSize}" height="2" fill="#FFFFFF" />
      <rect x="${slotSize - 2}" y="0" width="2" height="${slotSize}" fill="#FFFFFF" />
  `;

    if (s.it) {
        const itemPath = 'scratch_og/' + s.it + '.png';
        if (fs.existsSync(itemPath)) {
            const b64 = toBase64(itemPath);
            slotsSvg += `
        <image href="${b64}" x="5" y="5" width="44" height="44" style="image-rendering: pixelated;" />
      `;
        }
    }

    if (s.count) {
        slotsSvg += `
      <text x="${slotSize - 4}" y="${slotSize - 5}" text-anchor="end" fill="#3F3F3F" font-family="monospace" font-size="16" font-weight="bold">${s.count}</text>
      <text x="${slotSize - 6}" y="${slotSize - 7}" text-anchor="end" fill="#FFFFFF" font-family="monospace" font-size="16" font-weight="bold">${s.count}</text>
    `;
    }

    slotsSvg += '</g>';
});

const svg = `
<svg xmlns="http://www.w3.org/2000/svg" width="1200" height="630" viewBox="0 0 1200 630">
  <defs>
    <radialGradient id="bg" cx="50%" cy="40%" r="70%">
      <stop offset="0%" stop-color="#161B26" />
      <stop offset="100%" stop-color="#080A0F" />
    </radialGradient>
    <radialGradient id="glow" cx="50%" cy="50%" r="50%">
      <stop offset="0%" stop-color="#00B2FF" stop-opacity="0.35" />
      <stop offset="100%" stop-color="#00B2FF" stop-opacity="0" />
    </radialGradient>
    <filter id="shadow" x="-20%" y="-20%" width="140%" height="140%">
      <feDropShadow dx="0" dy="12" stdDeviation="16" flood-color="#000000" flood-opacity="0.8" />
    </filter>
  </defs>

  <!-- Background -->
  <rect width="1200" height="630" fill="url(#bg)" />

  <!-- Grid decoration lines -->
  <line x1="0" y1="100" x2="1200" y2="100" stroke="rgba(255,255,255,0.05)" stroke-width="1" />
  <line x1="0" y1="530" x2="1200" y2="530" stroke="rgba(255,255,255,0.05)" stroke-width="1" />

  <!-- Top Header bar -->
  <g transform="translate(70, 55)">
    <rect width="140" height="30" rx="6" fill="#FFC107" fill-opacity="0.15" stroke="#FFC107" stroke-width="1.5" />
    <text x="70" y="20" text-anchor="middle" fill="#FFC107" font-family="sans-serif" font-size="13" font-weight="800" letter-spacing="2">SURVIVAL</text>
    
    <text x="160" y="21" fill="#94A3B8" font-family="sans-serif" font-size="14" font-weight="600" letter-spacing="1.5">OFFICIAL STORE PACKAGE</text>
  </g>

  <!-- Left: Product Emblem Showcase with Halo -->
  <circle cx="270" cy="320" r="210" fill="url(#glow)" />
  <image href="${emblemB64}" x="80" y="130" width="380" height="380" filter="url(#shadow)" />

  <!-- Right: Info Header -->
  <g transform="translate(540, 140)">
    <text x="0" y="38" fill="#FFFFFF" font-family="sans-serif" font-size="44" font-weight="900" letter-spacing="-0.5">Elite Rank</text>
    
    <g transform="translate(0, 65)">
      <rect width="110" height="40" rx="8" fill="#10B981" />
      <text x="55" y="27" text-anchor="middle" fill="#000000" font-family="sans-serif" font-size="22" font-weight="900">₹99.00</text>
      
      <text x="130" y="27" fill="#38BDF8" font-family="sans-serif" font-size="16" font-weight="700">⚡ LIFETIME ACCESS • INSTANT DELIVERY</text>
    </g>
  </g>

  <!-- Right: Minecraft Chest GUI Header -->
  <g transform="translate(540, 290)">
    <text x="0" y="18" fill="#55FFFF" font-family="monospace" font-size="16" font-weight="bold" letter-spacing="1">§b INCLUDED KIT ITEMS (CHEST PREVIEW)</text>
  </g>

  <!-- Right: Minecraft Chest GUI Slots Outer Frame -->
  <rect x="535" y="315" width="540" height="136" fill="#C6C6C6" stroke="#FFFFFF" stroke-width="2" />
  <rect x="537" y="317" width="536" height="132" fill="none" stroke="#555555" stroke-width="2" />

  <!-- Slots -->
  ${slotsSvg}

  <!-- Footer Info -->
  <g transform="translate(70, 575)">
    <text x="0" y="0" fill="#64748B" font-family="sans-serif" font-size="14" font-weight="600">PLAY.BHARATMC.NET  •  JAVA &amp; BEDROCK CROSSPLAY  •  SUB-20MS PING</text>
    <text x="1060" y="0" text-anchor="end" fill="#FFC107" font-family="sans-serif" font-size="14" font-weight="800">BHARATMC.NET</text>
  </g>
</svg>
`;

fs.writeFileSync('scratch_og/elite_rank_composite.svg', svg);
console.log('Generated SVG file successfully! Size:', svg.length);

