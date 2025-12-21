package com.example.flightticketsystem.controller;

import com.example.flightticketsystem.common.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WebController {
    @GetMapping("/hello")
    public Result hello() {
        return Result.success("helloworld");
    }
    
    @GetMapping("/test")
    public Result test() {
        return Result.success("Test endpoint without database");
    }
}