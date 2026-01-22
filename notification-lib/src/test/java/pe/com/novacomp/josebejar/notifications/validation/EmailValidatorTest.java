package pe.com.novacomp.josebejar.notifications.validation;

import org.junit.jupiter.api.Test;
import pe.com.novacomp.josebejar.notifications.application.validation.EmailValidator;
import pe.com.novacomp.josebejar.notifications.domain.ChannelType;
import pe.com.novacomp.josebejar.notifications.domain.Notification;
import pe.com.novacomp.josebejar.notifications.domain.payload.EmailPayload;
import pe.com.novacomp.josebejar.notifications.exception.NotificationValidationException;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class EmailValidatorTest {

    @Test
    void shouldPassValidationForValidEmail() {
        Notification<EmailPayload> notification = new Notification<>(
                ChannelType.EMAIL,
                "test@test.com",
                new EmailPayload("Subject", "Body")
        );

        assertDoesNotThrow(() -> EmailValidator.validate(notification));
    }

    @Test
    void shouldFailForInvalidEmail() {
        Notification<EmailPayload> notification = new Notification<>(
                ChannelType.EMAIL,
                "invalid-email",
                new EmailPayload("Subject", "Body")
        );

        assertThrows(NotificationValidationException.class,
                () -> EmailValidator.validate(notification));
    }

    @Test
    void shouldFailForEmptySubject() {
        Notification<EmailPayload> notification = new Notification<>(
                ChannelType.EMAIL,
                "test@test.com",
                new EmailPayload("", "Body")
        );

        assertThrows(NotificationValidationException.class,
                () -> EmailValidator.validate(notification));
    }
}
