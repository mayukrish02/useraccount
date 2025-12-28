package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/account-status-log")
public class AccountStatusLogController {
    @GetMapping("/{id}")
    public String getLog(@PathVariable int id) {
        return "Log " + id;
    }
}
