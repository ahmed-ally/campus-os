package com.campusos.common.validation;

public final class ValidationUtils {

    private static final String EMAIL_REGEX =
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    private ValidationUtils() {
        // Prevent instantiation
    }

    public static boolean isNotNullOrBlank(String value) {
        return value != null && !value.isBlank();
    }

    public static boolean isValidEmail(String email) {
            return email != null && email.matches(EMAIL_REGEX);
        }
}