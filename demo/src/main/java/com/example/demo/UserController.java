package com.example.demo; 

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController{
    private final UserService service;
    public UserController(UserService service){
        this.service = service;
    }

    @GetMapping("/helloX")
    public String hello(){
        return service.getMessage();
    }
}
