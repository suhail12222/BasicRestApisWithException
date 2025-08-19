package com.SpringbootStating.starting.Week2.HomeWork.Alice;

import org.springframework.stereotype.Component;

@Component
//@Primary
public class ChoclateFrosting implements Frosting{
    /**
     *
     *
     *
     * */
    @Override
    public String getFrostingType() {
        return "Chocolate Frosting";

    }
}
/**
 * choclate frosting class implements the frosting inerface.
 * it provides the implementation of the getFrostingType method.
 *
 * */
