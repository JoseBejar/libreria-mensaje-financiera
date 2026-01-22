package pe.com.novacomp.josebejar.notifications.application.validation;

import pe.com.novacomp.josebejar.notifications.domain.Notification;
import pe.com.novacomp.josebejar.notifications.domain.payload.SmsPayload;

public final class SmsValidator {

    private SmsValidator() {}

    public static void validate(Notification<SmsPayload> notification) {

        ValidationUtils.validatePhone(notification.recipient());

        if (notification.payload() == null) {
            throw new IllegalArgumentException("SMS payload cannot be null");
        }

        ValidationUtils.requireNotBlank(
                notification.payload().text(),
                "SMS text cannot be null or blank"
        );
    }
}
