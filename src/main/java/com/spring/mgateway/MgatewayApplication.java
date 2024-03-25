package com.spring.mgateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import reactor.tools.agent.ReactorDebugAgent;

@SpringBootApplication
public class MgatewayApplication {

    public static void main(String[] args) {

        ReactorDebugAgent.init();
        SpringApplication.run(MgatewayApplication.class, args);

    }

}
