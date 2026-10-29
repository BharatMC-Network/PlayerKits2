import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class GenerateDiagnosticImage {
    public static void main(String[] args) throws Exception {
        int width = 512;
        int height = 256;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();

        Color[][] colors = {
            { new Color(41, 128, 185), new Color(39, 174, 96), new Color(243, 156, 18), new Color(142, 68, 173) },
            { new Color(192, 57, 43), new Color(22, 160, 133), new Color(211, 84, 0), new Color(52, 73, 94) }
        };

        String[][] labels = {
            { "[A1] TOP-1", "[A2] TOP-2", "[A3] TOP-3", "[A4] TOP-4" },
            { "[B1] BOT-1", "[B2] BOT-2", "[B3] BOT-3", "[B4] BOT-4" }
        };

        Font fontBig = new Font("SansSerif", Font.BOLD, 15);
        Font fontSmall = new Font("SansSerif", Font.PLAIN, 12);

        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 4; c++) {
                int x = c * 128;
                int y = r * 128;
                g.setColor(colors[r][c]);
                g.fillRect(x, y, 128, 128);

                // White border
                g.setColor(Color.WHITE);
                g.drawRect(x + 1, y + 1, 125, 125);
                // Black inner border
                g.setColor(Color.BLACK);
                g.drawRect(x + 3, y + 3, 121, 121);

                // Labels
                g.setColor(Color.WHITE);
                g.setFont(fontBig);
                g.drawString(labels[r][c], x + 12, y + 35);

                g.setColor(Color.YELLOW);
                g.setFont(fontSmall);
                g.drawString("Row: " + r + " Col: " + c, x + 12, y + 65);

                g.setColor(Color.CYAN);
                g.drawString("Tile " + (r * 4 + c + 1) + " of 8", x + 12, y + 90);
                g.drawString("(" + x + ", " + y + ")", x + 12, y + 110);
            }
        }

        g.dispose();
        File outFile = new File("d:/BharatMC/BharatMC V5.0/Plugins/bharatmc-login/image.png");
        ImageIO.write(image, "png", outFile);
        System.out.println("Diagnostic image generated at: " + outFile.getAbsolutePath());
    }
}
