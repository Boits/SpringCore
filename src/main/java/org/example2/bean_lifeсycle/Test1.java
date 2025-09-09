package org.example2.bean_lifeсycle;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

@Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE) //по умолчанию Singleton
public class Test1 implements InitializingBean, DisposableBean {

    private Test2 test2;

    public Test1() {
        System.out.println("Step 4: Конструктор Test1"); //1
    }

    @Autowired
    public void setTest2(Test2 test2) {
        this.test2 = test2;
        System.out.println("Step 4: DI with setter Test2 into Test1"); //2
    }

    @PostConstruct
    public void init() {
        System.out.println("Step 5: 1) init1() c @PostConstruct: Bean Test1 is initialized"); //3
    }

    @Override
    public void afterPropertiesSet() {
        System.out.println("Step 5: 2) init2() afterPropertiesSet() c InitializingBean: Bean Test1 is initialized");//4
    }

    public void methodTest() {
        test2.methodTest2();
        System.out.println("Вызов метода бина Test1");
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("Step 6: 1) cleanup() c @PreDestroy: Bean Test1 is being destroyed");//5
    }

    @Override
    public void destroy() {
        System.out.println("Step 6: 2) destroy() c DisposableBean: Bean Test1 is being destroyed");//6
    }

}
