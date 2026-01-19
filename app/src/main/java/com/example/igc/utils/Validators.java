package com.example.igc.utils;

import java.util.regex.Pattern;

public class Validators {

    /**
     * Validates UCP email format: L1(F|S)[0-9][0-9][A-Z][A-Z][A-Z][A-Z][0-9][0-9][0-9][0-9]@ucp.edu.pk
     */
    public static boolean isValidUCPEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        Pattern pattern = Pattern.compile(Constants.EMAIL_PATTERN);
        return pattern.matcher(email).matches();
    }

    /**
     * Validates password strength:
     * - Minimum 8 characters
     * - At least one uppercase letter
     * - At least one lowercase letter
     * - At least one number
     * - At least one special character
     */
    public static boolean isValidPassword(String password) {
        if (password == null || password.isEmpty()) {
            return false;
        }
        Pattern pattern = Pattern.compile(Constants.PASSWORD_PATTERN);
        return pattern.matcher(password).matches();
    }

    /**
     * Checks if password and confirm password match
     */
    public static boolean doPasswordsMatch(String password, String confirmPassword) {
        return password != null && password.equals(confirmPassword);
    }

    /**
     * Validates if a string is not empty
     */
    public static boolean isNotEmpty(String text) {
        return text != null && !text.trim().isEmpty();
    }
}
