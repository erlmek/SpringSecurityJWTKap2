package org.example.springsecurityjwtkap2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorld {

    @GetMapping("/test")
    public String helloWorld() {
        return "Hello World";
    }





}
