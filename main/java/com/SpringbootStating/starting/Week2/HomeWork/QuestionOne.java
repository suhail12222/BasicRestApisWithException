package com.SpringbootStating.starting.Week2.HomeWork;

public class QuestionOne {
}
/**
 *  recap
 *  learn beans=
 *  dependency injection
 *  ioc container
 *  maven
 *  spring boot autoconfiguration
 *  internal flow of springBoot
 *========================================================================
 *                       home work
 *make list of all annotaions you have learned so far
 * 1.@Component=use to scan the class and regster t as bean in the spring boot ioc container.
 *2.@Service= use to Scan the class and regster it as bean in the spring boot ioc container. it extends the @Component annotaion
 * 3.@Repository =use to Scan the classs and regesters it as bean in the spring boot spring conatainer.it exetends the @Component annotation
 * 4.@Controller= use to scan the class and regester it as bean in the ioc container .it extends the @Component scan as well
 * 5.@Autowired=use to inject the bean inside another bean or class.it can be use on fields,constructors,and methods.
 * @PostConstruct=use to mark a method that should be called after the bean is created and all the dependencies are injected.it is use to initialize the bean.
 * 6.@PreDestroy=use to make  a method that should be called before the bean destroyed. it is use to clean up the bean.
 * @Primary=use to mark a bean as primary bean when there are multiple beans of the same type. it is used to give preference to a bean when there are multiple beans of the same type .
 * @CondinalOnProperty=use to conditionallity regestration of a bean based on the property value in the applicaation.properties file.it is used to conditionally register a bean based on the property value in the application.properties file.
 * @Bean=use to mark a class as a bean in the spring boot ioc cotainer.it is used to mark a class as a bean in the spring boot ioc container.
 * * 10.@Configuration=use to mark a class as a configuration class in the spring boot ioc container.it is used to mark a class as a configuration class in the spring boot ioc container.
 *11.@ComponentScan=use to scan the package and its subpackages for the beans.it is used to scan the pacakge and its subpacakge for the beans.
 *12.@SpringBootApplication=use to make class as a bean in the spring boot ioc container and also to enable the auto configuration of the spring boot application.it is used to make class as a bean in the spring boot ioc container and also to enable the auto configuration of the springboot application. it is a combination of @ComponentScan,@Configuration and @EnableAutoConfiguration annotations.
 *=======================================================================================================================================
 * Question 2: make list of senarios where you feel spring framework can be very useful over nodejs or other frameworks.
 * ans :   1:spring framework is particularly useful for large scale enterprise appliations when we need to manage complex business logic and transactions.
 *           2: when we need to integrate with other enterprise systems such as databases, messaging systems, and web services.
 *           3:  when we need to build microservices architecture with multiple services that need to communicate with each other.
 *           ===========================================================================
 * Question 3: make list of senarios where you feel spring boot can be very usefull over spring framework.
 *
 * ans:1: we need to build a simple application quickly without much configuration.
 *     2: when we need to build a restful web services with minimal configuration.
 *     3:there is inbuilt support of embedded servers like tomcat,jetty,undertow etc.
 *     4:we don't need to worry about the deployment of application as spring boot provides a way to create execute jar files that can be run directly.
 *     5:the main difference between spring and spring boot is that spring boot provides a way to create standalone applications with minimal configuration.
 *     1 : spring framework
 *
 *
 *
 *
 *
 *
 * */



/**
 * Alice and her backery
 *  create a class called CackeBaker,that is dependent on two other classes: called frosting and Syrup this class has a function called bake cacke
 *  create two interfaces of type frosting and syrup with a function called getFrostingType and getSyrupType respectively.
 *  create two implementations of these two interfaces(so 4 classes in total)for choclate andStrawberry flavours
 *  use dependency injection to inject the frosting and syrup into the CackeBaker class and also to call the bake cacke function of te cackebaker class.
 *
 *
 *
 * ==============================================================================
 * ist step:
 * class CakeBaker{
 *     void bakeCake(){
 *
 *     }
 *
 * }
 * 2nd step is :
 *  interface Frosting{
 *       String getFrostingType();
 *  }
 * interface Syrup{
 *     String getSyrupType();
 * }
 * 3rd step is to  create two implementations of these two interfaces:
 * @Component
 * class ChocolateFrosting implements Frosting{
 * @Override
 * public String getFrostingType(){
 *     return "choclate frosting";
 *
 * }
 * @Component
 * class StrawberryFrosting implements Syrup{
 * @Override
 * public String getSyrupType
 * (){
 *     return "Strawberry syrup";
 *
 * }
 * }
 * }
 *
 * */