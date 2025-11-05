package com.example.prometheus_grafana_demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/appmonitor")
public class TestController {

    @GetMapping("/health")
    public String healthCheck(){
        return "Application is running fine!";
    }
}
