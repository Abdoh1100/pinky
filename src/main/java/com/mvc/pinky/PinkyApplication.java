package com.mvc.pinky;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class PinkyApplication {

    public static void main(String[] args) {

        ApplicationContext context=SpringApplication.run(PinkyApplication.class, args);
    }

}
