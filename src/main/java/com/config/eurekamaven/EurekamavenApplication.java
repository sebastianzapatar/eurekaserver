package com.config.eurekamaven;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EurekamavenApplication {

    public static void main(String[] args) {
        SpringApplication.run(EurekamavenApplication.class, args);
    }

}
