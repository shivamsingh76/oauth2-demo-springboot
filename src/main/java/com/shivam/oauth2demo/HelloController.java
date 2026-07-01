package com.shivam.oauth2demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("/")
public class HelloController {

    @GetMapping
    public String sayHello() {
        return "Hello.\n\tWelcome to Oauth2 demo.";
    }
}
