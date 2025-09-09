lifecycleBean(context);

Step 2: BeanFactoryPostProcessor: Изменен scope для Test1 на singleton
Step 5: BeanPostProcessor: postProcessBeforeInitialization() : appConfig
Step 5: BeanPostProcessor: postProcessAfterInitialization() : appConfig
Step 4: Конструктор Test1
Step 4: Конструктор Test2
Step 5: BeanPostProcessor: postProcessBeforeInitialization() : test2
Step 5: 1) init1() c @PostConstruct: Bean Test2 is initialized
Step 5: 2) init2() afterPropertiesSet() c InitializingBean: Bean Test2 is initialized
Step 5: BeanPostProcessor: postProcessAfterInitialization() : test2
Step 4: DI with setter Test2 into Test1
Step 5: BeanPostProcessor: postProcessBeforeInitialization() : test1
Step 5: 1) init1() c @PostConstruct: Bean Test1 is initialized
Step 5: 2) init2() afterPropertiesSet() c InitializingBean: Bean Test1 is initialized
Step 5: BeanPostProcessor: postProcessAfterInitialization() : test1
Вызов метода бина Test2
Вызов метода бина Test1
Step 6: 1) cleanup() c @PreDestroy: Bean Test1 is being destroyed
Step 6: 2) destroy() c DisposableBean: Bean Test1 is being destroyed
Step 6: 1) cleanup() c @PreDestroy: Bean Test2 is being destroyed
Step 6: 2) destroy() c DisposableBean: Bean Test2 is being destroyed


