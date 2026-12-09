package com.pack1;

@FunctionalInterface
public interface Sim {
    void connect();
}

class Airtel implements Sim {

    @Override
    public void connect() {
        System.out.println("Call Connected By Airtel");
    }
}

class Jio implements Sim {

    @Override
    public void connect() {
        System.out.println("Call Connected By Jio");
    }
}