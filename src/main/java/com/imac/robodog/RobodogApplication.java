package com.imac.robodog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RobodogApplication {

    public static void main(String[] args) {
        SpringApplication.run(RobodogApplication.class, args);
        System.out.println("my robo");
    }

}