package org.example2.bean_lifeсycle.step1;

import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;
import org.example2.bean_lifeсycle.Test1;

public class BeanDefinitionReaderExample {

    /**
     * ApplicationContext парсит конфигурацию при помощи BeanDefinitionReader
     * и загружает BeanDefinition (BD).
     * Cоздаем BD и кладем их в Map<String, BD>
     */

    private static void beanDefinitionReaderExampleMethod() {
        // Создаем BeanFactory для хранения бинов
        DefaultListableBeanFactory beanFactory = new DefaultListableBeanFactory();

        // Создаем XmlBeanDefinitionReader и связываем его с BeanFactory
        XmlBeanDefinitionReader reader = new XmlBeanDefinitionReader(beanFactory);

        // Загружаем определения бинов из XML-конфигурационного файла
        reader.loadBeanDefinitions("beans.xml");

        // Теперь мы можем использовать загруженные бины
        Test1 myBean = beanFactory.getBean(Test1.class);
        myBean.methodTest();

        System.out.println("Step 1: Загрузка конфигураций");
    }
}
