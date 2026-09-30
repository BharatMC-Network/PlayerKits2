package com.bharatmc.login.embedded.presentation;

import java.awt.Color;

public class MapPalette {

    // Standard Minecraft Map Colors (base colors * 4 shades, but we simplify to the base colors multiplied by 255 for standard brightness)
    // The byte ID returned should be (colorIndex * 4) + 2 for the normal brightness.
    // We just include a representative list of map colors for version compatibility.
    private static final int[] COLORS = {
            0x00000000, 0x7FB238, 0xF7E9A3, 0xC7C7C7, 0xFF0000, 0xA0A0FF, 0xA7A7A7, 0x007C00,
            0xFFFFFF, 0xA4A8B8, 0x976D4D, 0x707070, 0x4040FF, 0x8F7748, 0xFFFCF5, 0xD87F33,
            0xB24CD8, 0x6699D8, 0xE5E533, 0x7FCC19, 0xF27FA5, 0x4C4C4C, 0x999999, 0x4C7F99,
            0x7F3FB2, 0x334CB2, 0x664C33, 0x667F33, 0x993333, 0x191919, 0xFAEE4D, 0x5CDBD5,
            0x4A80FF, 0x00D93A, 0x815631, 0x700200, 0xD1B1A1, 0x9F5224, 0x95576C, 0x706C8A,
            0xBA8524, 0x677535, 0xA04D4E, 0x392923, 0x876B62, 0x575C5C, 0x7A4958, 0x4C3E5C,
            0x4C3223, 0x4C522A, 0x8E262D, 0x251610
    };

    public static byte matchColor(int argb) {
        int a = (argb >> 24) & 0xFF;
        if (a < 128) {
            return 0; // Transparent
        }

        int r = (argb >> 16) & 0xFF;
        int g = (argb >> 8) & 0xFF;
        int b = argb & 0xFF;

        int bestIndex = 1;
        double bestDistance = Double.MAX_VALUE;

        for (int i = 1; i < COLORS.length; i++) {
            int cr = (COLORS[i] >> 16) & 0xFF;
            int cg = (COLORS[i] >> 8) & 0xFF;
            int cb = COLORS[i] & 0xFF;

            double dist = Math.pow(r - cr, 2) + Math.pow(g - cg, 2) + Math.pow(b - cb, 2);
            if (dist < bestDistance) {
                bestDistance = dist;
                bestIndex = i;
            }
        }

        // Base color index multiplied by 4, plus 2 for the normal shade
        return (byte) (bestIndex * 4 + 2);
    }
}
