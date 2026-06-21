package com.farook.foodhub.controller;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.farook.foodhub.entity.User;
import com.farook.foodhub.service.UserService;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(User user) {

        user.setRole("USER");
        userService.saveUser(user);

        return "success";
    }
    
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String email,
                            @RequestParam String password) {

        User user = userService.loginUser(email, password);

        if (user != null) {
            return "redirect:/menu";
        }
        
        return "login";
    }

    @GetMapping("/")
    public String home() {
        return "home";
    }
    
    @GetMapping("/logout")
    public String logout() {

        return "redirect:/";

    }
}