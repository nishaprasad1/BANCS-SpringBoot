//package com.example.demo.service;
//
//import com.example.demo.model.AppUser;
//import com.example.demo.repo.UserRepository;
//
//import lombok.RequiredArgsConstructor;
//
//import org.springframework.security.core.userdetails.*;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//public class CustomUserDetailsService
//        implements UserDetailsService {
//
//    private final UserRepository userRepo;
//
//    @Override
//    public UserDetails loadUserByUsername(
//            String username)
//            throws UsernameNotFoundException {
//
//        AppUser appUser =
//                userRepo.findByUsername(username)
//                        .orElseThrow(() ->
//                                new UsernameNotFoundException(
//                                        username));
//
//        return User.builder()
//                .username(appUser.getUsername())
//                .password(appUser.getPassword())
//                .roles(appUser.getRole())
//                .build();
//    }
//}