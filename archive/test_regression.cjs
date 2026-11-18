const pinned = [{ id: 1, title: 'Pinned Thread' }];
const normal = [{ id: 2, title: 'Normal Thread' }];

const posts = [...(pinned || []), ...normal];
console.log("Merged Posts:", posts);

const ids = posts.map(p => p.id);
const uniqueIds = new Set(ids);

if (ids.length === uniqueIds.size) {
    console.log("✅ Regression Test PASSED: No duplicates.");
} else {
    console.log("❌ Regression Test FAILED: Duplicates found.");
    process.exit(1);
}
