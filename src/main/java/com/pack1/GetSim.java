package com.pack1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GetSim {

    @Bean
    public Phone getPhone() {
        return new Phone();
    }

    @Bean
    public Sim get() {
        return new Jio();
    }
}