package com.pack1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class EmployeeDriver {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("new.xml");
        Employee emp = (Employee) context.getBean("employee");

        System.out.println("ID: " + emp.getId());
        System.out.println("Name: " + emp.getName());
        System.out.println("Salary: " + emp.getSalary());
    }
}