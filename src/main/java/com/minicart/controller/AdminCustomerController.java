
package com.minicart.controller;

import com.minicart.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/customers")
public class AdminCustomerController {

    private final UserRepository userRepository;

    public AdminCustomerController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Display all registered users
    @GetMapping
    public String showCustomers(Model model) {

        model.addAttribute("customers",
                userRepository.findByRole("CUSTOMER"));

        return "admin-customers";
    }
}
