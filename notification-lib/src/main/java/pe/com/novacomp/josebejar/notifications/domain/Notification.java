package pe.com.novacomp.josebejar.notifications.domain;

import pe.com.novacomp.josebejar.notifications.domain.payload.ChannelPayload;

public record Notification<T extends ChannelPayload>(
        ChannelType channel,
        String recipient,
        T payload
) {
}
