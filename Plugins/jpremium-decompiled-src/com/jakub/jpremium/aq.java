/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jakub.jpremium.library.jakarta.activation.CommandMap
 *  com.jakub.jpremium.library.jakarta.activation.MailcapCommandMap
 *  com.jakub.jpremium.library.jakarta.mail.Address
 *  com.jakub.jpremium.library.jakarta.mail.Message
 *  com.jakub.jpremium.library.jakarta.mail.Message$RecipientType
 *  com.jakub.jpremium.library.jakarta.mail.Provider
 *  com.jakub.jpremium.library.jakarta.mail.Provider$Type
 *  com.jakub.jpremium.library.jakarta.mail.Session
 *  com.jakub.jpremium.library.jakarta.mail.Transport
 *  com.jakub.jpremium.library.jakarta.mail.internet.InternetAddress
 *  com.jakub.jpremium.library.jakarta.mail.internet.MimeMessage
 *  net.md_5.bungee.UserConnection
 *  net.md_5.bungee.api.ChatColor
 *  net.md_5.bungee.api.ChatMessageType
 *  net.md_5.bungee.api.CommandSender
 *  net.md_5.bungee.api.ProxyServer
 *  net.md_5.bungee.api.chat.BaseComponent
 *  net.md_5.bungee.api.chat.TextComponent
 *  net.md_5.bungee.api.connection.PendingConnection
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 *  net.md_5.bungee.protocol.DefinedPacket
 *  net.md_5.bungee.protocol.Protocol
 *  net.md_5.bungee.protocol.packet.BossBar
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ar;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.library.jakarta.activation.CommandMap;
import com.jakub.jpremium.library.jakarta.activation.MailcapCommandMap;
import com.jakub.jpremium.library.jakarta.mail.Address;
import com.jakub.jpremium.library.jakarta.mail.Message;
import com.jakub.jpremium.library.jakarta.mail.Provider;
import com.jakub.jpremium.library.jakarta.mail.Session;
import com.jakub.jpremium.library.jakarta.mail.Transport;
import com.jakub.jpremium.library.jakarta.mail.internet.InternetAddress;
import com.jakub.jpremium.library.jakarta.mail.internet.MimeMessage;
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.connection.PendingConnection;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.packet.BossBar;

public class aq {
    private final JPremium a;
    private final ProxyServer b;
    private final ar c;
    private final ar d;
    private static final Provider e = new Provider(Provider.Type.TRANSPORT, "smtp", "com.jakub.jpremium.library.com.sun.mail.smtp.SMTPTransport", "Oracle", "2.0.1");

    public aq(JPremium jPremium) {
        this.a = jPremium;
        this.b = jPremium.getProxy();
        this.c = jPremium.a();
        this.d = jPremium.b();
        jPremium.a(this::a, 1L, TimeUnit.SECONDS);
    }

    public BaseComponent a(String string, String string2, String ... stringArray) {
        String string3 = this.d.c(string);
        if (string3 == null) {
            return TextComponent.fromLegacy((String)("<undefined path: " + string + ">"));
        }
        if (string3.isEmpty()) {
            return null;
        }
        for (int i2 = 0; i2 < stringArray.length; i2 += 2) {
            string3 = string3.replace(stringArray[i2], stringArray[i2 + 1]);
        }
        if (string2 != null) {
            string3 = string3.replace("%nickname%", string2);
        }
        string3 = ChatColor.translateAlternateColorCodes((char)'&', (String)string3);
        return TextComponent.fromLegacy((String)string3);
    }

    public void a(CommandSender commandSender, String string) {
        BaseComponent baseComponent;
        if (commandSender != null && (baseComponent = this.a(string, "", new String[0])) != null) {
            commandSender.sendMessage(baseComponent);
        }
    }

    public void a(CommandSender commandSender, String string, String string2, String ... stringArray) {
        BaseComponent baseComponent;
        if (Objects.nonNull(commandSender) && (baseComponent = this.a(string2, string, stringArray)) != null) {
            commandSender.sendMessage(baseComponent);
        }
    }

    public void a(CommandSender commandSender, at_0 at_02, String string, String ... stringArray) {
        String string2;
        BaseComponent baseComponent;
        if (Objects.nonNull(commandSender) && (baseComponent = this.a(string, string2 = at_02.getLastNickname(), stringArray)) != null) {
            commandSender.sendMessage(baseComponent);
        }
    }

    public void a(at_0 at_02, String string, String ... stringArray) {
        String string2;
        BaseComponent baseComponent;
        ProxiedPlayer proxiedPlayer = this.a.a(at_02);
        if (Objects.nonNull(proxiedPlayer) && (baseComponent = this.a(string, string2 = proxiedPlayer.getName(), stringArray)) != null) {
            proxiedPlayer.sendMessage(baseComponent);
        }
    }

    public void b(at_0 at_02, String string, String ... stringArray) {
        ProxiedPlayer proxiedPlayer = this.a.a(at_02);
        if (Objects.nonNull(proxiedPlayer)) {
            String string2 = proxiedPlayer.getName();
            BaseComponent baseComponent = this.a(string, string2, stringArray);
            proxiedPlayer.disconnect(baseComponent);
        }
    }

    public void c(at_0 at_02, String string, String ... stringArray) {
        ProxiedPlayer proxiedPlayer = this.a.a(at_02);
        if (Objects.nonNull(proxiedPlayer)) {
            String string2 = proxiedPlayer.getName();
            PendingConnection pendingConnection = proxiedPlayer.getPendingConnection();
            BaseComponent baseComponent = this.a(string, string2, stringArray);
            if (baseComponent != null && pendingConnection.getVersion() >= 47) {
                proxiedPlayer.sendMessage(ChatMessageType.ACTION_BAR, baseComponent);
            }
        }
    }

    public void a(at_0 at_02) {
        PendingConnection pendingConnection;
        ProxiedPlayer proxiedPlayer = this.a.a(at_02);
        if (Objects.nonNull(proxiedPlayer) && (pendingConnection = proxiedPlayer.getPendingConnection()).getVersion() >= 47) {
            proxiedPlayer.sendMessage(ChatMessageType.ACTION_BAR, (BaseComponent)new TextComponent(""));
        }
    }

    public void d(at_0 at_02, String string, String ... stringArray) {
        ProxiedPlayer proxiedPlayer = this.a.a(at_02);
        if (Objects.isNull(proxiedPlayer)) {
            return;
        }
        PendingConnection pendingConnection = proxiedPlayer.getPendingConnection();
        String string2 = proxiedPlayer.getName();
        BaseComponent baseComponent = this.a(string.concat("Title"), string2, stringArray);
        BaseComponent baseComponent2 = this.a(string.concat("SubTitle"), string2, stringArray);
        BaseComponent baseComponent3 = this.a(string.concat("Chat"), string2, stringArray);
        int n2 = this.d.a(string.concat("FadeIn"));
        int n3 = this.d.a(string.concat("Stay"));
        int n4 = this.d.a(string.concat("FadeOut"));
        int n5 = pendingConnection.getVersion();
        if (baseComponent != null && baseComponent2 != null && n5 >= 47) {
            this.b.createTitle().title(baseComponent).subTitle(baseComponent2).fadeIn(n2).stay(n3).fadeOut(n4).send(proxiedPlayer);
        }
        if (baseComponent3 != null) {
            proxiedPlayer.sendMessage(baseComponent3);
        }
    }

    public void a(at_0 at_02, String string, float f2, String ... stringArray) {
        ProxiedPlayer proxiedPlayer = this.a.a(at_02);
        if (Objects.isNull(proxiedPlayer)) {
            return;
        }
        String string2 = proxiedPlayer.getName();
        PendingConnection pendingConnection = proxiedPlayer.getPendingConnection();
        BaseComponent baseComponent = this.a(string.concat("Title"), string2, stringArray);
        BossBar bossBar = new BossBar(at_02.getUniqueId(), 0);
        int n2 = this.a(this.d.c(string.concat("Color")));
        int n3 = this.b(this.d.c(string.concat("Division")));
        int n4 = pendingConnection.getVersion();
        if (baseComponent != null && n4 >= 107) {
            bossBar.setColor(n2);
            bossBar.setDivision(n3);
            bossBar.setHealth(f2);
            bossBar.setFlags((byte)2);
            bossBar.setTitle(baseComponent);
            proxiedPlayer.unsafe().sendPacket((DefinedPacket)bossBar);
        }
    }

    private int a(String string) {
        if (string == null) {
            return 4;
        }
        return switch (string.toUpperCase(Locale.ROOT)) {
            case "PINK" -> 0;
            case "BLUE" -> 1;
            case "RED" -> 2;
            case "GREEN" -> 3;
            case "YELLOW" -> 4;
            case "PURPLE" -> 5;
            case "WHITE" -> 6;
            default -> 4;
        };
    }

    private int b(String string) {
        if (string == null) {
            return 1;
        }
        return switch (string.toUpperCase(Locale.ROOT)) {
            case "PROGRESS" -> 0;
            case "NOTCHED_6" -> 1;
            case "NOTCHED_10" -> 2;
            case "NOTCHED_12" -> 3;
            case "NOTCHED_20" -> 4;
            default -> 1;
        };
    }

    public void b(at_0 at_02) {
        ProxiedPlayer proxiedPlayer = this.a.a(at_02);
        if (Objects.isNull(proxiedPlayer)) {
            return;
        }
        PendingConnection pendingConnection = proxiedPlayer.getPendingConnection();
        BossBar bossBar = new BossBar(at_02.getUniqueId(), 1);
        int n2 = pendingConnection.getVersion();
        if (n2 >= 107) {
            proxiedPlayer.unsafe().sendPacket((DefinedPacket)bossBar);
        }
    }

    public void a(at_0 at_02, String string, String string2, Map<String, String> map) {
        if (!at_02.hasEmailAddress()) {
            return;
        }
        String string3 = this.c.c("mailUser");
        String string4 = this.c.c("mailPassword");
        String string5 = this.c.c("mailHost");
        String string6 = this.c.c("mailName");
        int n2 = this.c.a("mailPort");
        boolean bl2 = this.c.b("mailUseTLS");
        for (Map.Entry<String, String> session : map.entrySet()) {
            string2 = string2.replace(session.getKey(), session.getValue());
        }
        Properties properties = new Properties();
        properties.setProperty("mail.smtp.host", string5);
        properties.setProperty("mail.smtp.port", String.valueOf(n2));
        if (!string4.isEmpty()) {
            properties.setProperty("mail.smtp.auth", "true");
        }
        if (n2 == 465) {
            properties.setProperty("mail.smtp.ssl.enable", "true");
        } else {
            properties.setProperty("mail.smtp.starttls.enable", String.valueOf(bl2));
        }
        try {
            Session exception = Session.getInstance((Properties)properties, null);
            exception.setProvider(e);
            MimeMessage mimeMessage = new MimeMessage(exception);
            InternetAddress internetAddress = new InternetAddress(string3, string6);
            InternetAddress internetAddress2 = new InternetAddress(at_02.getEmailAddress());
            Thread.currentThread().setContextClassLoader(this.getClass().getClassLoader());
            ((MailcapCommandMap)CommandMap.getDefaultCommandMap()).addMailcap("text/html;; x-java-content-handler=com.sun.mail.handlers.text_html");
            mimeMessage.setFrom((Address)internetAddress);
            mimeMessage.addRecipient(Message.RecipientType.TO, (Address)internetAddress2);
            mimeMessage.setSubject(string, "UTF-8");
            mimeMessage.setContent((Object)string2, "text/html; charset=UTF-8");
            if (string4.isEmpty()) {
                Transport.send((Message)mimeMessage);
            } else {
                Transport.send((Message)mimeMessage, (String)string3, (String)string4);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void a() {
        float f2 = this.c.a("maximumAuthorisationTime") * 1000;
        for (at_0 at_02 : this.a.k().a()) {
            UserConnection userConnection;
            long l2;
            if (at_02.isLogged() || (l2 = at_02.e()) <= 0L) continue;
            long l3 = l2 - System.currentTimeMillis();
            float f3 = (float)l3 / f2;
            long l4 = l3 / 1000L;
            ProxiedPlayer proxiedPlayer = this.a.a(at_02);
            if (!(proxiedPlayer instanceof UserConnection) || !Objects.equals(proxiedPlayer = (userConnection = (UserConnection)proxiedPlayer).getCh().getDecodeProtocol(), Protocol.GAME)) continue;
            String string = at_02.isRegistered() ? "loginErrorTimeElapsed" : "registerErrorTimeElapsed";
            String string2 = at_02.isRegistered() ? "loginBossBarTimer" : "registerBossBarTimer";
            String string3 = at_02.isRegistered() ? "loginActionBarTimer" : "registerActionBarTimer";
            String[] stringArray = new String[]{"%time%", String.valueOf(l4), "%captcha_code%", at_02.j()};
            if (l3 <= 0L) {
                this.a.a(new UserEvent.FailedLogin(at_02, null, UserEvent.FailedLogin.Reason.TIMEOUT));
                this.b(at_02, string, new String[0]);
                continue;
            }
            this.a(at_02, string2, f3, stringArray);
            this.c(at_02, string3, stringArray);
        }
    }
}

