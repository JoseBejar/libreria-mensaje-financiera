package pe.com.novacomp.josebejar.notifications.application.validation;

import pe.com.novacomp.josebejar.notifications.domain.Notification;
import pe.com.novacomp.josebejar.notifications.domain.payload.ChannelPayload;

public interface NotificationValidator<T extends ChannelPayload> {
    void validate(Notification<T> notification);
}
