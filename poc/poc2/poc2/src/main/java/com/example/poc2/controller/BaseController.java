package com.example.poc2.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BaseController {

    @GetMapping("/baseEndpoint")
    public String baseHandle(){
        return "Hi Code Decode";

    }
}
