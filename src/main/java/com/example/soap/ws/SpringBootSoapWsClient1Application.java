package com.example.soap.ws;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Map;

@SpringBootApplication
public class SpringBootSoapWsClient1Application {

    public static void main(String[] args) {

        SpringApplication app =
                new SpringApplication(SpringBootSoapWsClient1Application.class);

        app.setDefaultProperties(
                Map.of("server.port", "8083")
        );

        app.run(args);
    }
}