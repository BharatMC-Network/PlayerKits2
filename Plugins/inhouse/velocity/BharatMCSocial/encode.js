/**
 * Helper script to XOR-encode credentials for PluginCredentials.java
 * Usage: node encode.js "YOUR_SECRET_STRING"
 */

const key = 0x4B;

if (process.argv.length < 3) {
    console.error("Usage: node encode.js <string_to_encode>");
    process.exit(1);
}

const input = process.argv[2];
const encoded = Array.from(input).map(c => {
    return c.charCodeAt(0) ^ key;
});

console.log(`Original: "${input}"`);
console.log(`Length:   ${encoded.length} bytes`);
console.log(`Encoded (copy-paste this into PluginCredentials.java):`);
console.log('');
console.log(`    ${encoded.join(',')}`);
console.log('');
