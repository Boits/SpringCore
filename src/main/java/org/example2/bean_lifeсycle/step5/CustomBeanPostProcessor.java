package org.example2.bean_lifeсycle.step5;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

@Component
public class CustomBeanPostProcessor implements BeanPostProcessor {

    /**
     * STEP 4 in Bean LifeCycle
     * <p>
     * Донастройка бинов, перед тем как они пойдут в IoC контейнер.
     * В IoC контейнер идут только Singleton
     *
     * @param bean     the new bean instance
     * @param beanName the name of the bean
     * @return
     * @throws BeansException
     */

    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
        System.out.println("Step 5: BeanPostProcessor: postProcessBeforeInitialization() : " + beanName);
        return bean; // возвращаем бин для дальнейшей инициализации
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        System.out.println("Step 5: BeanPostProcessor: postProcessAfterInitialization() : " + beanName);
        return bean; // возвращаем бин для использования в приложении
    }
}