package com.example.annadaan.utils;

import android.text.TextUtils;
import android.util.Patterns;

import java.util.regex.Pattern;

/**
 * Validation Utility Class
 * Input validation helpers
 */
public class ValidationUtils {

    // Email validation
    public static boolean isValidEmail(String email) {
        return !TextUtils.isEmpty(email) && Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    // Phone validation (10 digit Indian numbers starting with 6-9)
    public static boolean isValidPhone(String phone) {
        if (TextUtils.isEmpty(phone)) {
            return false;
        }
        String cleanPhone = phone.replaceAll("\\s+", "");
        Pattern pattern = Pattern.compile("^[6-9]\\d{9}$");
        return pattern.matcher(cleanPhone).matches();
    }

    // Password validation (minimum 6 characters)
    public static boolean isValidPassword(String password) {
        return !TextUtils.isEmpty(password) && password.length() >= 6;
    }

    // Check if string is empty
    public static boolean isEmpty(String value) {
        return TextUtils.isEmpty(value) || value.trim().isEmpty();
    }

    // Validate required field
    public static String validateRequired(String value, String fieldName) {
        if (isEmpty(value)) {
            return fieldName + " is required";
        }
        return null;
    }

    // Validate email field
    public static String validateEmail(String email) {
        if (isEmpty(email)) {
            return "Email is required";
        }
        if (!isValidEmail(email)) {
            return "Invalid email format";
        }
        return null;
    }

    // Validate phone field
    public static String validatePhone(String phone) {
        if (isEmpty(phone)) {
            return "Phone number is required";
        }
        if (!isValidPhone(phone)) {
            return "Invalid phone number. Must be a valid 10-digit Indian mobile number";
        }
        return null;
    }

    // Validate password field
    public static String validatePassword(String password) {
        if (isEmpty(password)) {
            return "Password is required";
        }
        if (!isValidPassword(password)) {
            return "Password must be at least 6 characters long";
        }
        return null;
    }

    // Validate password confirmation
    public static String validatePasswordMatch(String password, String confirmPassword) {
        if (!password.equals(confirmPassword)) {
            return "Passwords do not match";
        }
        return null;
    }

    // Sanitize email
    public static String sanitizeEmail(String email) {
        if (email == null) {
            return null;
        }
        return email.trim().toLowerCase();
    }

    // Sanitize phone
    public static String sanitizePhone(String phone) {
        if (phone == null) {
            return null;
        }
        return phone.replaceAll("\\s+", "");
    }
}

