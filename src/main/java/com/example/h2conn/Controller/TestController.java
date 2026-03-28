package com.example.h2conn.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/admin")
    public String admin() {
        System.out.println("Admin Access");
        return "Admin Access";
    }

    @GetMapping("/user")
    public String user() {
        return "User Access";
    }
}
