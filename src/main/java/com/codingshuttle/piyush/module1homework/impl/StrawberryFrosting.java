package com.codingshuttle.piyush.module1homework.impl;

import com.codingshuttle.piyush.module1homework.Frosting;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("strawberryFrosting")
public class StrawberryFrosting implements Frosting {
    @Override
    public String getFrostingType() {
        System.out.println("Strawberry Frosting");
        return "Strawberry Frosting";
    }
}
