package pe.com.novacomp.josebejar.notifications.service;

import org.junit.jupiter.api.Test;
import pe.com.novacomp.josebejar.notifications.adapters.channel.EmailChannelSender;
import pe.com.novacomp.josebejar.notifications.adapters.provider.sendgrid.SendGridEmailProviderStub;
import pe.com.novacomp.josebejar.notifications.application.service.NotificationService;
import pe.com.novacomp.josebejar.notifications.domain.ChannelType;
import pe.com.novacomp.josebejar.notifications.domain.DeliveryStatus;
import pe.com.novacomp.josebejar.notifications.domain.Notification;
import pe.com.novacomp.josebejar.notifications.domain.payload.EmailPayload;
import pe.com.novacomp.josebejar.notifications.ports.ChannelSender;

import java.util.EnumMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class NotificationServiceTest {

    @Test
    void shouldRouteToEmailSender() {
        ChannelSender<?> emailSender =
                new EmailChannelSender(new SendGridEmailProviderStub());

        Map<ChannelType, ChannelSender<?>> senders = new EnumMap<>(ChannelType.class);
        senders.put(ChannelType.EMAIL, emailSender);

        NotificationService service = new NotificationService(senders);

        Notification<EmailPayload> notification = new Notification<>(
                ChannelType.EMAIL,
                "test@test.com",
                new EmailPayload("Subject", "Body")
        );

        var result = service.send(notification);

        assertEquals(DeliveryStatus.SENT, result.status());
        assertEquals("SendGrid-STUB", result.provider());
    }

    @Test
    void shouldFailWhenChannelNotRegistered() {
        NotificationService service = new NotificationService(Map.of());

        Notification<EmailPayload> notification = new Notification<>(
                ChannelType.EMAIL,
                "test@test.com",
                new EmailPayload("Subject", "Body")
        );

        assertThrows(IllegalStateException.class,
                () -> service.send(notification));
    }
}
