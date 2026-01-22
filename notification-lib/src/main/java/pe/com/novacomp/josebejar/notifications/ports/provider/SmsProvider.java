package pe.com.novacomp.josebejar.notifications.ports.provider;

import pe.com.novacomp.josebejar.notifications.domain.DeliveryResult;
import pe.com.novacomp.josebejar.notifications.domain.payload.SmsPayload;

public interface SmsProvider {
    DeliveryResult send(String to, SmsPayload payload);
}
