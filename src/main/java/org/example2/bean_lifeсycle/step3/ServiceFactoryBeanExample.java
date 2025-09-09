package org.example2.bean_lifeсycle.step3;

import org.springframework.beans.factory.FactoryBean;
import org.example2.bean_lifeсycle.Test1;

public class ServiceFactoryBeanExample implements FactoryBean<Test1> {

    /**
     * Управление созданием Bean
     *
     * @return
     * @throws Exception
     */
    @Override
    public Test1 getObject() throws Exception {
        Test1 test1 = new Test1();
        // Настройка объекта
//        test1.setConfig("Some config");
        System.out.println("Step 3: Кастомная FactoryBean для бина Test1");
        return test1;
    }

    @Override
    public Class<?> getObjectType() {
        return Test1.class;
    }
}
