package com.pack1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class CarDriver {
    public static void main(String[] args) {
        ApplicationContext a = new ClassPathXmlApplicationContext("new.xml");
        Vehicle v = (Vehicle) a.getBean("vehicle");
        v.drive();
    }
}

//This dependency is internally using XML configuration.....