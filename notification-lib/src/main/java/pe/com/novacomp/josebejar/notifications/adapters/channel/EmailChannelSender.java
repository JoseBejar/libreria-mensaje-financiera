package pe.com.novacomp.josebejar.notifications.adapters.channel;


import pe.com.novacomp.josebejar.notifications.application.validation.EmailValidator;
import pe.com.novacomp.josebejar.notifications.domain.DeliveryResult;
import pe.com.novacomp.josebejar.notifications.domain.Notification;
import pe.com.novacomp.josebejar.notifications.domain.payload.EmailPayload;
import pe.com.novacomp.josebejar.notifications.ports.ChannelSender;
import pe.com.novacomp.josebejar.notifications.ports.provider.EmailProvider;

public final class EmailChannelSender implements ChannelSender<EmailPayload> {

    private final EmailProvider provider;

    public EmailChannelSender(EmailProvider provider) {
        this.provider = provider;
    }


    @Override
    public DeliveryResult send(Notification<EmailPayload> notification) {
        EmailValidator.validate(notification);
        return provider.send(notification.recipient(), notification.payload());
    }
}
