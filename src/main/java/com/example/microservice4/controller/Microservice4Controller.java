package com.example.microservice4.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class Microservice4Controller {

    private static final Logger log =
            LoggerFactory.getLogger(Microservice4Controller.class);

    @GetMapping("/ms4/hello")
    public String hello() {
        log.info("Request reached Microservice4 controller");
        return "Hello from Microservice4";
    }
}
