package com.example.bankcardmanagementsystems.controller;

import com.example.bankcardmanagementsystems.entity.Role;
import com.example.bankcardmanagementsystems.entity.User;
import com.example.bankcardmanagementsystems.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class RegistrationController {

    UserService userService;

    public RegistrationController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/registration")
    public String registration(Model model) {
        model.addAttribute("user", new User());
        System.out.println(model);
        return "registration";
    }

    @PostMapping("/registration")
    @ResponseBody
    public ResponseEntity<String> registration(@RequestBody User user) {
        System.out.println(user);
        user.setRole(Role.USER);
        userService.addNewUser(user);
        return ResponseEntity.ok("Пользователь зареган");
    }

    @GetMapping("/index")
    public String welcome() {
        return "index";
    }
}
