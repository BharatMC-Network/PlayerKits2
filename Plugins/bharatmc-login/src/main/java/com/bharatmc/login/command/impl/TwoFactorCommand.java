package com.bharatmc.login.command.impl;

import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.command.BaseAuthCommand;
import com.bharatmc.login.util.AuthUtils;
import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import com.warrenstrange.googleauth.GoogleAuthenticator;
import com.warrenstrange.googleauth.GoogleAuthenticatorKey;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class TwoFactorCommand extends BaseAuthCommand {

    public TwoFactorCommand(BharatLogin plugin) {
        super(plugin, true, false); // Requires auth: true, Allow Bedrock: false
    }

    @Override
    public List<String> suggest(SimpleCommand.Invocation invocation) {
        String[] args = invocation.arguments();
        if (args.length == 0 || args.length == 1) {
            List<String> subs = Arrays.asList("setup", "confirm", "remove", "disable");
            String current = args.length == 1 ? args[0].toLowerCase() : "";
            java.util.List<String> suggestions = new java.util.ArrayList<>();
            for (String sub : subs) {
                if (sub.startsWith(current)) {
                    suggestions.add(sub);
                }
            }
            return suggestions;
        }
        return Collections.emptyList();
    }

    @Override
    protected void executeCommand(Player player, String[] args) {
        if (args.length < 1) {
            player.sendMessage(AuthUtils.color("§eUsage: /2fa <setup|confirm|remove>"));
            return;
        }

        String sub = args[0].toLowerCase();
        GoogleAuthenticator gAuth = new GoogleAuthenticator();

        if (sub.equals("setup")) {
            if (plugin.getDatabaseManager().has2FA(player.getUsername())) {
                player.sendMessage(AuthUtils.color("§c2FA is already enabled! Use /2fa remove <code> to disable it."));
                return;
            }

            GoogleAuthenticatorKey key = gAuth.createCredentials();
            String secret = resolveSecret(key);

            plugin.getRedisManager().setWithFallback("auth:2fa_setup:" + player.getUniqueId(), secret, 300L);

            sendFallbackQR(player, secret);
        } else if (sub.equals("confirm")) {
            String secret = plugin.getRedisManager().getWithFallback("auth:2fa_setup:" + player.getUniqueId());
            if (secret == null || args.length < 2) {
                player.sendMessage(AuthUtils.color("§cPlease use /2fa setup first."));
                return;
            }
            try {
                int code = Integer.parseInt(args[1]);
                if (plugin.getRedisManager().isTotpCodeUsed(player.getUsername(), code)) {
                    player.sendMessage(AuthUtils.color("§c[2FA] This code was already used. Wait for the next code."));
                    return;
                }
                if (gAuth.authorize(secret, code)) {
                    plugin.getDatabaseManager().set2FASecret(player.getUniqueId(), secret);
                    plugin.getRedisManager().delWithFallback("auth:2fa_setup:" + player.getUniqueId());
                    plugin.getRedisManager().markTotpCodeUsed(player.getUsername(), code);
                    player.sendMessage(AuthUtils.color("§a[2FA] Successfully enabled! Next login: /login <pass> <code>"));
                } else {
                    player.sendMessage(AuthUtils.color("§c[2FA] Invalid code."));
                }
            } catch (NumberFormatException e) {
                player.sendMessage(AuthUtils.color("§c[2FA] Code must be 6 digits."));
            }
        } else if (sub.equals("remove") || sub.equals("disable")) {
            if (!plugin.getDatabaseManager().has2FA(player.getUsername())) {
                player.sendMessage(AuthUtils.color("§c2FA is not enabled on your account."));
                return;
            }
            if (args.length < 2) {
                player.sendMessage(AuthUtils.color("§cUsage: /2fa remove <code>"));
                return;
            }
            String secret = plugin.getDatabaseManager().get2FASecret(player.getUsername());
            try {
                int code = Integer.parseInt(args[1]);
                if (plugin.getRedisManager().isTotpCodeUsed(player.getUsername(), code)) {
                    player.sendMessage(AuthUtils.color("§c[2FA] This code was already used. Wait for the next code."));
                    return;
                }
                if (gAuth.authorize(secret, code)) {
                    plugin.getDatabaseManager().set2FASecret(player.getUniqueId(), null);
                    plugin.getRedisManager().markTotpCodeUsed(player.getUsername(), code);
                    player.sendMessage(AuthUtils.color("§a[2FA] Successfully disabled 2FA for your account."));
                } else {
                    player.sendMessage(AuthUtils.color("§c[2FA] Invalid code."));
                }
            } catch (NumberFormatException e) {
                player.sendMessage(AuthUtils.color("§c[2FA] Code must be 6 digits."));
            }
        }
    }

    private String resolveSecret(GoogleAuthenticatorKey key) {
        return key.getKey();
    }

    private void sendFallbackQR(Player player, String secret) {
        String otpAuth = "otpauth://totp/BharatMC: " + player.getUsername() + "?secret=" + secret + "&issuer=BharatMC";
        String qrUrl = "https://api.qrserver.com/v1/create-qr-code/?size=200x200&data="
                + java.net.URLEncoder.encode(otpAuth, java.nio.charset.StandardCharsets.UTF_8).replace("+", "%20");

        player.sendMessage(Component.empty());
        player.sendMessage(AuthUtils.color("§8§m--------------------------------------------------"));
        player.sendMessage(AuthUtils.color("§6§lTwo-Factor Authentication Setup"));
        player.sendMessage(Component.empty());
        player.sendMessage(AuthUtils.color("§eYour secret key: §f" + secret + " ")
                .append(AuthUtils.color("§a§n[CLICK TO COPY]")
                        .clickEvent(ClickEvent.copyToClipboard(secret))
                        .hoverEvent(net.kyori.adventure.text.event.HoverEvent.showText(
                                AuthUtils.color("§7Click to copy to clipboard")))));
        player.sendMessage(Component.empty());
        player.sendMessage(AuthUtils.color("§eOr scan the QR Code:"));
        player.sendMessage(AuthUtils.color("§b§n[CLICK TO VIEW QR CODE]")
                .clickEvent(ClickEvent.openUrl(qrUrl))
                .hoverEvent(net.kyori.adventure.text.event.HoverEvent.showText(
                        AuthUtils.color("§7Open in browser to scan"))));
        player.sendMessage(Component.empty());
        player.sendMessage(AuthUtils.color("§7Once scanned, type: §f/2fa confirm <code>"));
        player.sendMessage(AuthUtils.color("§8§m--------------------------------------------------"));
        player.sendMessage(Component.empty());
    }
}
