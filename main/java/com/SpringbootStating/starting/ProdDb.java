package com.SpringbootStating.starting;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name="deploy.env",havingValue = "prod")
public class ProdDb implements Db{
    @Override
    // This class implements the Db interface and provides a specific implementation for the getData method.
    public String getData(){
        return "Produvtion database";
    }
}
