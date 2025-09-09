package org.example2.singleton_with_prototype;

import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.stereotype.Component;

@Component
public class SingletonBean2 {

    @Lookup
    public PrototypeBean getPrototypeBean() { //Dependency Lookup: Lazy Lookup
        // Spring заменит этот метод реализацией, которая возвращает новый экземпляр PrototypeBean
        return null;
    }

//    @Lookup
//    protected abstract PrototypeBean getPrototypeBean();

    public void usePrototypeBean() {
        PrototypeBean prototypeBean = getPrototypeBean();
        prototypeBean.doSomething();
    }
}
