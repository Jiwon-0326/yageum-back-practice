package com.example.demo.challenge.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/challenges")
public class ChallengeController {

    @GetMapping("/current")
    public String current() {
        return "current";
    }

    @GetMapping("/history")
    public String history(@RequestParam(required = false) String month) {
        return "history " + month;
    }
}
