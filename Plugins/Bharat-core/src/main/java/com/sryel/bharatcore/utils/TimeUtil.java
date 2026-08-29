package com.sryel.bharatcore.utils;

public class TimeUtil {
    public static long parseTime(String timeStr) {
        if (timeStr == null || timeStr.isEmpty()) return 0;
        long totalMillis = 0;
        
        StringBuilder num = new StringBuilder();
        for (int i = 0; i < timeStr.length(); i++) {
            char c = timeStr.charAt(i);
            if (Character.isDigit(c)) {
                num.append(c);
            } else {
                long val = 0;
                try {
                    val = Long.parseLong(num.toString());
                } catch (NumberFormatException ignored) {}
                
                if (c == 'd') totalMillis += val * 24L * 60L * 60L * 1000L;
                else if (c == 'h') totalMillis += val * 60L * 60L * 1000L;
                else if (c == 'm') totalMillis += val * 60L * 1000L;
                else if (c == 's') totalMillis += val * 1000L;
                
                num = new StringBuilder();
            }
        }
        return totalMillis;
    }
}
