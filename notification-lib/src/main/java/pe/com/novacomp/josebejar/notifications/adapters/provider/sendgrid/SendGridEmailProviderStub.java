package pe.com.novacomp.josebejar.notifications.adapters.provider.sendgrid;

import pe.com.novacomp.josebejar.notifications.domain.DeliveryResult;
import pe.com.novacomp.josebejar.notifications.domain.payload.EmailPayload;
import pe.com.novacomp.josebejar.notifications.ports.provider.EmailProvider;

import java.util.UUID;

public final class SendGridEmailProviderStub implements EmailProvider {
    @Override
    public DeliveryResult send(String to, EmailPayload payload) {
        return DeliveryResult.sent("SendGrid-STUB", UUID.randomUUID().toString());
    }
}
