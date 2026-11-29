package com.example.demo.controller;


import com.example.demo.service.HomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @Autowired
    HomeService  homeService ;

    @GetMapping("/")
    public String Hello() {
        return homeService.Hellow();
    }


}
