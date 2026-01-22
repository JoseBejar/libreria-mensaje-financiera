package pe.com.novacomp.josebejar.notifications.api;

import pe.com.novacomp.josebejar.notifications.adapters.channel.EmailChannelSender;
import pe.com.novacomp.josebejar.notifications.adapters.channel.PushChannelSender;
import pe.com.novacomp.josebejar.notifications.adapters.channel.SmsChannelSender;
import pe.com.novacomp.josebejar.notifications.application.service.NotificationService;
import pe.com.novacomp.josebejar.notifications.domain.ChannelType;
import pe.com.novacomp.josebejar.notifications.ports.ChannelSender;
import pe.com.novacomp.josebejar.notifications.ports.provider.EmailProvider;
import pe.com.novacomp.josebejar.notifications.ports.provider.PushProvider;
import pe.com.novacomp.josebejar.notifications.ports.provider.SmsProvider;

import java.util.EnumMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public final class NotificationClientBuilder {

    private EmailProvider emailProvider;
    private SmsProvider smsProvider;
    private PushProvider pushProvider;
    private Executor executor;

    private NotificationClientBuilder() {}

    public static NotificationClientBuilder builder() {
        return new NotificationClientBuilder();
    }

    public NotificationClientBuilder emailProvider(EmailProvider provider) {
        this.emailProvider = provider;
        return this;
    }

    public NotificationClientBuilder smsProvider(SmsProvider provider) {
        this.smsProvider = provider;
        return this;
    }

    public NotificationClientBuilder pushProvider(PushProvider provider) {
        this.pushProvider = provider;
        return this;
    }

    public NotificationClientBuilder executor(Executor executor) {
        this.executor = executor;
        return this;
    }

    public NotificationClient build() {

        Map<ChannelType, ChannelSender<?>> senders = new EnumMap<>(ChannelType.class);

        if (emailProvider != null) {
            senders.put(ChannelType.EMAIL, new EmailChannelSender(emailProvider));
        }
        if (smsProvider != null) {
            senders.put(ChannelType.SMS, new SmsChannelSender(smsProvider));
        }
        if (pushProvider != null) {
            senders.put(ChannelType.PUSH, new PushChannelSender(pushProvider));
        }

        if (senders.isEmpty()) {
            throw new IllegalStateException("At least one provider must be configured");
        }

        Executor exec = (executor != null) ? executor : Executors.newFixedThreadPool(4);

        NotificationService service = new NotificationService(senders);
        return new NotificationClient(service, exec);
    }
}
