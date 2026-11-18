const fs = require('fs');
const filePath = 'bmc/frontend/src/pages/CheckoutPage.tsx';
let content = fs.readFileSync(filePath, 'utf8');
const isCRLF = content.includes('\r\n');
const eol = isCRLF ? '\r\n' : '\n';
let lines = content.split(eol);

// 1. Add "100% Wallet Pay / Max Coins" button near the input
// Find line 1035: <span className="text-emerald-400 font-bold text-sm">- {currency === 'INR' ? '₹' : '$'}{Number(bmcDiscountAmount).toFixed(2)}</span>
const discountSpanIdx = lines.findIndex(l => l.includes("className=\"text-emerald-400 font-bold text-sm\">- {currency === 'INR'"));
if (discountSpanIdx !== -1) {
    const maxBtnCode = [
        '                                            <button',
        '                                                type="button"',
        '                                                onClick={() => setBmcPointsToUse(Math.min(balance, maxUsableTotal))}',
        '                                                className="px-2 py-1 bg-amber-500/20 hover:bg-amber-500/30 text-amber-400 border border-amber-500/30 rounded text-xs font-bold transition-colors"',
        '                                            >',
        '                                                Max',
        '                                            </button>'
    ];
    lines.splice(discountSpanIdx + 1, 0, ...maxBtnCode);
    console.log('Added Max button');
}

// 2. Fix the Pay button content on line 1742-1763:
// When isFullyPaidByBMC is true, do not render UPI/card icons!
content = lines.join(eol);
lines = content.split(eol);

const payBtnIconsIdx = lines.findIndex(l => l.includes("{/* Payment Provider Icons right inside button */}"));
if (payBtnIconsIdx !== -1) {
    // Find where the icons block ends (before </>)
    const endIconsIdx = lines.findIndex((l, idx) => idx > payBtnIconsIdx && l.includes("</>"));
    if (endIconsIdx !== -1) {
        const replacementIcons = [
            '                                                {/* Payment Provider Icons (Shown only if not 100% BMC coins) */}',
            '                                                {isFullyPaidByBMC ? (',
            '                                                    <div className="flex items-center gap-1.5 text-xs shrink-0 font-bold text-slate-950">',
            '                                                        <span>🪙</span>',
            '                                                        <FaArrowRight className="text-[10px] text-slate-950 ml-1 group-hover:translate-x-1 transition-transform" />',
            '                                                    </div>',
            '                                                ) : currency === \'INR\' ? (',
            '                                                    <div className="flex items-center gap-1.5 text-xs shrink-0">',
            '                                                        <SiGooglepay className="text-base text-[#4285F4] hover:scale-110 transition-transform" title="Google Pay" />',
            '                                                        <span className="text-black/30">|</span>',
            '                                                        <SiPhonepe className="text-sm text-[#5f259f] hover:scale-110 transition-transform" title="PhonePe" />',
            '                                                        <span className="text-black/30">|</span>',
            '                                                        <SiPaytm className="text-base text-[#00b9f5] hover:scale-110 transition-transform" title="Paytm" />',
            '                                                        <span className="text-black/30">|</span>',
            '                                                        <FaCcMastercard className="text-base text-[#EB001B] hover:scale-110 transition-transform" title="Mastercard" />',
            '                                                        <FaCcVisa className="text-base text-[#1A1F71] hover:scale-110 transition-transform" title="Visa" />',
            '                                                        <FaArrowRight className="text-[10px] text-slate-950 ml-1 group-hover:translate-x-1 transition-transform" />',
            '                                                    </div>',
            '                                                ) : (',
            '                                                    <div className="flex items-center gap-1.5 text-xs shrink-0">',
            '                                                        <FaCcMastercard className="text-base text-[#EB001B] hover:scale-110 transition-transform" title="Mastercard" />',
            '                                                        <span className="text-black/30">|</span>',
            '                                                        <FaCcVisa className="text-base text-[#1A1F71] hover:scale-110 transition-transform" title="Visa" />',
            '                                                        <FaArrowRight className="text-[10px] text-slate-950 ml-1 group-hover:translate-x-1 transition-transform" />',
            '                                                    </div>',
            '                                                )}'
        ];
        lines.splice(payBtnIconsIdx, (endIconsIdx - payBtnIconsIdx), ...replacementIcons);
        console.log('Replaced Pay button icons');
    }
}

fs.writeFileSync(filePath, lines.join(eol), 'utf8');
console.log('Successfully updated CheckoutPage.tsx!');

