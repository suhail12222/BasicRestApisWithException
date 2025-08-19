package com.SpringbootStating.starting;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Appconfig {

    @Bean
    Apple getApple(){
        return new Apple();

    }
}
