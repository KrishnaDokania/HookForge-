package com.hookforge;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class HookForgeApplication {

    public static void main(String[] args) {
        SpringApplication.run(HookForgeApplication.class, args);
    }
}