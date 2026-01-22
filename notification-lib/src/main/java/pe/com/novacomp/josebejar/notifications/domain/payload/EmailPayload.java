package pe.com.novacomp.josebejar.notifications.domain.payload;

public record EmailPayload(
        String subject,
        String body
) implements ChannelPayload {
}
