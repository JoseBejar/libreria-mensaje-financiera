package pe.com.novacomp.josebejar.notifications.api;

import pe.com.novacomp.josebejar.notifications.application.service.NotificationService;
import pe.com.novacomp.josebejar.notifications.domain.DeliveryResult;
import pe.com.novacomp.josebejar.notifications.domain.Notification;
import pe.com.novacomp.josebejar.notifications.domain.payload.ChannelPayload;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public final class NotificationClient {

    private final NotificationService service;
    private final Executor executor;

    NotificationClient(NotificationService service, Executor executor) {
        this.service = service;
        this.executor = executor;
    }

    public <T extends ChannelPayload> DeliveryResult send(Notification<T> notification) {
        return service.send(notification);
    }

    public <T extends ChannelPayload> CompletableFuture<DeliveryResult> sendAsync(Notification<T> notification) {
        return CompletableFuture.supplyAsync(() -> service.send(notification), executor);
    }
}
