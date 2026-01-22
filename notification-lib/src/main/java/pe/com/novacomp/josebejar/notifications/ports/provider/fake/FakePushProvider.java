package pe.com.novacomp.josebejar.notifications.ports.provider.fake;

import pe.com.novacomp.josebejar.notifications.domain.DeliveryResult;
import pe.com.novacomp.josebejar.notifications.domain.payload.PushPayload;
import pe.com.novacomp.josebejar.notifications.ports.provider.PushProvider;

public class FakePushProvider implements PushProvider {


    @Override
    public DeliveryResult send(String token, PushPayload payload) {
        return DeliveryResult.sent(
                "FakePushProvider",
                "msg-" + payload.token()
        );
    }
}
