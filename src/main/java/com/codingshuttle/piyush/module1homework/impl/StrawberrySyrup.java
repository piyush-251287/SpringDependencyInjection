package com.codingshuttle.piyush.module1homework.impl;

import com.codingshuttle.piyush.module1homework.Syrup;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("strawberrySyrup")
public class StrawberrySyrup implements Syrup {
    @Override
    public String getSyrupType() {
        System.out.println("StrawberrySyrup");
        return "StrawberrySyrup";
    }
}
