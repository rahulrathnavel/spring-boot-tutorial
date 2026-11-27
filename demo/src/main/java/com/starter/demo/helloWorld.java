package com.starter.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class helloWorld {
    @GetMapping(path="/hello")
    public String demo(){
        return "Hi Rahul velu its ur hello world";
    }
}
