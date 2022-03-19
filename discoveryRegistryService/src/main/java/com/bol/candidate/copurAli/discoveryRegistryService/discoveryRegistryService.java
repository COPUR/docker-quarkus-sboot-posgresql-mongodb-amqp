package com.bol.candidate.copurAli.discoveryRegistryService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication

public class discoveryRegistryService {

    public static void main(String[] args) {
        SpringApplication.run(discoveryRegistryService.class, args);
    }
}