package pe.com.novacomp.josebejar.notifications.ports.provider;

import pe.com.novacomp.josebejar.notifications.domain.DeliveryResult;
import pe.com.novacomp.josebejar.notifications.domain.payload.EmailPayload;

public interface EmailProvider {
    DeliveryResult send(String to, EmailPayload payload);
}

