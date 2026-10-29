package com.bharatmc.login.embedded.presentation;

import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class GenerateAuthImages {

    public static class AuthScene {
        public final String filename;
        public final Color bgTop;
        public final Color bgBottom;
        public final Color borderAccent;
        public final String statusVal;
        public final Color statusValColor;
        public final String title;
        public final String subtitle;
        public final Color subtitleColor;
        public final String command;
        public final String commandArgs;
        public final Color commandAccent;
        public final String footer;

        public AuthScene(String filename, Color bgTop, Color bgBottom, Color borderAccent,
                         String statusVal, Color statusValColor,
                         String title, String subtitle, Color subtitleColor,
                         String command, String commandArgs, Color commandAccent,
                         String footer) {
            this.filename = filename;
            this.bgTop = bgTop;
            this.bgBottom = bgBottom;
            this.borderAccent = borderAccent;
            this.statusVal = statusVal;
            this.statusValColor = statusValColor;
            this.title = title;
            this.subtitle = subtitle;
            this.subtitleColor = subtitleColor;
            this.command = command;
            this.commandArgs = commandArgs;
            this.commandAccent = commandAccent;
            this.footer = footer;
        }
    }

    public static void main(String[] args) throws Exception {
        int width = 768;
        int height = 384;

        File logoFile = new File("d:/BharatMC/BharatMC V5.0/bmc/backend/public/assets/logo.png");
        BufferedImage logoImg = null;
        if (logoFile.exists()) {
            logoImg = ImageIO.read(logoFile);
        }

        AuthScene[] scenes = new AuthScene[] {
            // 1. LOGIN (Returning Player)
            new AuthScene(
                "login.png",
                new Color(15, 18, 28), new Color(8, 10, 15),
                new Color(0, 160, 255),
                "Login Required", new Color(0, 200, 255),
                "Welcome Back!",
                "Enter your password in chat to continue", new Color(180, 200, 230),
                "/login", "<password>", new Color(0, 195, 255),
                "play.bharatmc.net   •   Encrypted Session Active"
            ),
            // 2. REGISTER (New Player)
            new AuthScene(
                "register.png",
                new Color(22, 16, 26), new Color(12, 8, 14),
                new Color(255, 120, 20),
                "New Player", new Color(255, 160, 40),
                "Welcome to BharatMC!",
                "First time here? Register your account", new Color(255, 220, 150),
                "/register", "<password> <confirm>", new Color(255, 145, 0),
                "play.bharatmc.net   •   Choose a Strong Password"
            ),
            // 3. TWO_FACTOR (2FA TOTP Required)
            new AuthScene(
                "2fa.png",
                new Color(20, 14, 32), new Color(10, 7, 18),
                new Color(168, 85, 247),
                "2FA Protected", new Color(216, 180, 254),
                "Two-Factor Authentication",
                "Enter your password and 6-digit authenticator code", new Color(233, 213, 255),
                "/login", "<password> <6-digit-code>", new Color(192, 132, 252),
                "play.bharatmc.net   •   Google Authenticator Protected"
            ),
            // 4. WRONG_PASSWORD (Incorrect password / retry)
            new AuthScene(
                "wrong_password.png",
                new Color(32, 12, 16), new Color(16, 6, 8),
                new Color(239, 68, 68),
                "Password Error", new Color(248, 113, 113),
                "Incorrect Password!",
                "Please check Caps Lock and try again", new Color(254, 202, 202),
                "/login", "<password>", new Color(248, 113, 113),
                "play.bharatmc.net   •   Forgot password? Join discord.gg/bharatmc"
            ),
            // 5. SUCCESS (Authenticated / Redirecting)
            new AuthScene(
                "success.png",
                new Color(12, 28, 20), new Color(6, 16, 10),
                new Color(16, 185, 129),
                "Authorized", new Color(52, 211, 153),
                "Login Successful!",
                "Identity verified. Transferring to server...", new Color(167, 243, 208),
                "✦ CONNECTING", "TO LOBBY... ✦", new Color(52, 211, 153),
                "play.bharatmc.net   •   Enjoy your stay on BharatMC!"
            ),
            // 6. LOCKED (Rate limit / Too many attempts)
            new AuthScene(
                "locked.png",
                new Color(34, 10, 10), new Color(18, 5, 5),
                new Color(244, 63, 94),
                "Account Locked", new Color(251, 113, 133),
                "Security Lockout",
                "Too many failed attempts. Temporary 5m cooldown", new Color(254, 205, 211),
                "discord.gg", "/bharatmc (Support)", new Color(251, 113, 133),
                "play.bharatmc.net   •   Contact Support on Discord for Help"
            ),
            // 7. PREMIUM (Bedrock / Mojang Fast-Pass)
            new AuthScene(
                "premium.png",
                new Color(28, 22, 10), new Color(14, 11, 5),
                new Color(245, 158, 11),
                "Fast-Pass", new Color(251, 191, 36),
                "Premium Account Verified",
                "Official Minecraft session detected. Auto-logging in...", new Color(254, 240, 138),
                "✦ FAST-PASS", "ACTIVE ✦", new Color(251, 191, 36),
                "play.bharatmc.net   •   Premium Fast-Pass Enabled"
            )
        };

        File resDir = new File("d:/BharatMC/BharatMC V5.0/Plugins/bharatmc-login/src/main/resources/auth-presentation");
        File rootDir = new File("d:/BharatMC/BharatMC V5.0/Plugins/bharatmc-login/auth-presentation");
        resDir.mkdirs();
        rootDir.mkdirs();

        for (AuthScene scene : scenes) {
            BufferedImage img = createAuthImage(width, height, logoImg, scene);
            ImageIO.write(img, "png", new File(resDir, scene.filename));
            ImageIO.write(img, "png", new File(rootDir, scene.filename));
            System.out.println("Generated auth presentation scene: " + scene.filename);
        }

        // Write default image.png fallback (copy of login.png)
        BufferedImage defaultImg = createAuthImage(width, height, logoImg, scenes[0]);
        ImageIO.write(defaultImg, "png", new File(resDir, "image.png"));
        ImageIO.write(defaultImg, "png", new File(rootDir, "image.png"));

        System.out.println("All 7 auth presentation state images generated successfully!");
    }

    public static BufferedImage createAuthImage(int width, int height, BufferedImage logo, AuthScene scene) {
        BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        // 1. Background gradient
        GradientPaint bgPaint = new GradientPaint(0, 0, scene.bgTop, 0, height, scene.bgBottom);
        g.setPaint(bgPaint);
        g.fillRect(0, 0, width, height);

        // Outer borders
        g.setColor(new Color(45, 55, 75));
        g.drawRect(0, 0, width - 1, height - 1);
        g.setColor(scene.borderAccent);
        g.drawRect(1, 1, width - 3, height - 3);

        // 2. Left HUD Wing: Quick Controls (x=20, y=24, w=156, h=336)
        int leftX = 20;
        int leftY = 24;
        int leftW = 156;
        int leftH = 336;

        g.setColor(new Color(12, 15, 22, 230));
        g.fill(new RoundRectangle2D.Float(leftX, leftY, leftW, leftH, 16, 16));
        g.setColor(new Color(50, 65, 90));
        g.draw(new RoundRectangle2D.Float(leftX, leftY, leftW, leftH, 16, 16));

        g.setFont(new Font("SansSerif", Font.BOLD, 13));
        g.setColor(new Color(255, 190, 40));
        int titleLeftW = g.getFontMetrics().stringWidth("CONTROLS");
        g.drawString("CONTROLS", leftX + (leftW - titleLeftW) / 2, leftY + 30);
        g.setColor(new Color(60, 75, 100));
        g.drawLine(leftX + 16, leftY + 42, leftX + leftW - 16, leftY + 42);

        int keyY = leftY + 60;
        drawCompactKeybind(g, leftX + 14, keyY, "SHIFT", "Guide Book", new Color(0, 160, 255));
        drawCompactKeybind(g, leftX + 14, keyY + 84, "Q", "Web Store", new Color(46, 204, 113));
        drawCompactKeybind(g, leftX + 14, keyY + 168, "F", "Discord", new Color(165, 105, 240));

        // 3. Right HUD Wing: Server Info / Security (x=width - 176, y=24, w=156, h=336)
        int rightX = width - 176;
        int rightY = 24;
        int rightW = 156;
        int rightH = 336;

        g.setColor(new Color(12, 15, 22, 230));
        g.fill(new RoundRectangle2D.Float(rightX, rightY, rightW, rightH, 16, 16));
        g.setColor(new Color(50, 65, 90));
        g.draw(new RoundRectangle2D.Float(rightX, rightY, rightW, rightH, 16, 16));

        g.setFont(new Font("SansSerif", Font.BOLD, 13));
        g.setColor(scene.statusValColor);
        int titleRightW = g.getFontMetrics().stringWidth("STATUS");
        g.drawString("STATUS", rightX + (rightW - titleRightW) / 2, rightY + 30);
        g.setColor(new Color(60, 75, 100));
        g.drawLine(rightX + 16, rightY + 42, rightX + rightW - 16, rightY + 42);

        int infoY = rightY + 60;
        drawInfoBadge(g, rightX + 14, infoY, "AUTH STATE", scene.statusVal, scene.statusValColor);
        drawInfoBadge(g, rightX + 14, infoY + 84, "REGION", "India / Asia", new Color(255, 170, 0));
        drawInfoBadge(g, rightX + 14, infoY + 168, "SECURITY", "Argon2id", new Color(0, 180, 255));

        // 4. Center Primary Column: EXACTLY CENTERED AT X = width / 2 (384px)
        int centerX = width / 2;

        // Center Logo or Text
        int logoDrawW = 160;
        int logoDrawH = 100;
        int logoX = centerX - (logoDrawW / 2);
        int logoY = 22;

        if (logo != null) {
            g.drawImage(logo, logoX, logoY, logoDrawW, logoDrawH, null);
        } else {
            g.setFont(new Font("SansSerif", Font.BOLD, 38));
            g.setColor(new Color(255, 153, 0));
            String name = "BHARATMC";
            int nw = g.getFontMetrics().stringWidth(name);
            g.drawString(name, centerX - (nw / 2), logoY + 65);
        }

        // Subtitle / Greeting
        int textStartY = logoY + logoDrawH + 16;
        g.setFont(new Font("SansSerif", Font.BOLD, 22));
        g.setColor(Color.WHITE);
        int titleW = g.getFontMetrics().stringWidth(scene.title);
        g.drawString(scene.title, centerX - (titleW / 2), textStartY + 16);

        g.setFont(new Font("SansSerif", Font.BOLD, 13));
        g.setColor(scene.subtitleColor);
        int subW = g.getFontMetrics().stringWidth(scene.subtitle);
        g.drawString(scene.subtitle, centerX - (subW / 2), textStartY + 38);

        // Command Box centered exactly
        int boxW = 380;
        drawCommandBox(g, centerX - (boxW / 2), textStartY + 54, boxW, 60,
                scene.command, scene.commandArgs, scene.commandAccent);

        // Footer note centered exactly
        g.setFont(new Font("SansSerif", Font.BOLD, 12));
        g.setColor(new Color(125, 145, 175));
        int footW = g.getFontMetrics().stringWidth(scene.footer);
        g.drawString(scene.footer, centerX - (footW / 2), height - 20);

        g.dispose();
        return img;
    }

    private static void drawCompactKeybind(Graphics2D g, int x, int y, String key, String label, Color badgeColor) {
        int badgeW = 54;
        int badgeH = 26;
        g.setColor(new Color(24, 30, 44));
        g.fill(new RoundRectangle2D.Float(x, y, badgeW, badgeH, 6, 6));
        g.setColor(badgeColor);
        g.draw(new RoundRectangle2D.Float(x, y, badgeW, badgeH, 6, 6));

        g.setFont(new Font("SansSerif", Font.BOLD, 12));
        g.setColor(Color.WHITE);
        int kw = g.getFontMetrics().stringWidth(key);
        g.drawString(key, x + (badgeW - kw) / 2, y + 18);

        g.setFont(new Font("SansSerif", Font.BOLD, 13));
        g.setColor(new Color(240, 245, 255));
        g.drawString(label, x + badgeW + 10, y + 18);
    }

    private static void drawInfoBadge(Graphics2D g, int x, int y, String title, String val, Color valColor) {
        g.setFont(new Font("SansSerif", Font.BOLD, 11));
        g.setColor(new Color(135, 155, 185));
        g.drawString(title, x, y + 12);

        g.setFont(new Font("SansSerif", Font.BOLD, 13));
        g.setColor(valColor);
        g.drawString(val, x, y + 30);
    }

    private static void drawCommandBox(Graphics2D g, int x, int y, int w, int h, String cmd, String args, Color accent) {
        g.setColor(new Color(10, 12, 18));
        g.fill(new RoundRectangle2D.Float(x, y, w, h, 10, 10));
        g.setColor(accent);
        g.draw(new RoundRectangle2D.Float(x, y, w, h, 10, 10));

        g.setFont(new Font("Monospaced", Font.BOLD, 19));
        g.setColor(accent);
        g.drawString(cmd + " ", x + 18, y + 38);

        int cmdW = g.getFontMetrics().stringWidth(cmd + " ");
        g.setColor(new Color(235, 240, 250));
        g.drawString(args, x + 18 + cmdW, y + 38);
    }
}
