package pe.com.novacomp.josebejar.notifications.application.validation;

import pe.com.novacomp.josebejar.notifications.exception.NotificationValidationException;

import java.util.regex.Pattern;

public final class ValidationUtils {
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^\\+?[1-9]\\d{6,14}$"); // formato E.164 básico

    private ValidationUtils() {}

    public static void requireNotBlank(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new NotificationValidationException(message);
        }
    }

    public static void validateEmail(String email) {
        requireNotBlank(email, "Email recipient cannot be null or blank");
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new NotificationValidationException("Invalid email format: " + email);
        }
    }

    public static void validatePhone(String phone) {
        requireNotBlank(phone, "Phone number cannot be null or blank");
        if (!PHONE_PATTERN.matcher(phone).matches()) {
            throw new NotificationValidationException("Invalid phone format: " + phone);
        }
    }
}
