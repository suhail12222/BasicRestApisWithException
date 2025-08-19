package com.SpringbootStating.starting;

import com.SpringbootStating.starting.Week2.HomeWork.Alice.CackeBake;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StartingApplication implements CommandLineRunner{
@Autowired
Apple apple1;
@Autowired
Apple apple2;
@Autowired
ServiceLayer serviceLayer;
@Autowired
	CackeBake cackeBake;
	public static void main(String[] args) {
		SpringApplication.run(StartingApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
//		apple1.eatApple();
//		apple2.eatApple();
		System.out.println(serviceLayer.getData());
   cackeBake.bakeCakke();

	}
}
