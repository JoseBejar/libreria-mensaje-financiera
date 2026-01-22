package pe.com.novacomp.josebejar.notifications.exception;

public class NotificationValidationException extends RuntimeException {

    public NotificationValidationException(String message) {
        super(message);
    }

    public NotificationValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}
