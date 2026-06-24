package net.bharatmc.bmctools.util;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class TimeUtil {
    private static final Pattern TOKEN = Pattern.compile("(\\d+)(ms|sec|second|seconds|min|minute|minutes|mo|month|months|[smhdw])", Pattern.CASE_INSENSITIVE);

    private TimeUtil() {
    }

    public static long parseDurationMillis(String input) {
        if (input == null || input.trim().isEmpty() || "permanent".equalsIgnoreCase(input) || "perm".equalsIgnoreCase(input)) {
            return -1L;
        }

        String normalized = input.toLowerCase(Locale.ROOT).replace(" ", "");
        Matcher matcher = TOKEN.matcher(normalized);
        long total = 0L;
        int cursor = 0;

        while (matcher.find()) {
            if (matcher.start() != cursor) {
                return -2L;
            }

            long amount;
            try {
                amount = Long.parseLong(matcher.group(1));
            } catch (NumberFormatException ex) {
                return -2L;
            }

            long multiplier = multiplier(matcher.group(2).toLowerCase(Locale.ROOT));
            if (amount <= 0L || multiplier <= 0L || amount > Long.MAX_VALUE / multiplier) {
                return -2L;
            }

            long addition = amount * multiplier;
            if (total > Long.MAX_VALUE - addition) {
                return -2L;
            }
            total += addition;
            cursor = matcher.end();
        }

        return cursor == normalized.length() && total > 0L ? total : -2L;
    }

    public static long toExpirationTimestamp(String input, long now) {
        long duration = parseDurationMillis(input);
        if (duration == -1L) {
            return -1L;
        }
        if (duration <= 0L || now > Long.MAX_VALUE - duration) {
            return -2L;
        }
        return now + duration;
    }

    public static String formatRemaining(long expiresAt, long now) {
        if (expiresAt < 0L) {
            return "Permanent";
        }
        long remaining = Math.max(0L, expiresAt - now);
        long days = remaining / 86_400_000L;
        remaining %= 86_400_000L;
        long hours = remaining / 3_600_000L;
        remaining %= 3_600_000L;
        long minutes = remaining / 60_000L;
        remaining %= 60_000L;
        long seconds = remaining / 1000L;

        if (days > 0L) {
            return days + "d " + hours + "h " + minutes + "m";
        }
        if (hours > 0L) {
            return hours + "h " + minutes + "m " + seconds + "s";
        }
        if (minutes > 0L) {
            return minutes + "m " + seconds + "s";
        }
        return seconds + "s";
    }

    private static long multiplier(String unit) {
        if ("ms".equals(unit)) {
            return 1L;
        }
        if ("s".equals(unit) || "sec".equals(unit) || "second".equals(unit) || "seconds".equals(unit)) {
            return 1000L;
        }
        if ("m".equals(unit) || "min".equals(unit) || "minute".equals(unit) || "minutes".equals(unit)) {
            return 60_000L;
        }
        if ("h".equals(unit)) {
            return 3_600_000L;
        }
        if ("d".equals(unit)) {
            return 86_400_000L;
        }
        if ("w".equals(unit)) {
            return 604_800_000L;
        }
        if ("mo".equals(unit) || "month".equals(unit) || "months".equals(unit)) {
            return 2_592_000_000L;
        }
        return -1L;
    }
}
