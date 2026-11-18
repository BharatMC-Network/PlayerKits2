const fs = require('fs');
const filePath = 'bmc/backend/controllers/orderController.ts';
let content = fs.readFileSync(filePath, 'utf8');
const isCRLF = content.includes('\r\n');
const eol = isCRLF ? '\r\n' : '\n';
let lines = content.split(eol);

console.log('Total lines:', lines.length);

// 1. Target check 1 (around line 827-887)
const checkStartIdx = lines.findIndex(l => l.includes("const { PlayerVerification, Op } = require('../models');"));
console.log('checkStartIdx:', checkStartIdx);

if (checkStartIdx !== -1) {
    // Find where the verification ends (around console.log('✅ Player verified for BMC coin purchase (spending coins):', playerToCheck);)
    const checkEndIdx = lines.findIndex((l, idx) => idx > checkStartIdx && l.includes("console.log('✅ Player verified for BMC coin purchase"));
    console.log('checkEndIdx:', checkEndIdx);

    if (checkEndIdx !== -1) {
        const replacementLines = [
            "            // Verify spending coins: Verify player exists in users table and has registered account",
            "            const { User, Op } = require('../models');",
            "            const playerToCheck = (finalGiftTo && finalGiftTo.trim()) ? finalGiftTo.trim() : finalIgn;",
            "            let lookupNames = [playerToCheck];",
            "            if (finalPlayerType === 'bedrock') {",
            "                if (playerToCheck.startsWith('.')) {",
            "                    lookupNames.push(playerToCheck.substring(1));",
            "                } else {",
            "                    lookupNames.push('.' + playerToCheck);",
            "                }",
            "            }",
            "            const registeredUser = await User.findOne({",
            "                where: {",
            "                    minecraft_username: {",
            "                        [Op.iLike]: { [Op.any]: lookupNames }",
            "                    }",
            "                }",
            "            });",
            "            if (!registeredUser) {",
            "                return res.status(403).json({",
            "                    success: false,",
            "                    message: 'Player not registered on server. Please join the server first to register your account.',",
            "                    verificationStatus: 'not_registered',",
            "                    requiresVerification: true,",
            "                    verificationSteps: [",
            "                        'Join the Minecraft server (play.bharatmc.net)',",
            "                        'Type /register in-game to set your account password',",
            "                        'Return to web store to make purchases'",
            "                    ]",
            "                });",
            "            }",
            "            console.log('✅ Player verified for BMC coin purchase from users table:', playerToCheck);"
        ];

        lines.splice(checkStartIdx, (checkEndIdx - checkStartIdx + 1), ...replacementLines);
        console.log('Successfully replaced Check 1');
    }
}

content = lines.join(eol);
lines = content.split(eol);

// 2. Target check 2: Deducting coins from user in place of player_verifications
const deductStartIdx = lines.findIndex(l => l.includes("// Find PlayerVerification record (coins stored in player_verifications.coins, not users.wallet_balance)"));
console.log('deductStartIdx:', deductStartIdx);

if (deductStartIdx !== -1) {
    // Find where the transaction block starts
    const lockIdx = lines.findIndex((l, idx) => idx > deductStartIdx && l.includes("const lockTarget = userId ? `wallet:${userId}` : `pv:${playerVerification.id}`;"));
    console.log('lockIdx:', lockIdx);

    if (lockIdx !== -1) {
        const replacementDeductLookup = [
            "                // Unified V5: Deduct BMC coins directly from users.wallet_balance",
            "                const targetUserId = userId || (user ? user.id : null);",
            "                let targetUser = null;",
            "                if (targetUserId) {",
            "                    targetUser = await prisma.users.findUnique({ where: { id: targetUserId } });",
            "                }",
            "                if (!targetUser && user?.minecraft_username) {",
            "                    targetUser = await prisma.users.findFirst({",
            "                        where: {",
            "                            minecraft_username: { equals: user.minecraft_username, mode: 'insensitive' }",
            "                        }",
            "                    });",
            "                }",
            "                if (!targetUser) {",
            "                    console.error(`❌ Coin payment failed: User not found for ${user?.minecraft_username || finalIgn}`);",
            "                    await newOrder.update({",
            "                        status: 'Failed',",
            "                        failure_reason: 'Player not registered on server. Please join the server first.',",
            "                        payment_status: 'failed'",
            "                    });",
            "                    return res.status(400).json({",
            "                        message: 'Player not registered on server. Please join the server first.',",
            "                        orderId: newOrder.id,",
            "                        status: 'failed',",
            "                        requiresLinking: false,",
            "                        errorCode: 'PLAYER_NOT_FOUND'",
            "                    });",
            "                }",
            "                const coinAmountToDeduct = orderPrice;",
            "                if (coinAmount && !isNaN(parseFloat(coinAmount)) && parseFloat(coinAmount) > 0) {",
            "                    const frontendCoinAmount = parseFloat(coinAmount);",
            "                    const difference = Math.abs(frontendCoinAmount - orderPrice);",
            "                    if (difference > 1) {",
            "                        console.warn(`⚠️ Frontend coinAmount (${frontendCoinAmount.toFixed(2)}) differs from backend (${orderPrice.toFixed(2)}). Difference: ${difference.toFixed(2)}. Using backend calculation.`);",
            "                    }",
            "                }"
        ];

        // Replace up to lockTarget
        lines.splice(deductStartIdx, (lockIdx - deductStartIdx), ...replacementDeductLookup);
        console.log('Successfully replaced Deduct Lookup');
    }
}

content = lines.join(eol);
lines = content.split(eol);

// 3. Update prisma transaction inside lock:
// Replace player_verifications updateMany with users.updateMany on wallet_balance
const lockLineIdx = lines.findIndex(l => l.includes("const lockTarget = userId ? `wallet:${userId}` : `pv:${playerVerification.id}`;"));
if (lockLineIdx !== -1) {
    lines[lockLineIdx] = "                    const lockTarget = `wallet:${targetUser.id}`;";
}

// Find updateRes
const updateResIdx = lines.findIndex(l => l.includes("const updateRes = await (tx as any).player_verifications.updateMany({"));
if (updateResIdx !== -1) {
    const endUpdateResIdx = lines.findIndex((l, idx) => idx > updateResIdx && l.includes("if (updateRes.count === 0) {"));
    if (endUpdateResIdx !== -1) {
        const replacementTxUpdate = [
            "                            const updateRes = await tx.users.updateMany({",
            "                                where: {",
            "                                    id: targetUser.id,",
            "                                    wallet_balance: { gte: coinAmountToDeduct }",
            "                                },",
            "                                data: {",
            "                                    wallet_balance: { decrement: coinAmountToDeduct },",
            "                                    last_seen: new Date()",
            "                                }",
            "                            });"
        ];
        lines.splice(updateResIdx, (endUpdateResIdx - updateResIdx), ...replacementTxUpdate);
        console.log('Successfully replaced updateRes in tx');
    }
}

content = lines.join(eol);
lines = content.split(eol);

// Find updatedPv
const updatedPvIdx = lines.findIndex(l => l.includes("const updatedPv = await (tx as any).player_verifications.findUnique({"));
if (updatedPvIdx !== -1) {
    const endPvIdx = lines.findIndex((l, idx) => idx > updatedPvIdx && l.includes("const prevBalance = newBalance + coinAmountToDeduct;"));
    if (endPvIdx !== -1) {
        const replacementBal = [
            "                            const updatedUser = await tx.users.findUnique({",
            "                                where: { id: targetUser.id },",
            "                                select: { wallet_balance: true }",
            "                            });",
            "                            const newBalance = Number(updatedUser?.wallet_balance || 0);"
        ];
        lines.splice(updatedPvIdx, (endPvIdx - updatedPvIdx), ...replacementBal);
        console.log('Successfully replaced balance check');
    }
}

// 4. Update Refund logic if command fails
content = lines.join(eol);
lines = content.split(eol);

const refundPvIdx = lines.findIndex(l => l.includes("await (tx as any).player_verifications.update({"));
if (refundPvIdx !== -1) {
    const endRefundIdx = lines.findIndex((l, idx) => idx > refundPvIdx && l.includes("const currentBalance = Number(playerToRefund?.coins || 0);"));
    if (endRefundIdx !== -1) {
        const replacementRefund = [
            "                                await tx.users.update({",
            "                                    where: { id: targetUser.id },",
            "                                    data: {",
            "                                        wallet_balance: { increment: coinAmountToDeduct },",
            "                                        last_seen: new Date()",
            "                                    }",
            "                                });",
            "",
            "                                const userToRefund = await tx.users.findUnique({",
            "                                    where: { id: targetUser.id },",
            "                                    select: { wallet_balance: true }",
            "                                });",
            "                                const currentBalance = Number(userToRefund?.wallet_balance || 0);"
        ];
        lines.splice(refundPvIdx, (endRefundIdx - refundPvIdx + 1), ...replacementRefund);
        console.log('Successfully replaced refund logic');
    }
}

// 5. Update wallet top-up crediting logic (Adding BMC to users.wallet_balance)
content = lines.join(eol);
lines = content.split(eol);

const topupIdx = lines.findIndex(l => l.includes("console.log(`💰 Adding ${bmcAmount} BMC to player_verifications.coins for order ${order.id}`);"));
if (topupIdx !== -1) {
    const endTopupIdx = lines.findIndex((l, idx) => idx > topupIdx && l.includes("const result = { balanceBefore, balanceAfter };"));
    if (endTopupIdx !== -1) {
        const replacementTopup = [
            "            console.log(`💰 Adding ${bmcAmount} BMC to users.wallet_balance for order ${order.id}`);",
            "            const { User, WalletTransaction: WT } = require('../models');",
            "            const { sequelize } = require('../models/index');",
            "            let matchedUser = await User.findOne({",
            "                where: sequelize.where(",
            "                    sequelize.fn('LOWER', sequelize.col('minecraft_username')),",
            "                    order.minecraft_username.toLowerCase()",
            "                )",
            "            });",
            "            if (!matchedUser) {",
            "                return res.status(404).json({",
            "                    success: false,",
            "                    message: 'Player not found in users table. Please join the server first.'",
            "                });",
            "            }",
            "            const balanceBefore = parseFloat(matchedUser.wallet_balance || 0);",
            "            const balanceAfter = balanceBefore + bmcAmount;",
            "            await matchedUser.update({ wallet_balance: balanceAfter, last_seen: new Date() });",
            "            await WT.create({",
            "                user_id: matchedUser.id,",
            "                minecraft_username: matchedUser.minecraft_username,",
            "                transaction_type: 'deposit',",
            "                amount: bmcAmount,",
            "                balance_before: balanceBefore,",
            "                balance_after: balanceAfter,",
            "                description: `Wallet top-up via ${order.payment_method || 'Manual'} - Order #${order.id} (Manual verification by ${req.user?.username || 'Admin'})`,",
            "                reference_type: 'payment',",
            "                reference_id: order.id,",
            "                status: 'completed',",
            "                transaction_hash: require('crypto').randomBytes(16).toString('hex')",
            "            });"
        ];
        lines.splice(topupIdx, (endTopupIdx - topupIdx), ...replacementTopup);
        console.log('Successfully replaced topup crediting logic');
    }
}

fs.writeFileSync(filePath, lines.join(eol), 'utf8');
console.log('Finished updating orderController.ts successfully!');

