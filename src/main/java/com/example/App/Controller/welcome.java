package com.example.App.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class welcome {
    @GetMapping("/welcome")
    public String welcome(){
        return "Welcome to Spring Boot Development";
    }
    @GetMapping("/adout")
    public String yourSelf(){
        return "pranay";
    }
    
}
