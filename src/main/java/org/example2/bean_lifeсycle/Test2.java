package org.example2.bean_lifeсycle;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

@Component
public class Test2 implements InitializingBean, DisposableBean {

    public Test2() {
        System.out.println("Step 4: Конструктор Test2");  //1
    }

    @PostConstruct
    public void init() {
        System.out.println("Step 5: 1) init1() c @PostConstruct: Bean Test2 is initialized"); //2
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("Step 5: 2) init2() afterPropertiesSet() c InitializingBean: Bean Test2 is initialized");//3
    }

    public void methodTest2() {
        System.out.println("Вызов метода бина Test2");
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("Step 6: 1) cleanup() c @PreDestroy: Bean Test2 is being destroyed");//4
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("Step 6: 2) destroy() c DisposableBean: Bean Test2 is being destroyed");//5
    }
}
