package com.example.demo;

import jdk.jfr.Registered;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
@GetMapping
    public String gereeting(){
        return "Hi Wejdan";
    }
}
