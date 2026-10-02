import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class GenerateAuthImages {

    public static void main(String[] args) throws Exception {
        // 768 x 384 = 6 x 3 map tiles (each tile 128x128)
        // 225% more pixels than 512x256, crystal-clear on phones and PCs!
        int width = 768;
        int height = 384;

        File logoFile = new File("d:/BharatMC/BharatMC V5.0/bmc/backend/public/assets/logo.png");
        BufferedImage logoImg = null;
        if (logoFile.exists()) {
            logoImg = ImageIO.read(logoFile);
        }

        // Generate Register image
        BufferedImage registerImg = createAuthImage(width, height, logoImg, false);
        // Generate Login image
        BufferedImage loginImg = createAuthImage(width, height, logoImg, true);

        // Save locations: both resources and plugin runtime folder
        File resDir = new File("d:/BharatMC/BharatMC V5.0/Plugins/bharatmc-login/src/main/resources/auth-presentation");
        File rootDir = new File("d:/BharatMC/BharatMC V5.0/Plugins/bharatmc-login/auth-presentation");
        resDir.mkdirs();
        rootDir.mkdirs();

        ImageIO.write(registerImg, "png", new File(resDir, "register.png"));
        ImageIO.write(loginImg, "png", new File(resDir, "login.png"));
        ImageIO.write(registerImg, "png", new File(rootDir, "register.png"));
        ImageIO.write(loginImg, "png", new File(rootDir, "login.png"));
        // Also write a default image.png for backwards fallback
        ImageIO.write(loginImg, "png", new File(resDir, "image.png"));
        ImageIO.write(loginImg, "png", new File(rootDir, "image.png"));

        System.out.println("Generated 768x384 crisp auth images successfully!");
    }

    private static BufferedImage createAuthImage(int width, int height, BufferedImage logo, boolean isLogin) {
        BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        // 1. Background gradient (deep navy/charcoal for max contrast)
        Color bgTop = isLogin ? new Color(15, 18, 28) : new Color(22, 16, 26);
        Color bgBottom = isLogin ? new Color(8, 10, 15) : new Color(12, 8, 14);
        GradientPaint bgPaint = new GradientPaint(0, 0, bgTop, 0, height, bgBottom);
        g.setPaint(bgPaint);
        g.fillRect(0, 0, width, height);

        // Outer borders
        g.setColor(new Color(45, 55, 75));
        g.drawRect(0, 0, width - 1, height - 1);
        g.setColor(isLogin ? new Color(0, 160, 255) : new Color(255, 120, 20));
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
        g.setColor(new Color(0, 200, 255));
        int titleRightW = g.getFontMetrics().stringWidth("SERVER INFO");
        g.drawString("SERVER INFO", rightX + (rightW - titleRightW) / 2, rightY + 30);
        g.setColor(new Color(60, 75, 100));
        g.drawLine(rightX + 16, rightY + 42, rightX + rightW - 16, rightY + 42);

        int infoY = rightY + 60;
        drawInfoBadge(g, rightX + 14, infoY, "REGION", "India / Asia", new Color(255, 170, 0));
        drawInfoBadge(g, rightX + 14, infoY + 84, "PING", "Ultra-Low", new Color(46, 204, 113));
        drawInfoBadge(g, rightX + 14, infoY + 168, "SECURITY", "Encrypted", new Color(0, 180, 255));

        // 4. Center Primary Column: EXACTLY CENTERED AT X = width / 2 (384px)
        int centerX = width / 2; // 384
        int centerW = 400;
        int contentX = centerX - (centerW / 2); // 184 to 584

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
        if (isLogin) {
            g.setColor(Color.WHITE);
            String title = "Welcome Back!";
            int titleW = g.getFontMetrics().stringWidth(title);
            g.drawString(title, centerX - (titleW / 2), textStartY + 16);

            g.setFont(new Font("SansSerif", Font.BOLD, 13));
            g.setColor(new Color(180, 200, 230));
            String sub = "Enter your password in chat to continue";
            int subW = g.getFontMetrics().stringWidth(sub);
            g.drawString(sub, centerX - (subW / 2), textStartY + 38);

            // Command Box centered exactly
            int boxW = 380;
            drawCommandBox(g, centerX - (boxW / 2), textStartY + 54, boxW, 60,
                    "/login", "<password>", new Color(0, 195, 255));
        } else {
            g.setColor(Color.WHITE);
            String title = "Welcome to BharatMC!";
            int titleW = g.getFontMetrics().stringWidth(title);
            g.drawString(title, centerX - (titleW / 2), textStartY + 16);

            g.setFont(new Font("SansSerif", Font.BOLD, 13));
            g.setColor(new Color(255, 220, 150));
            String sub = "First time here? Register your account";
            int subW = g.getFontMetrics().stringWidth(sub);
            g.drawString(sub, centerX - (subW / 2), textStartY + 38);

            // Command Box centered exactly
            int boxW = 380;
            drawCommandBox(g, centerX - (boxW / 2), textStartY + 54, boxW, 60,
                    "/register", "<password> <confirm>", new Color(255, 145, 0));
        }

        // Footer note centered exactly
        g.setFont(new Font("SansSerif", Font.BOLD, 12));
        g.setColor(new Color(125, 145, 175));
        String footer = isLogin ? "play.bharatmc.net   •   Encrypted Session Active"
                                : "play.bharatmc.net   •   Choose a Strong Password";
        int footW = g.getFontMetrics().stringWidth(footer);
        g.drawString(footer, centerX - (footW / 2), height - 20);

        g.dispose();
        return img;
    }

    private static void drawKeybindEntry(Graphics2D g, int x, int y, String key, String label, String sub, Color badgeColor) {
        // Key Badge
        int badgeW = key.length() > 2 ? 68 : 42;
        int badgeH = 34;
        g.setColor(new Color(24, 30, 44));
        g.fill(new RoundRectangle2D.Float(x, y, badgeW, badgeH, 8, 8));
        g.setColor(badgeColor);
        g.draw(new RoundRectangle2D.Float(x, y, badgeW, badgeH, 8, 8));

        g.setFont(new Font("SansSerif", Font.BOLD, 14));
        g.setColor(Color.WHITE);
        int kw = g.getFontMetrics().stringWidth(key);
        g.drawString(key, x + (badgeW - kw) / 2, y + 23);

        // Label
        g.setFont(new Font("SansSerif", Font.BOLD, 15));
        g.setColor(new Color(240, 245, 255));
        g.drawString(label, x + badgeW + 12, y + 18);

        // Subtext
        g.setFont(new Font("SansSerif", Font.PLAIN, 12));
        g.setColor(new Color(135, 155, 185));
        g.drawString(sub, x + badgeW + 12, y + 34);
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

        g.setFont(new Font("SansSerif", Font.BOLD, 14));
        g.setColor(valColor);
        g.drawString(val, x, y + 30);
    }

    private static void drawCommandBox(Graphics2D g, int x, int y, int w, int h, String cmd, String args, Color accent) {
        g.setColor(new Color(10, 12, 18));
        g.fill(new RoundRectangle2D.Float(x, y, w, h, 10, 10));
        g.setColor(accent);
        g.draw(new RoundRectangle2D.Float(x, y, w, h, 10, 10));

        g.setFont(new Font("Monospaced", Font.BOLD, 20));
        g.setColor(accent);
        g.drawString(cmd + " ", x + 20, y + 38);

        int cmdW = g.getFontMetrics().stringWidth(cmd + " ");
        g.setColor(new Color(235, 240, 250));
        g.drawString(args, x + 20 + cmdW, y + 38);
    }
}
