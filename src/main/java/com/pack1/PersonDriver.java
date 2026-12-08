package com.pack1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class PersonDriver {

    public static void main(String[] args) {
        ApplicationContext a = new ClassPathXmlApplicationContext("new.xml");
        Person p = (Person) a.getBean("person");
        System.out.println(p);
    }
}