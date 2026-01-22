package pe.com.novacomp.josebejar.notifications.validation;

import org.junit.jupiter.api.Test;
import pe.com.novacomp.josebejar.notifications.application.validation.SmsValidator;
import pe.com.novacomp.josebejar.notifications.domain.ChannelType;
import pe.com.novacomp.josebejar.notifications.domain.Notification;
import pe.com.novacomp.josebejar.notifications.domain.payload.SmsPayload;
import pe.com.novacomp.josebejar.notifications.exception.NotificationValidationException;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SmsValidatorTest {

    @Test
    void shouldPassValidationForValidPhone() {
        Notification<SmsPayload> notification = new Notification<>(
                ChannelType.SMS,
                "+51987654321",
                new SmsPayload("Hola")
        );

        assertDoesNotThrow(() -> SmsValidator.validate(notification));
    }

    @Test
    void shouldFailForInvalidPhone() {
        Notification<SmsPayload> notification = new Notification<>(
                ChannelType.SMS,
                "123",
                new SmsPayload("Hola")
        );

        assertThrows(NotificationValidationException.class,
                () -> SmsValidator.validate(notification));
    }
}
