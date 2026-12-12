
package com.minicart.controller;

import com.minicart.service.ProductService;
import com.minicart.repository.OrderRepository;
import com.minicart.repository.UserRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    private final ProductService productService;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public AdminController(ProductService productService,
                           OrderRepository orderRepository,
                           UserRepository userRepository) {

        this.productService = productService;
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/admin")
    public String adminDashboard(Model model) {

        model.addAttribute(
                "totalProducts",
                productService.getAllProducts().size()
        );

        model.addAttribute(
                "totalOrders",
                orderRepository.count()
        );

        model.addAttribute(
                "totalCustomers",
                userRepository.countByRole("CUSTOMER")
        );

        model.addAttribute(
                "totalRevenue",
                orderRepository.calculateTotalRevenue()
        );

        return "admin-dashboard";
    }
}
