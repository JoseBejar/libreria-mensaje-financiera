package pe.com.novacomp.josebejar.notifications.domain;

public record DeliveryResult(
        DeliveryStatus status,
        String provider,
        String messageId,
        String error
) {
    public static DeliveryResult sent(String provider, String messageId) {
        return new DeliveryResult(DeliveryStatus.SENT, provider, messageId, null);
    }

    public static DeliveryResult failed(String provider, String error) {
        return new DeliveryResult(DeliveryStatus.FAILED, provider, null, error);
    }
}
