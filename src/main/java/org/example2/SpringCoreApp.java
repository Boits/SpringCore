package org.example2;

import org.example2.configuration.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.example2.bean_lifeсycle.Test1;
import org.example2.singleton_with_prototype.SingletonBean;
import org.example2.singleton_with_prototype.SingletonBean2;

public class SpringCoreApp {

    public static void main(String[] args) {
        // Создаем контекст приложения на основе конфигурации
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

//        lifecycleBean(context);

        createPrototypesInSingleton1(context);
//        createPrototypesInSingleton2(context);

        // для того, чтобы вызвать destroy()
        ((AnnotationConfigApplicationContext) context).close();
    }

    /**
     * Вывод в README.txt
     * @param context
     */
    private static void lifecycleBean(ApplicationContext context) {
        Test1 test1 = context.getBean(Test1.class); //Dependency Lookup: Explicit Lookup
        test1.methodTest();
    }

    private static void createPrototypesInSingleton1(ApplicationContext context) {
        SingletonBean singletonBean = context.getBean(SingletonBean.class);
        singletonBean.usePrototypeBean();
//        singletonBean.usePrototypeBean(); //будет создан новый PrototypeBean
    }

    private static void createPrototypesInSingleton2(ApplicationContext context) {
        SingletonBean2 singletonBean2 = context.getBean(SingletonBean2.class);
        singletonBean2.usePrototypeBean(); //Dependency Lookup: Lazy Lookup
        singletonBean2.usePrototypeBean();//будет создан новый PrototypeBean
    }

}