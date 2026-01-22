package pe.com.novacomp.josebejar.notifications.adapters.provider.fcm;

import pe.com.novacomp.josebejar.notifications.domain.DeliveryResult;
import pe.com.novacomp.josebejar.notifications.domain.payload.PushPayload;
import pe.com.novacomp.josebejar.notifications.ports.provider.PushProvider;

import java.util.UUID;

public final class FcmPushProviderStub implements PushProvider {
    @Override
    public DeliveryResult send(String token, PushPayload payload) {
        return DeliveryResult.sent("FCM-STUB", UUID.randomUUID().toString());
    }
}
