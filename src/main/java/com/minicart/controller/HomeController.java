
package com.minicart.controller;

import com.minicart.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ProductService productService;

    public HomeController(ProductService productService) {
        this.productService = productService;
    }

    @PreAuthorize("hasRole('CUSTOMER')")
    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("products", productService.getAllProducts());

        return "index";
    }
}
