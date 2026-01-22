package pe.com.novacomp.josebejar.notifications.domain.payload;

public sealed interface ChannelPayload
        permits EmailPayload, SmsPayload, PushPayload {
}
