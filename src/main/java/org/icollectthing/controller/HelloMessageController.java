package org.icollectthing.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class HelloMessageController {
    

    @GetMapping("/hello")
    public String getMethodName(@RequestParam(defaultValue = "") String param) {
        return String.format("Hello : %s", param);
    }
    
}
