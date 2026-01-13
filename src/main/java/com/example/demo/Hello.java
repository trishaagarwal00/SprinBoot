package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {

    @GetMapping("/")
    public String hello()
    {
        return "this is the first hello";
    }
    @GetMapping("/about")
    public String hello1(){
        return "this is the second line";
    }
    @GetMapping("/route")
    public String hello2()
    {
        return "this is the third line";
    }

}
