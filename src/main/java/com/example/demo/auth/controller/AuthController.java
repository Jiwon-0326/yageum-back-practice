package com.example.demo.auth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @PostMapping("/signup")
    public String signup() {
        return "signup";
    }

    @PostMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/me")
    public String me() {
        return "me";
    }
}