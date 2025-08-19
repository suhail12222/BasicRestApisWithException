package com.SpringbootStating.starting.Week2.HomeWork.Alice;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class StrawberryFrosting implements Frosting{
    /**
     * Returns the type of frosting.
     *
     * @return a string representing the type of frosting
     */
    @Override
    public String getFrostingType() {
        return "Strawberry Frosting";
    }
}
