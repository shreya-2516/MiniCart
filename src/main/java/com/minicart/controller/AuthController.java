
package com.minicart.controller;

import com.minicart.entity.User;
import com.minicart.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // Show Registration Page
    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    // Register New User
    @PostMapping("/register")
    public String registerUser(
            @ModelAttribute("user") User user,
            RedirectAttributes redirectAttributes) {

        try {
            userService.registerUser(user);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Registration successful! Please login."
            );

            return "redirect:/login";

        } catch (RuntimeException e) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    e.getMessage()
            );

            return "redirect:/register";
        }
    }
    // Show Login Page
    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }
}
