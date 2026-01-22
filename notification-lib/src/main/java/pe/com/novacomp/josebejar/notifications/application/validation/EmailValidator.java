package pe.com.novacomp.josebejar.notifications.application.validation;

import pe.com.novacomp.josebejar.notifications.domain.Notification;
import pe.com.novacomp.josebejar.notifications.domain.payload.EmailPayload;

public final class EmailValidator {

    private EmailValidator() {}

    public static void validate(Notification<EmailPayload> notification) {

        ValidationUtils.validateEmail(notification.recipient());

        if (notification.payload() == null) {
            throw new IllegalArgumentException("Email payload cannot be null");
        }

        ValidationUtils.requireNotBlank(
                notification.payload().subject(),
                "Email subject cannot be null or blank"
        );

        ValidationUtils.requireNotBlank(
                notification.payload().body(),
                "Email body cannot be null or blank"
        );
    }
}
