package com.example.bankcardmanagementsystems.controller;

import com.example.bankcardmanagementsystems.entity.Role;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@Controller
@RequestMapping("/user")
public class UserController {


    @GetMapping("/mainWindow")
    @PreAuthorize("hasAuthority('USER')")
    public String mainUserWindow(Principal principal) {
        if (principal == null)
            return null;
        return "Hello user: " + principal.getName();
    }
}
