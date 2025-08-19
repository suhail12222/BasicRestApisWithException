package com.SpringbootStating.starting;

import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Primary
@ConditionalOnProperty(name="deploy.env",havingValue="development")
//this is they way to set the condition on class so that will be loaded only when the condition is true
public class DevDb implements Db{
    // This class implements the Db interface and provides a specific implementation for the getData method.

    @Override
    // This method returns a string indicating that it is a development database.
    // It is annotated with @Override to indicate that it overrides a method from the
   public String getData(){
        return "Development Database";
    }
}
//to st env variables we go to edit configurations and then set the env variable as DEPLOY.ENV=Development;
// and case is application.properties will not run this will get the precedence over the application.properties file