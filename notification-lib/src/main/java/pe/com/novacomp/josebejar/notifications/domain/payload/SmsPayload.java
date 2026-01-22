package pe.com.novacomp.josebejar.notifications.domain.payload;

public record SmsPayload(
        String text
) implements ChannelPayload {
}