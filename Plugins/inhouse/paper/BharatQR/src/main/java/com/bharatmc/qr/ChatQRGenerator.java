package com.bharatmc.qr;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class ChatQRGenerator {

    /**
     * Converts any URL/string into a list of Minecraft chat lines.
     * Uses full blocks (█) so pixels are perfectly aligned and completely solid.
     */
    public static List<String> generateChatQR(String content) {
        List<String> lines = new ArrayList<>();
        try {
            Map<EncodeHintType, Object> hints = new EnumMap<>(EncodeHintType.class);
            hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
            hints.put(EncodeHintType.MARGIN, 0);
            hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.L);

            QRCodeWriter writer = new QRCodeWriter();
            BitMatrix matrix = writer.encode(content, BarcodeFormat.QR_CODE, 0, 0, hints);

            int width = matrix.getWidth();
            int height = matrix.getHeight();

            int fullWidth = width + 4;
            String horizontalBorder = "§f" + "█".repeat(fullWidth);

            // 2 top border lines for quiet zone
            lines.add(horizontalBorder);

            for (int y = 0; y < height; y++) {
                StringBuilder sb = new StringBuilder();
                sb.append("§f██"); // Left 2-column white margin

                for (int x = 0; x < width; x++) {
                    if (matrix.get(x, y)) {
                        sb.append("§0█"); // Black QR module
                    } else {
                        sb.append("§f█"); // White QR module
                    }
                }
                sb.append("§f██"); // Right 2-column white margin
                lines.add(sb.toString());
            }

            // 2 bottom border lines for quiet zone
            lines.add(horizontalBorder);

        } catch (Exception e) {
            lines.add("§cFailed to generate QR: " + e.getMessage());
        }
        return lines;
    }
}
