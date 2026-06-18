package com.example.Maven.Project.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class HelloController {
 
    
    @GetMapping("/myapp")
    public String hello() {
        return "Olá, Mundo do SCM ADS Osório!";
    }
    
}
