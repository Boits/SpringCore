package org.example2.listener;

import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

/**
 * Наблюдатель (Observer)
 * Объект, который подписывается на изменения субъекта и реагирует на них.
 */
@Component
public class CustomEventListener implements ApplicationListener<CustomEvent> { //ContextRefreshedEvent


    //позволяет мониторить события в контексте и отвечать на них.

    //or CustomEvent
    @Override
    public void onApplicationEvent(CustomEvent event) {
        System.out.println("Received custom event with message: " + event.getSource());
    }
}

