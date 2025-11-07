package com.example.bankcardmanagementsystems.controller;

import com.example.bankcardmanagementsystems.entity.User;
import com.example.bankcardmanagementsystems.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Bank Card Management Systems";
    }

    @PostMapping("/new-user")
    public String addNewUser(@RequestBody User user) {
        userService.addNewUser(user);
        return "User added successfully";
    }

    @GetMapping("/test")
    @PreAuthorize("hasAuthority('USER')")
    public String test() {
        return "test";
    }
}
