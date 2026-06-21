package com.practicedayone.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class Hello {
    @GetMapping(("/say"))
    public String sayHello()
    {
        return "Hello my name is Spring Welcome";
    }
    @GetMapping("/hi")
    public String sayHi()
    {
        return "Hello Spring Boot Hi";
    }

}
