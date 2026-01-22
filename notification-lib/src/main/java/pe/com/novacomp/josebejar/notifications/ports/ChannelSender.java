package pe.com.novacomp.josebejar.notifications.ports;

import pe.com.novacomp.josebejar.notifications.domain.DeliveryResult;
import pe.com.novacomp.josebejar.notifications.domain.Notification;
import pe.com.novacomp.josebejar.notifications.domain.payload.ChannelPayload;

public interface ChannelSender<T extends ChannelPayload> {
    DeliveryResult send(Notification<T> notification);
}