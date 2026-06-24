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
 *  com.velocitypowered.api.command.CommandSource
 *  com.velocitypowered.api.network.ProtocolVersion
 *  com.velocitypowered.api.proxy.Player
 *  net.kyori.adventure.bossbar.BossBar
 *  net.kyori.adventure.bossbar.BossBar$Color
 *  net.kyori.adventure.bossbar.BossBar$Overlay
 *  net.kyori.adventure.text.Component
 *  net.kyori.adventure.text.minimessage.MiniMessage
 *  net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer
 *  net.kyori.adventure.title.Title
 *  net.kyori.adventure.title.Title$Times
 *  net.kyori.adventure.util.Ticks
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bz_0;
import com.jakub.jpremium.library.jakarta.activation.CommandMap;
import com.jakub.jpremium.library.jakarta.activation.MailcapCommandMap;
import com.jakub.jpremium.library.jakarta.mail.Address;
import com.jakub.jpremium.library.jakarta.mail.Message;
import com.jakub.jpremium.library.jakarta.mail.Provider;
import com.jakub.jpremium.library.jakarta.mail.Session;
import com.jakub.jpremium.library.jakarta.mail.Transport;
import com.jakub.jpremium.library.jakarta.mail.internet.InternetAddress;
import com.jakub.jpremium.library.jakarta.mail.internet.MimeMessage;
import com.jakub.jpremium.proxy.api.event.velocity.UserEvent;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.network.ProtocolVersion;
import com.velocitypowered.api.proxy.Player;
import java.time.Duration;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.title.Title;
import net.kyori.adventure.util.Ticks;

/*
 * Renamed from com.jakub.jpremium.bY
 */
public class by_0 {
    private final JPremiumVelocity a;
    private final bz_0 b;
    private final bz_0 c;
    private final Map<UUID, BossBar> d = new ConcurrentHashMap<UUID, BossBar>();
    private static final Provider e = new Provider(Provider.Type.TRANSPORT, "smtp", "com.jakub.jpremium.library.com.sun.mail.smtp.SMTPTransport", "Oracle", "2.0.1");

    public by_0(JPremiumVelocity jPremiumVelocity) {
        this.a = jPremiumVelocity;
        this.b = jPremiumVelocity.a();
        this.c = jPremiumVelocity.b();
        jPremiumVelocity.a(this::a, 1L, TimeUnit.SECONDS);
    }

    public Component a(String string, String string2, String ... stringArray) {
        String string3 = this.c.c(string);
        if (string3 == null) {
            return Component.text((String)("<undefined path: " + string + ">"));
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
        if (string3.startsWith("<")) {
            return MiniMessage.miniMessage().deserialize((Object)string3);
        }
        return LegacyComponentSerializer.legacyAmpersand().deserialize(string3);
    }

    public void a(CommandSource commandSource, String string) {
        Component component;
        if (commandSource != null && (component = this.a(string, "", new String[0])) != null) {
            commandSource.sendMessage(component);
        }
    }

    public void a(CommandSource commandSource, String string, String string2, String ... stringArray) {
        Component component;
        if (Objects.nonNull(commandSource) && (component = this.a(string2, string, stringArray)) != null) {
            commandSource.sendMessage(component);
        }
    }

    public void a(CommandSource commandSource, at_0 at_02, String string, String ... stringArray) {
        String string2;
        Component component;
        if (Objects.nonNull(commandSource) && (component = this.a(string, string2 = at_02.getLastNickname(), stringArray)) != null) {
            commandSource.sendMessage(component);
        }
    }

    public void a(at_0 at_02, String string, String ... stringArray) {
        String string2;
        Component component;
        Player player = this.a.a(at_02);
        if (Objects.nonNull(player) && (component = this.a(string, string2 = player.getUsername(), stringArray)) != null) {
            player.sendMessage(component);
        }
    }

    public void b(at_0 at_02, String string, String ... stringArray) {
        Player player = this.a.a(at_02);
        if (Objects.nonNull(player)) {
            String string2 = player.getUsername();
            Component component = this.a(string, string2, stringArray);
            player.disconnect(component);
        }
    }

    public void c(at_0 at_02, String string, String ... stringArray) {
        Player player = this.a.a(at_02);
        if (Objects.nonNull(player)) {
            String string2 = player.getUsername();
            ProtocolVersion protocolVersion = player.getProtocolVersion();
            Component component = this.a(string, string2, stringArray);
            if (component != null && protocolVersion.getProtocol() >= 47) {
                player.sendActionBar(component);
            }
        }
    }

    public void a(at_0 at_02) {
        ProtocolVersion protocolVersion;
        Player player = this.a.a(at_02);
        if (Objects.nonNull(player) && (protocolVersion = player.getProtocolVersion()).getProtocol() >= 47) {
            player.sendActionBar((Component)Component.empty());
        }
    }

    public void d(at_0 at_02, String string, String ... stringArray) {
        Player player = this.a.a(at_02);
        if (Objects.isNull(player)) {
            return;
        }
        ProtocolVersion protocolVersion = player.getProtocolVersion();
        String string2 = player.getUsername();
        Component component = this.a(string.concat("Title"), string2, stringArray);
        Component component2 = this.a(string.concat("SubTitle"), string2, stringArray);
        Component component3 = this.a(string.concat("Chat"), string2, stringArray);
        int n2 = this.c.a(string.concat("FadeIn"));
        int n3 = this.c.a(string.concat("Stay"));
        int n4 = this.c.a(string.concat("FadeOut"));
        int n5 = protocolVersion.getProtocol();
        if (component != null && component2 != null && n5 >= 47) {
            player.showTitle(Title.title((Component)component, (Component)component2, (Title.Times)Title.Times.times((Duration)Ticks.duration((long)n2), (Duration)Ticks.duration((long)n3), (Duration)Ticks.duration((long)n4))));
        }
        if (component3 != null) {
            player.sendMessage(component3);
        }
    }

    public void a(at_0 at_02, String string, float f2, String ... stringArray) {
        Player player = this.a.a(at_02);
        if (Objects.isNull(player)) {
            return;
        }
        String string2 = player.getUsername();
        ProtocolVersion protocolVersion = player.getProtocolVersion();
        Component component = this.a(string.concat("Title"), string2, stringArray);
        String string3 = this.c.c(string.concat("Color")).toLowerCase(Locale.ROOT);
        String string4 = this.c.c(string.concat("Division")).toLowerCase(Locale.ROOT);
        int n2 = protocolVersion.getProtocol();
        if (component != null && n2 >= 107) {
            if (this.d.containsKey(at_02.getUniqueId())) {
                BossBar bossBar = this.d.get(at_02.getUniqueId());
                bossBar.progress(f2);
                bossBar.name(component);
            } else {
                BossBar bossBar = BossBar.bossBar((Component)component, (float)f2, (BossBar.Color)((BossBar.Color)BossBar.Color.NAMES.valueOr((Object)string3, (Object)BossBar.Color.YELLOW)), (BossBar.Overlay)((BossBar.Overlay)BossBar.Overlay.NAMES.valueOr((Object)string4, (Object)BossBar.Overlay.NOTCHED_6)));
                player.showBossBar(bossBar);
                this.d.put(at_02.getUniqueId(), bossBar);
            }
        }
    }

    public void b(at_0 at_02) {
        Player player = this.a.a(at_02);
        BossBar bossBar = this.d.remove(at_02.getUniqueId());
        if (Objects.isNull(player)) {
            return;
        }
        ProtocolVersion protocolVersion = player.getProtocolVersion();
        int n2 = protocolVersion.getProtocol();
        if (n2 >= 107 && bossBar != null) {
            player.hideBossBar(bossBar);
        }
    }

    public void a(at_0 at_02, String string, String string2, Map<String, String> map) {
        if (!at_02.hasEmailAddress()) {
            return;
        }
        String string3 = this.b.c("mailUser");
        String string4 = this.b.c("mailPassword");
        String string5 = this.b.c("mailHost");
        String string6 = this.b.c("mailName");
        int n2 = this.b.a("mailPort");
        boolean bl2 = this.b.b("mailUseTLS");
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
        float f2 = this.b.a("maximumAuthorisationTime") * 1000;
        for (at_0 at_02 : this.a.m().a()) {
            long l2;
            if (at_02.isLogged() || (l2 = at_02.e()) <= 0L) continue;
            long l3 = l2 - System.currentTimeMillis();
            float f3 = (float)l3 / f2;
            long l4 = l3 / 1000L;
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

