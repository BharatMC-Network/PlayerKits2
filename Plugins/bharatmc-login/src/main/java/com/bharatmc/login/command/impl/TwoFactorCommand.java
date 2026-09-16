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
            player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Usage:</gray> <gradient:#00C9FF:#92FE9D>/2fa <setup|confirm|remove></gradient>"));
            return;
        }

        String sub = args[0].toLowerCase();
        GoogleAuthenticator gAuth = new GoogleAuthenticator();

        if (sub.equals("setup")) {
            if (plugin.getDatabaseManager().has2FA(player.getUsername())) {
                player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ 2FA</gradient> <dark_gray>»</dark_gray> <gray>2FA is already enabled! Use</gray> <gradient:#00C9FF:#92FE9D>/2fa remove <code></gradient> <gray>to disable it.</gray>"));
                return;
            }

            GoogleAuthenticatorKey key = gAuth.createCredentials();
            String secret = resolveSecret(key);

            plugin.getRedisManager().setWithFallback("auth:2fa_setup:" + player.getUniqueId(), secret, 300L);

            sendFallbackQR(player, secret);
        } else if (sub.equals("confirm")) {
            String secret = plugin.getRedisManager().getWithFallback("auth:2fa_setup:" + player.getUniqueId());
            if (secret == null || args.length < 2) {
                player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ 2FA</gradient> <dark_gray>»</dark_gray> <gray>Please run</gray> <gradient:#00C9FF:#92FE9D>/2fa setup</gradient> <gray>first before confirming.</gray>"));
                return;
            }
            try {
                int code = Integer.parseInt(args[1]);
                if (plugin.getRedisManager().isTotpCodeUsed(player.getUsername(), code)) {
                    player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ 2FA</gradient> <dark_gray>»</dark_gray> <gray>This 2FA code was already used. Wait for the next code on your authenticator app.</gray>"));
                    return;
                }
                if (gAuth.authorize(secret, code)) {
                    plugin.getDatabaseManager().set2FASecret(player.getUniqueId(), secret);
                    plugin.getRedisManager().delWithFallback("auth:2fa_setup:" + player.getUniqueId());
                    plugin.getRedisManager().markTotpCodeUsed(player.getUsername(), code);
                    player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <green>2FA successfully enabled!</green> <gray>Next login will require:</gray> <gradient:#00C9FF:#92FE9D>/login <password> <code></gradient>"));
                } else {
                    player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ 2FA</gradient> <dark_gray>»</dark_gray> <gray>Invalid 2FA code. Please verify the time on your phone and try again.</gray>"));
                }
            } catch (NumberFormatException e) {
                player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ 2FA</gradient> <dark_gray>»</dark_gray> <gray>2FA code must be exactly 6 digits.</gray>"));
            }
        } else if (sub.equals("remove") || sub.equals("disable")) {
            if (!plugin.getDatabaseManager().has2FA(player.getUsername())) {
                player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ 2FA</gradient> <dark_gray>»</dark_gray> <gray>2FA is not enabled on your account.</gray>"));
                return;
            }
            if (args.length < 2) {
                player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Usage:</gray> <gradient:#00C9FF:#92FE9D>/2fa remove <code></gradient>"));
                return;
            }
            String secret = plugin.getDatabaseManager().get2FASecret(player.getUsername());
            try {
                int code = Integer.parseInt(args[1]);
                if (plugin.getRedisManager().isTotpCodeUsed(player.getUsername(), code)) {
                    player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ 2FA</gradient> <dark_gray>»</dark_gray> <gray>This 2FA code was already used. Wait for the next code.</gray>"));
                    return;
                }
                if (gAuth.authorize(secret, code)) {
                    plugin.getDatabaseManager().set2FASecret(player.getUniqueId(), null);
                    plugin.getRedisManager().markTotpCodeUsed(player.getUsername(), code);
                    player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <green>Successfully disabled 2FA for your account.</green>"));
                } else {
                    player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ 2FA</gradient> <dark_gray>»</dark_gray> <gray>Invalid 2FA code.</gray>"));
                }
            } catch (NumberFormatException e) {
                player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ 2FA</gradient> <dark_gray>»</dark_gray> <gray>2FA code must be exactly 6 digits.</gray>"));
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
        player.sendMessage(AuthUtils.color("<dark_gray>--------------------------------------------------</dark_gray>"));
        player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D><b>Two-Factor Authentication Setup</b></gradient>"));
        player.sendMessage(Component.empty());
        player.sendMessage(AuthUtils.color("<gray>Your secret key: </gray><yellow>" + secret + "</yellow> ")
                .append(AuthUtils.color("<gradient:#00C9FF:#92FE9D><u>[CLICK TO COPY]</u></gradient>")
                        .clickEvent(ClickEvent.copyToClipboard(secret))
                        .hoverEvent(net.kyori.adventure.text.event.HoverEvent.showText(
                                AuthUtils.color("<gray>Click to copy key to clipboard</gray>")))));
        player.sendMessage(Component.empty());
        player.sendMessage(AuthUtils.color("<gray>Or scan QR Code in Google/Microsoft Authenticator:</gray>"));
        player.sendMessage(AuthUtils.color("<aqua><u>[CLICK TO VIEW QR CODE]</u></aqua>")
                .clickEvent(ClickEvent.openUrl(qrUrl))
                .hoverEvent(net.kyori.adventure.text.event.HoverEvent.showText(
                        AuthUtils.color("<gray>Open QR code in browser to scan</gray>"))));
        player.sendMessage(Component.empty());
        player.sendMessage(AuthUtils.color("<gray>Once added, type:</gray> <gradient:#00C9FF:#92FE9D>/2fa confirm <code></gradient>"));
        player.sendMessage(AuthUtils.color("<dark_gray>--------------------------------------------------</dark_gray>"));
        player.sendMessage(Component.empty());
    }
}
