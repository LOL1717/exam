package com.example.demo;
import org.springframework.stereotype.Service;

@Service
public class UserService{
    public String getMessage(){
        return "Hello from Spring Boot!";
    }
}