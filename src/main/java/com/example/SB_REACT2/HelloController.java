package com.example.SB_REACT2;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "***")
@RestController
@RequestMapping("/api")
public class HelloController {
    @GetMapping("/hello")
    public String hello() {
        return "Hello from Spring Boot $ ";
    }
}