package com.example.poc3.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BaseController {

    @GetMapping("/baseEndpoint")
    public String baseHandle(){
        return "Hi Code Decode";
    }
}

