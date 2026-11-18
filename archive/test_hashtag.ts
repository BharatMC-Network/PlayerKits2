const testCases = [
    { desc: "Join BharatMC #bharatmc", expected: true },
    { desc: "#BharatMC", expected: true },
    { desc: "Video description\n#bharatmc", expected: true },
    { desc: "Gaming server | #bharatmc", expected: true },
    { desc: "Join BharatMC #bharatmcgaming", expected: false },
    { desc: "Join BharatMC & #bharatmc", expected: true },
];

const allowedHashtags = ['#bharatmc'];

for (const tc of testCases) {
    const search = tc.desc.toLowerCase();
    const passed = allowedHashtags.some(tag => {
        // Match start of string OR whitespace, followed by the tag, followed by word boundary
        const escaped = tag.replace('#', '\\#');
        const regex = new RegExp(`(^|[\\s|&])(${escaped})\\b`, 'i');
        return regex.test(search);
    });
    console.log(`Desc: "${tc.desc.replace('\n', '\\n')}" | Passed: ${passed} | Expected: ${tc.expected}`);
}
