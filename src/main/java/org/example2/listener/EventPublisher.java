package org.example2.listener;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

/**
 * Субъект (Subject)
 * Объект, за которым наблюдают.
 * Он хранит список наблюдателей и уведомляет их об изменениях.
 */
@Component
@RequiredArgsConstructor
public class EventPublisher {

    //Публикует событие из любого компонента Spring с помощью метода publishEvent
    private final ApplicationEventPublisher eventPublisher;

    public void publish(String message) {
        CustomEvent event = new CustomEvent(this, message);
        eventPublisher.publishEvent(event);
    }
}

