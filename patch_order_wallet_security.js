const fs = require('fs');
const filePath = 'bmc/backend/controllers/orderController.ts';
let content = fs.readFileSync(filePath, 'utf8');
const isCRLF = content.includes('\r\n');
const eol = isCRLF ? '\r\n' : '\n';
let lines = content.split(eol);

// 1. In Check 1 (lines around 830):
// Ensure we verify the PURCHASER (finalIgn), NOT the gift recipient (finalGiftTo),
// because the coins will be deducted from the PURCHASER's wallet!
const verifyPurchaserTarget = "const playerToCheck = (finalGiftTo && finalGiftTo.trim()) ? finalGiftTo.trim() : finalIgn;";
const verifyPurchaserReplacement = "// Security Fix: Always verify the PURCHASER's account because coins are deducted from the purchaser's wallet\n            const playerToCheck = finalIgn;";

if (content.includes(verifyPurchaserTarget)) {
    content = content.replace(verifyPurchaserTarget, verifyPurchaserReplacement);
    console.log('Fixed purchaser verification');
}

// 2. In Transaction deduction (line 2011 & line 2023):
// Ensure user_id in wallet_transactions is targetUser.id (not undefined userId)
const txUserIdTarget = `                                user_id: userId,
                                amount: -coinAmountToDeduct,`;
const txUserIdReplacement = `                                user_id: targetUser.id,
                                minecraft_username: targetUser.minecraft_username,
                                amount: -coinAmountToDeduct,`;

if (content.includes(txUserIdTarget)) {
    content = content.replace(txUserIdTarget, txUserIdReplacement);
    console.log('Fixed wallet_transaction user_id on deduction');
}

// 3. Fix transactionId generation to use targetUser.id
const txIdTarget = "transactionId = `BMC-${Date.now()}-${userId}`;";
const txIdReplacement = "transactionId = `BMC-${Date.now()}-${targetUser.id}`;";
if (content.includes(txIdTarget)) {
    content = content.replace(txIdTarget, txIdReplacement);
    console.log('Fixed transactionId generation');
}

// 4. In Refund block:
const refundUserIdTarget = `                                    user_id: userId,
                                    amount: coinAmountToDeduct,`;
const refundUserIdReplacement = `                                    user_id: targetUser.id,
                                    minecraft_username: targetUser.minecraft_username,
                                    amount: coinAmountToDeduct,`;
if (content.includes(refundUserIdTarget)) {
    content = content.replace(refundUserIdTarget, refundUserIdReplacement);
    console.log('Fixed refund user_id');
}

// 5. In isFullyPaidByBmc calculation (line 3457):
// Use strict zero-cents rounding logic:
const calcBmcTarget = "const isFullyPaidByBmc = grandTotal <= 0.01 && (bmcPointsToUse > 0);";
const calcBmcReplacement = "const isFullyPaidByBmc = (Math.round(grandTotal * 100) / 100 <= 0.01) && (bmcPointsToUse > 0);";
if (content.includes(calcBmcTarget)) {
    content = content.replace(calcBmcTarget, calcBmcReplacement);
    console.log('Fixed isFullyPaidByBmc rounding');
}

fs.writeFileSync(filePath, content, 'utf8');
console.log('Successfully patched orderController.ts for wallet security!');

