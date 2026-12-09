package com.pack1;

import org.springframework.beans.factory.annotation.Autowired;

public class Phone {

    @Autowired
    Sim s;

    public Sim getS() {
        return s;
    }

    public void setS(Sim s) {
        this.s = s;
    }

    public void call() {
        s.connect();
    }
}