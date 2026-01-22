package pe.com.novacomp.josebejar.notifications.validation;

import org.junit.jupiter.api.Test;
import pe.com.novacomp.josebejar.notifications.application.validation.PushValidator;
import pe.com.novacomp.josebejar.notifications.domain.ChannelType;
import pe.com.novacomp.josebejar.notifications.domain.Notification;
import pe.com.novacomp.josebejar.notifications.domain.payload.PushPayload;
import pe.com.novacomp.josebejar.notifications.exception.NotificationValidationException;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PushValidatorTest {

    @Test
    void shouldPassValidationForValidPush() {
        Notification<PushPayload> notification = new Notification<>(
                ChannelType.PUSH,
                "user-123",
                new PushPayload(
                        "token123",
                        "Title",
                        "Body"
                )
        );

        assertDoesNotThrow(() -> PushValidator.validate(notification));
    }

    @Test
    void shouldFailForEmptyToken() {
        Notification<PushPayload> notification = new Notification<>(
                ChannelType.PUSH,
                "user-123",
                new PushPayload(
                        "",
                        "Title",
                        "Body"
                )
        );

        assertThrows(NotificationValidationException.class,
                () -> PushValidator.validate(notification));
    }
}
