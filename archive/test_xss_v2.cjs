const DOMPurify = require('./bmc/frontend/node_modules/dompurify/dist/purify.cjs.js');

// Mock a minimal window object
const window = {
    document: {
        implementation: {
            createHTMLDocument: () => ({})
        }
    }
};

const purify = DOMPurify(window);

function sanitizeForumHtml(dirty) {
    if (!dirty || typeof dirty !== 'string') return '';
    return purify.sanitize(dirty, {
        ALLOWED_TAGS: [
            'p', 'br', 'b', 'i', 'em', 'strong', 'a', 'img', 'h1', 'h2', 'h3', 'h4', 'h5', 'h6',
            'blockquote', 'ul', 'ol', 'li', 'code', 'pre', 'hr', 'span', 'div',
            'table', 'thead', 'tbody', 'tr', 'th', 'td', 'del', 's', 'sub', 'sup'
        ],
        ALLOWED_ATTR: [
            'href', 'src', 'alt', 'title', 'class', 'style', 'target', 'rel',
            'width', 'height', 'loading'
        ],
        FORBID_TAGS: ['script', 'iframe', 'object', 'embed', 'form', 'input', 'button'],
        FORBID_ATTR: ['onerror', 'onload', 'onclick', 'onmouseover', 'onfocus', 'onblur']
    });
}

const payloads = [
    { name: 'Active Script Tag', input: '<script>alert("xss")</script>Hello' },
    { name: 'Img onerror payload', input: '<img src="x" onerror="alert(1)">' },
    { name: 'Javascript URI in Link', input: '<a href="javascript:alert(1)">Click me</a>' },
    { name: 'SVG Onload payload', input: '<svg onload="alert(1)"><circle r="10"/></svg>' },
    { name: 'Iframe injection', input: '<iframe src="https://evil.com"></iframe>Safe text' }
];

let failed = 0;
for (const p of payloads) {
    const clean = sanitizeForumHtml(p.input);
    console.log(`Checking ${p.name}... Input: "${p.input}", Output: "${clean}"`);
    if (/[<>]|script|onerror|onload|javascript:|iframe|<svg/i.test(clean)) {
        console.error(`❌ FAILED: ${p.name}`);
        failed++;
    } else {
        console.log(`✅ PASSED: ${p.name}`);
    }
}

if (failed === 0) {
    console.log('\nAll XSS sanitization vector tests PASSED!');
    process.exit(0);
} else {
    process.exit(1);
}
