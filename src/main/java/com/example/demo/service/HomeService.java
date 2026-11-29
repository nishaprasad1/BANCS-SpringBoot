package com.example.demo.service;


import com.example.demo.repo.HomeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HomeService {

    @Autowired
    HomeRepo  homeRepo;

    public String Hellow() {
        return homeRepo.hellow();
    }
}
