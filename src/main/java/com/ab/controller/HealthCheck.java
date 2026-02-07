package com.ab.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("ok")
public class HealthCheck {
    @GetMapping
    public String healthcheck(){
        return "ok";
    }
}
