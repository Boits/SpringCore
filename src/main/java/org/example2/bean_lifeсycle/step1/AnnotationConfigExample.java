package org.example2.bean_lifeсycle.step1;

import org.example2.configuration.AppConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.example2.bean_lifeсycle.Test1;

public class AnnotationConfigExample {

    /**
     * ApplicationContext парсит конфигурацию при помощи BeanDefinitionReader
     * и загружает BeanDefinition (BD).
     * Cоздаем BD и кладем их в Map<String, BD>
     */

    private static void AnnotationConfigExampleMethod() {
        // Создаем ApplicationContext и загружаем конфигурацию из аннотированного класса
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        // Используем бины
        Test1 myBean = context.getBean(Test1.class);
        myBean.methodTest();

        // Закрытие контекста
        context.close();
    }
}
