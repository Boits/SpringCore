package org.example2.singleton_with_prototype;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

@Component
//@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
@Scope("prototype")
public class PrototypeBean {

    PrototypeBean() {
        System.out.println("Конструктор PrototypeBean()");
    }

    @PostConstruct
    public void init() {
        System.out.println("PrototypeBean is initialized");
    }

    //не выполнится, т.к. Prototype
    @PreDestroy
    public void destroy() {
        System.out.println("PrototypeBean is being destroyed");
    }

    public void doSomething() {
        System.out.println("Вызван метод класса PrototypeBean");
    }
}
