package com.SpringbootStating.starting;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServiceLayer {
    //achieve loose coupling is main the main mean of dependecy injection but we didint achive till now
//    @Autowired
//    DevDb devDb;
    // We are using @Autowired to inject the DevDb bean into this class.
//    @Autowired//one way to inject dependency
//   Db db;
    // We are using @Autowired to inject the Db bean into this class.
    //second way to inject dependency known as constructor injection
    //another way is setter injection.
   final private Db db;
    public ServiceLayer(Db db) {
        this.db = db;
    }
    // main point is here will be an error because we will get to beans
    // while calling getData method so for that we will use the annotation as @Primary on any class so that prefrence will be given to that class as bean simply
    // another way to give the prefrence is to set the configuration in application. properties files
    //as Deploy.env="Development"or production and then we also have to mention that on the class as @


    String getData()
    {
        return db.getData();
    }
}
