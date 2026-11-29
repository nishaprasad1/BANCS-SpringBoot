//package com.example.demo.config;
//
//import com.example.demo.model.AppUser;
//import com.example.demo.repo.UserRepository;
//import jakarta.annotation.PostConstruct;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Component;
//
//@Component
//@RequiredArgsConstructor
//public class UserLoader {
//
//    private final UserRepository userRepo;
//    private final PasswordEncoder passwordEncoder;
//
//    @PostConstruct
//    public void init() {
//
//        if(userRepo.findByUsername("admin").isEmpty()) {
//
//            userRepo.save(
//                    AppUser.builder()
//                            .username("admin")
//                            .password(
//                                    passwordEncoder
//                                            .encode("admin123"))
//                            .role("ADMIN")
//                            .build()
//            );
//        }
//    }
//}