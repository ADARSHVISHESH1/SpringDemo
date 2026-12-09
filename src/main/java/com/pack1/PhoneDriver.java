package com.pack1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class PhoneDriver {

    public static void main(String[] args) {

        ApplicationContext a =
            new AnnotationConfigApplicationContext(GetSim.class);

        Phone p = (Phone) a.getBean("getPhone");

        p.call();
    }
}