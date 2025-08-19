package com.SpringbootStating.starting.Week2.HomeWork.Alice;

import org.springframework.stereotype.Component;

@Component
public class StrawberrySyrup implements Syrup{
    /**
     * Returns the type of syrup.
     *
     * @return a string representing the type of syrup
     */
    @Override
    public String getSyrupType() {
        return "Strawberry Syrup";
    }
}
