package com.example.demo.dashboard.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @GetMapping("/monthly-summary")
    public String monthlySummary(@RequestParam String month) {
        return "monthly " + month;
    }

    @GetMapping("/category-summary")
    public String categorySummary(@RequestParam String month) {
        return "category " + month;
    }
}