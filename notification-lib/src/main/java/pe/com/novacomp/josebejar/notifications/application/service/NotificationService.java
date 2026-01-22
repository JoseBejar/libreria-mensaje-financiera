package pe.com.novacomp.josebejar.notifications.application.service;

import pe.com.novacomp.josebejar.notifications.domain.ChannelType;
import pe.com.novacomp.josebejar.notifications.domain.DeliveryResult;
import pe.com.novacomp.josebejar.notifications.domain.Notification;
import pe.com.novacomp.josebejar.notifications.domain.payload.ChannelPayload;
import pe.com.novacomp.josebejar.notifications.exception.NotificationValidationException;
import pe.com.novacomp.josebejar.notifications.ports.ChannelSender;

import java.util.EnumMap;
import java.util.Map;

public final class NotificationService {

    private final Map<ChannelType, ChannelSender<?>> senders;

    public NotificationService(Map<ChannelType, ChannelSender<?>> senders) {
        this.senders = new EnumMap<>(ChannelType.class);
        if (senders != null) {
            this.senders.putAll(senders);
        }
    }

    @SuppressWarnings("unchecked")
    public <T extends ChannelPayload> DeliveryResult send(Notification<T> notification) {

        if (notification == null) {
            throw new NotificationValidationException("Notification cannot be null");
        }

        ChannelSender<T> sender = (ChannelSender<T>) senders.get(notification.channel());

        if (sender == null) {
            throw new IllegalStateException(
                    "No ChannelSender registered for channel: " + notification.channel()
            );
        }

        return sender.send(notification);
    }
}

