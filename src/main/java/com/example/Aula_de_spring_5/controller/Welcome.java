package com.example.Aula_de_spring_5.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class Welcome {
    //@RequestMapping
    //public String welcome() {
    //    return "Welcome to the Spring Boot application!";
   // }
    @GetMapping
    public String Welcome() {
        return "Welcome to the Spring Boot application!";
    }
}
