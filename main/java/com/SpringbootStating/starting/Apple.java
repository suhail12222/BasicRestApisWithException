package com.SpringbootStating.starting;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;


public class Apple {
    public void eatApple(){
        System.out.println("eat Apple..");
    }
    @PostConstruct
    public void buildApple(){
        System.out.println("i am builing appple");
    }
    @PreDestroy
    public void finshApple(){
        System.out.println("finshed Apple");
    }

}
