package com.pack2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class UserProg {
    public static void main(String[] args) {

        ApplicationContext a =
            new AnnotationConfigApplicationContext(ATMConfig.class);
        card bean = a.getBean(card.class);
        bean.payment();
    }
}