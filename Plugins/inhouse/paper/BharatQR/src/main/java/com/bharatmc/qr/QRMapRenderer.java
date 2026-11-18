package com.bharatmc.qr;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import org.bukkit.entity.Player;
import org.bukkit.map.MapCanvas;
import org.bukkit.map.MapPalette;
import org.bukkit.map.MapRenderer;
import org.bukkit.map.MapView;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.EnumMap;
import java.util.Map;

public class QRMapRenderer extends MapRenderer {
    private final BufferedImage qrImage;
    private boolean rendered = false;

    public QRMapRenderer(String content, String titleText, String subtitleText) {
        super(true); // contextual per-player
        this.qrImage = generateMapImage(content, titleText, subtitleText);
    }

    @Override
    public void render(MapView map, MapCanvas canvas, Player player) {
        if (rendered) return;
        if (qrImage != null) {
            canvas.drawImage(0, 0, qrImage);
        }
        rendered = true;
    }

    private BufferedImage generateMapImage(String content, String title, String subtitle) {
        // Minecraft map resolution is 128x128 pixels
        BufferedImage image = new BufferedImage(128, 128, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();

        // 1. Fill clean white background
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, 128, 128);

        // 2. Draw Title Header
        g.setColor(new Color(25, 25, 25));
        g.setFont(new Font("SansSerif", Font.BOLD, 10));
        FontMetrics fmTitle = g.getFontMetrics();
        int titleX = (128 - fmTitle.stringWidth(title)) / 2;
        g.drawString(title, Math.max(2, titleX), 12);

        // 3. Generate QR code (96x96 pixels in the center)
        int qrSize = 92;
        int qrX = (128 - qrSize) / 2;
        int qrY = 16;

        try {
            Map<EncodeHintType, Object> hints = new EnumMap<>(EncodeHintType.class);
            hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
            hints.put(EncodeHintType.MARGIN, 1);
            hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.M);

            QRCodeWriter writer = new QRCodeWriter();
            BitMatrix matrix = writer.encode(content, BarcodeFormat.QR_CODE, qrSize, qrSize, hints);

            int matrixWidth = matrix.getWidth();
            int matrixHeight = matrix.getHeight();

            // Draw QR pixels
            g.setColor(Color.BLACK);
            double scaleX = (double) qrSize / matrixWidth;
            double scaleY = (double) qrSize / matrixHeight;

            for (int my = 0; my < matrixHeight; my++) {
                for (int mx = 0; mx < matrixWidth; mx++) {
                    if (matrix.get(mx, my)) {
                        int px = qrX + (int) Math.round(mx * scaleX);
                        int py = qrY + (int) Math.round(my * scaleY);
                        int pWidth = (int) Math.ceil(scaleX);
                        int pHeight = (int) Math.ceil(scaleY);
                        g.fillRect(px, py, pWidth, pHeight);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 4. Draw Subtitle / Instructions at bottom
        g.setColor(new Color(60, 60, 60));
        g.setFont(new Font("SansSerif", Font.PLAIN, 9));
        FontMetrics fmSub = g.getFontMetrics();
        int subX = (128 - fmSub.stringWidth(subtitle)) / 2;
        g.drawString(subtitle, Math.max(2, subX), 121);

        g.dispose();

        // Convert colors to Minecraft map-compatible palette
        return MapPalette.resizeImage(image);
    }
}
