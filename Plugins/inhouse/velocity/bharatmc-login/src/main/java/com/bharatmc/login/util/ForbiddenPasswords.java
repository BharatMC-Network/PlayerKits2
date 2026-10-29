package com.bharatmc.login.util;

import java.util.Set;

public class ForbiddenPasswords {

    private static final Set<String> COMMON_WEAK_PASSWORDS = Set.of(
        "123456", "12345678", "123456789", "password", "qwerty", "111111", "123123", "bharatmc"
    );

    public static boolean isForbidden(String password) {
        if (password == null || password.trim().isEmpty()) return true;
        return COMMON_WEAK_PASSWORDS.contains(password.toLowerCase());
    }
}
