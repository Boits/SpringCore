package org.example2.singleton_with_prototype;

import org.springframework.beans.factory.ObjectFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SingletonBean {

    //or javax.inject.Provider
    private final ObjectFactory<PrototypeBean> prototypeBeanProvider;

    @Autowired
    public SingletonBean(ObjectFactory<PrototypeBean> prototypeBeanProvider) {
        this.prototypeBeanProvider = prototypeBeanProvider;
    }

    public void usePrototypeBean() {
        PrototypeBean prototypeBean = prototypeBeanProvider.getObject(); //or prototypeBeanProvider.get()
        prototypeBean.doSomething();
    }
}
