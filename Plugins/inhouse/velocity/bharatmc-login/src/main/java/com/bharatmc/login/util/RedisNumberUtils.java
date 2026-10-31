package com.bharatmc.login.util;

public class RedisNumberUtils {
    public static Long toLong(Object obj) {
        if (obj == null) return null;
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        try {
            return Long.parseLong(obj.toString().trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static long toLong(Object obj, long defaultValue) {
        Long val = toLong(obj);
        return val != null ? val : defaultValue;
    }
}

