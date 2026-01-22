package pe.com.novacomp.josebejar.notifications.domain.payload;

public record PushPayload(
        String token,
        String title,
        String message
) implements ChannelPayload {}
