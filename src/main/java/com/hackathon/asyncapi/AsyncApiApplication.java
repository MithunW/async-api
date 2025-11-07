package com.hackathon.asyncapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class AsyncApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(AsyncApiApplication.class, args);
    }

}
