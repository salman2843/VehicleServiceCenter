package com.vsc.util;

/**
 * Small, dependency-free input validation helper. Service and UI layers use
 * this so validation rules live in one place and can be unit tested.
 */
public final class InputValidator {

    private InputValidator() {
        // utility class, no instances
    }

    public static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static boolean isValidName(String name) {
        if (isBlank(name)) {
            return false;
        }
        return name.trim().length() >= 2 && name.trim().length() <= 80;
    }

    /**
     * Strips spaces, punctuation and the +91 country code so every Indian
     * mobile number is compared and stored as its 10-digit national form.
     */
    public static String normalizePhone(String phone) {
        if (phone == null) {
            return null;
        }
        String digits = phone.replaceAll("[^0-9]", "");
        if (digits.length() == 12 && digits.startsWith("91")) {
            return digits.substring(2);
        }
        return digits;
    }

    /** Valid phones are exactly 10 digits after the optional +91 is removed. */
    public static boolean isValidPhone(String phone) {
        if (isBlank(phone)) {
            return false;
        }
        return normalizePhone(phone).length() == 10;
    }

    public static boolean isValidRegistrationNo(String regNo) {
        if (isBlank(regNo)) {
            return false;
        }
        String normalized = regNo.trim().toUpperCase().replaceAll("\\s+", "");
        return normalized.length() >= 4 && normalized.length() <= 16;
    }

    /** Very small e-mail check: something@something.tld. Empty is rejected here. */
    public static boolean isValidEmail(String email) {
        if (isBlank(email)) {
            return false;
        }
        String value = email.trim();
        int at = value.indexOf('@');
        int dot = value.lastIndexOf('.');
        return at > 0 && dot > at + 1 && dot < value.length() - 1 && value.indexOf(' ') < 0;
    }

    public static boolean isPositive(int value) {
        return value > 0;
    }

    public static boolean isNonNegative(int value) {
        return value >= 0;
    }

    public static String trim(String value) {
        return value == null ? null : value.trim();
    }
}