const { Client, GatewayIntentBits, ActionRowBuilder, ButtonBuilder, ButtonStyle } = require('discord.js');
const Redis = require('ioredis');
const config = require('./config.json');

// 1. CONFIGURATION
const client = new Client({ 
    intents: [
        GatewayIntentBits.Guilds, 
        GatewayIntentBits.DirectMessages
    ] 
});

const redis = new Redis(config.redis);
const sub = new Redis(config.redis);

client.once('clientReady', () => {
    console.log(`\n🚀 BharatMC Auth Bot is ONLINE as ${client.user.tag}`);
    console.log(`🔗 Connected to Redis at ${config.redis.host}:${config.redis.port}\n`);

    // 2. LISTEN FOR REQUESTS FROM VELOCITY
    sub.subscribe('auth:discord:request', 'auth:discord:link');
});

sub.on('message', async (channel, message) => {
    try {
        if (channel === 'auth:discord:request') {
            // LOGIN APPROVAL FLOW
            const [uuid, username, ip, discordId] = message.split(':');
            const user = await client.users.fetch(discordId);
            
            if (user) {
                const row = new ActionRowBuilder().addComponents(
                    new ButtonBuilder().setCustomId(`auth_approve:${uuid}:${ip}`).setLabel('Approve Login').setStyle(ButtonStyle.Success),
                    new ButtonBuilder().setCustomId(`auth_deny:${uuid}`).setLabel('Block Attempt').setStyle(ButtonStyle.Danger),
                );

                const content = config.messages.login_alert
                    .replace('{username}', username)
                    .replace('{ip}', ip);

                await user.send({ content, components: [row] });
                console.log(`[Auth] Sent login request to ${username} (${discordId})`);
            }
        } 
        else if (channel === 'auth:discord:link') {
            // ACCOUNT LINKING OTP FLOW
            const [uuid, username, target] = message.split(':');
            const otp = Math.floor(100000 + Math.random() * 900000).toString();

            let user = await client.users.fetch(target).catch(() => null);
            if (!user) {
                user = client.users.cache.find(u => u.tag === target || u.username === target);
            }

            if (user) {
                await redis.setex(`auth:link_otp:${uuid}`, 300, otp);
                await redis.setex(`auth:link_discord:${uuid}`, 300, user.id);

                const content = config.messages.link_otp
                    .replace('{username}', username)
                    .replace('{otp}', otp);

                await user.send({ content });
                console.log(`[Link] Sent OTP to ${user.username} for player ${username}`);
            }
        }
    } catch (e) {
        console.error(`[Error] Failed to process ${channel}:`, e.message);
    }
});

client.on('interactionCreate', async interaction => {
    if (!interaction.isButton()) return;

    try {
        const parts = interaction.customId.split(':');
        const action = parts[0];
        const uuid = parts[1];

        if (action === 'auth_approve') {
            const ip = parts[2];
            await redis.publish('auth:discord:response', `${uuid}:${ip}`);
            await interaction.update({ 
                content: '✅ **Login Approved.**\nYou can now return to Minecraft.', 
                components: [] 
            });
        } 
        else if (action === 'auth_deny') {
            await interaction.update({ 
                content: '❌ **Login Blocked.**', 
                components: [] 
            });
        }
    } catch (e) {
        console.error('[Error] Interaction failed:', e.message);
    }
});

client.login(config.token);
