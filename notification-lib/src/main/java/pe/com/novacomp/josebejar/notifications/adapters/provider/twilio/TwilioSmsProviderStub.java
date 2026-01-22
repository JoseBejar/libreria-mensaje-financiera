package pe.com.novacomp.josebejar.notifications.adapters.provider.twilio;

import pe.com.novacomp.josebejar.notifications.domain.DeliveryResult;
import pe.com.novacomp.josebejar.notifications.domain.payload.SmsPayload;
import pe.com.novacomp.josebejar.notifications.ports.provider.SmsProvider;

import java.util.UUID;

public final class TwilioSmsProviderStub implements SmsProvider {
    @Override
    public DeliveryResult send(String to, SmsPayload payload) {
        return DeliveryResult.sent("Twilio-STUB", UUID.randomUUID().toString());
    }
}
