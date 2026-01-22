package pe.com.novacomp.josebejar.notifications.ports.provider;

import pe.com.novacomp.josebejar.notifications.domain.DeliveryResult;
import pe.com.novacomp.josebejar.notifications.domain.payload.PushPayload;

public interface PushProvider {
    DeliveryResult send(String token, PushPayload payload);
}
