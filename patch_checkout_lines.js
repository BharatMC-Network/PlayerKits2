const fs = require('fs');
const filePath = 'bmc/frontend/src/pages/CheckoutPage.tsx';
let content = fs.readFileSync(filePath, 'utf8');
const isCRLF = content.includes('\r\n');
const eol = isCRLF ? '\r\n' : '\n';
let lines = content.split(eol);

// 1. Add isSubmittingOrderRef
const refIdx = lines.findIndex(l => l.includes('const calculationRequestIdRef = useRef<number>(0);'));
if (refIdx !== -1 && !lines.some(l => l.includes('isSubmittingOrderRef'))) {
    lines.splice(refIdx + 1, 0, '    const isSubmittingOrderRef = useRef<boolean>(false);');
}

// 2. Guard empty cart useEffect
const effectIdx = lines.findIndex(l => l.includes('if (!hasCheckedCart) return;'));
if (effectIdx !== -1) {
    lines[effectIdx] = '        if (!hasCheckedCart || isSubmittingOrderRef.current) return;';
}

// 3. Update handlePlaceOrder
const handleIdx = lines.findIndex(l => l.includes('const handlePlaceOrder = async () => {'));
if (handleIdx !== -1) {
    lines.splice(handleIdx + 1, 0, '        isSubmittingOrderRef.current = true;');
}

// 4. Update catch blocks to reset isSubmittingOrderRef.current = false
const catchOrderIdx = lines.findIndex(l => l.includes('console.error(\'Order error:\', error);'));
if (catchOrderIdx !== -1) {
    lines.splice(catchOrderIdx, 0, '            isSubmittingOrderRef.current = false;');
}

const catchPayUIdx = lines.findIndex(l => l.includes('console.error("PayU payment failed:", payUError);'));
if (catchPayUIdx !== -1) {
    lines.splice(catchPayUIdx, 0, '                            isSubmittingOrderRef.current = false;');
}

fs.writeFileSync(filePath, lines.join(eol), 'utf8');
console.log('Successfully patched CheckoutPage.tsx!');

