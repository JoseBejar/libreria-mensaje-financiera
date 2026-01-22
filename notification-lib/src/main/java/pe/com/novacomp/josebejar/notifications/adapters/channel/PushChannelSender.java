package pe.com.novacomp.josebejar.notifications.adapters.channel;

import pe.com.novacomp.josebejar.notifications.application.validation.PushValidator;
import pe.com.novacomp.josebejar.notifications.domain.DeliveryResult;
import pe.com.novacomp.josebejar.notifications.domain.Notification;
import pe.com.novacomp.josebejar.notifications.domain.payload.PushPayload;
import pe.com.novacomp.josebejar.notifications.ports.ChannelSender;
import pe.com.novacomp.josebejar.notifications.ports.provider.PushProvider;

public final class PushChannelSender implements ChannelSender<PushPayload> {

    private final PushProvider provider;

    public PushChannelSender(PushProvider provider) {
        this.provider = provider;
    }

    @Override
    public DeliveryResult send(Notification<PushPayload> notification) {
        PushValidator.validate(notification);
        return provider.send(notification.recipient(), notification.payload());
    }
}
