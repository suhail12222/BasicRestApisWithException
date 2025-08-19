package com.SpringbootStating.starting.Week2.HomeWork.Alice;

import org.springframework.stereotype.Component;

@Component
public class CackeBake {
    private final Frosting frosting;
    private final Syrup syrup;
    public CackeBake(Frosting frosting, Syrup syrup) {
        this.frosting = frosting;
        this.syrup = syrup;
    }
    /**
     * this method is used to bake the cacke with specified frosting and syrup.
     * it will execute on the basis of the condianl property like if the condion matches to choclate from the
     * application.properties file then it will execute the choclate from the application.properties file.
      if we write the @Primary annotaions on the strawberry frosting then it will execute the strawberry frosting ./
     *
     * */
    public void bakeCakke(){
        System.out.println("baking a cacke with "+frosting.getFrostingType()+"and "+syrup.getSyrupType()+"");
    }


}
