package org.example2.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.example2.bean_lifeсycle.step2.BeanFactoryPostProcessorExample;

/**
 * @ComponentScan - указывается в Spring Core, если не указать, то будут сканироваться только @Bean и @Configuration.
 * @ComponentScan можно не указывать, т.к. есть в @SpringBootApplication
 */
@Configuration
@ComponentScan(basePackages = "org.example2")
//Spring Framework автоматически находит и регистрирует компоненты в контексте
//@ComponentScan(basePackageClasses = Test1.class)
//Spring автоматически будет сканировать пакеты, к которым принадлежат эти классы.
public class AppConfig {

    /**
     * STEP2 in Bean LifeCycle
     * PropertyPlaceholderConfigurer — это тип BeanFactoryPostProcessor,
     * который заменяет значения свойств в определениях бинов, используя внешние файлы свойств.
     * Это позволяет динамически задавать значения для полей бинов на основе значений
     * из конфигурационных файлов
     */
//    @Bean
//    public static PropertySourcesPlaceholderConfigurer propertyConfigurer() {
//        PropertySourcesPlaceholderConfigurer configurer = new PropertySourcesPlaceholderConfigurer();
//        configurer.setLocation(new ClassPathResource("application.properties"));
//        return configurer;
//    }

    /**
     * STEP2 in Bean LifeCycle
     */
    @Bean
    public static BeanFactoryPostProcessorExample beanFactoryPostProcessorExample() {
        return new BeanFactoryPostProcessorExample();
    }

    /**
     * STEP3 in Bean LifeCycle
     */
//    @Bean
//    public static ServiceFactoryBeanExample beanServiceFactoryBeanExample() {
//        return new ServiceFactoryBeanExample();
//    }
}
