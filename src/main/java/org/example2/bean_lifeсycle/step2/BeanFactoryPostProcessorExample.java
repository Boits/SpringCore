package org.example2.bean_lifeсycle.step2;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;

public class BeanFactoryPostProcessorExample implements BeanFactoryPostProcessor {

    /**
     * Донастройка BD
     * @param beanFactory the bean factory used by the application context
     * @throws BeansException
     */

    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException {
        // Получаем BeanDefinition для определенного бина
        BeanDefinition beanDefinition = beanFactory.getBeanDefinition("test1");

        // Изменяем какое-то свойство бина перед его созданием
        beanDefinition.setScope(BeanDefinition.SCOPE_SINGLETON);

        System.out.println("Step 2: BeanFactoryPostProcessor: Изменен scope для Test1 на singleton");
    }
}
