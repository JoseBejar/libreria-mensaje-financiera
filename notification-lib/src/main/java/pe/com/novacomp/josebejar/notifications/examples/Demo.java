package pe.com.novacomp.josebejar.notifications.examples;

import pe.com.novacomp.josebejar.notifications.adapters.channel.PushChannelSender;
import pe.com.novacomp.josebejar.notifications.application.service.NotificationService;
import pe.com.novacomp.josebejar.notifications.domain.ChannelType;
import pe.com.novacomp.josebejar.notifications.domain.Notification;
import pe.com.novacomp.josebejar.notifications.domain.payload.PushPayload;
import pe.com.novacomp.josebejar.notifications.ports.provider.fake.FakePushProvider;

import java.util.Map;

public class Demo {

    public static void main(String[] args) {

        var pushProvider = new FakePushProvider();

        var pushSender = new PushChannelSender(pushProvider);

        var service = new NotificationService(
                Map.of(ChannelType.PUSH, pushSender)
        );

        var notification = new Notification<>(
                ChannelType.PUSH,
                "user-123",
                new PushPayload("token123", "Title", "Body")
        );

        var result = service.send(notification);

        System.out.println(result);
    }
}
