package pe.com.novacomp.josebejar.notifications.adapters.channel;

import pe.com.novacomp.josebejar.notifications.application.validation.SmsValidator;
import pe.com.novacomp.josebejar.notifications.domain.DeliveryResult;
import pe.com.novacomp.josebejar.notifications.domain.Notification;
import pe.com.novacomp.josebejar.notifications.domain.payload.SmsPayload;
import pe.com.novacomp.josebejar.notifications.ports.ChannelSender;
import pe.com.novacomp.josebejar.notifications.ports.provider.SmsProvider;

public final class SmsChannelSender implements ChannelSender<SmsPayload> {

    private final SmsProvider provider;

    public SmsChannelSender(SmsProvider provider) {
        this.provider = provider;
    }

    @Override
    public DeliveryResult send(Notification<SmsPayload> notification) {
        SmsValidator.validate(notification);
        return provider.send(notification.recipient(), notification.payload());
    }
}
