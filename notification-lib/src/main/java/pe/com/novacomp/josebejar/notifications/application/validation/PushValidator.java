package pe.com.novacomp.josebejar.notifications.application.validation;

import pe.com.novacomp.josebejar.notifications.domain.Notification;
import pe.com.novacomp.josebejar.notifications.domain.payload.PushPayload;
import pe.com.novacomp.josebejar.notifications.exception.NotificationValidationException;

public final class PushValidator {

    private PushValidator() {}

    public static void validate(Notification<PushPayload> notification) {

        if (notification == null) {
            throw new NotificationValidationException("Notification cannot be null");
        }

        if (notification.payload() == null) {
            throw new NotificationValidationException("Push payload cannot be null");
        }

        String token = notification.payload().token();

        if (token == null || token.isBlank()) {
            throw new NotificationValidationException("Push token cannot be null or blank");
        }
    }
}
