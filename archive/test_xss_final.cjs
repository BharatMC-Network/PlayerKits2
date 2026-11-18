const DOMPurify = require('./bmc/frontend/node_modules/dompurify/dist/purify.cjs.js');
const { JSDOM } = require('./bmc/backend/node_modules/jsdom');

const window = new JSDOM('').window;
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
        ALLOWED_URI_REGEXP: /^(?:(?:(?:f|ht)tps?|mailto|tel|callto|sms|cid|xmpp):|[^a-z]|[a-z+.\-]+(?:[^a-z+.\-:]|$))/i,
        ADD_ATTR: ['target'],
        FORBID_TAGS: ['script', 'iframe', 'object', 'embed', 'form', 'input', 'button'],
        FORBID_ATTR: ['onerror', 'onload', 'onclick', 'onmouseover', 'onfocus', 'onblur']
    });
}

const payloads = [
    { name: 'Active Script Tag', input: '<script>alert("xss")</script>Hello' },
    { name: 'Img onerror payload', input: '<img src="x" onerror="alert(1)">' },
    { name: 'Javascript URI in Link', input: '<a href="javascript:alert(1)">Click me</a>' },
    { name: 'SVG Onload payload', input: '<svg onload="alert(1)"><circle r="10"/></svg>' },
    { name: 'Iframe injection', input: '<iframe src="https://evil.com"></iframe>Safe text' },
    { name: 'Data URI XSS', input: '<a href="data:text/html;base64,PHNjcmlwdD5hbGVydCgxKTwvc2NyaXB0Pg==">Payload</a>' }
];

let failed = 0;
for (const p of payloads) {
    const clean = sanitizeForumHtml(p.input);
    const hasScript = /script|onerror|onload|javascript:|iframe|<svg/i.test(clean);
    if (hasScript) {
        console.error(`❌ FAILED: ${p.name} -> Cleaned output: "${clean}"`);
        failed++;
    } else {
        console.log(`✅ PASSED: ${p.name} -> Cleaned: "${clean}"`);
    }
}

if (failed === 0) {
    console.log('\nAll XSS sanitization vector tests PASSED!');
    process.exit(0);
} else {
    process.exit(1);
}
