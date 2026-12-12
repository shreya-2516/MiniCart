
package com.minicart.controller;

import com.minicart.entity.Product;
import com.minicart.service.ProductService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/products")
public class AdminProductController {

    private final ProductService productService;

    public AdminProductController(ProductService productService) {
        this.productService = productService;
    }

    // Display all products
    @GetMapping
    public String showProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "admin-products";
    }

    // Open Add Product form
    @GetMapping("/add")
    public String showAddProductForm(Model model) {
        model.addAttribute("product", new Product());
        return "add-product";
    }

    // Save new product
    @PostMapping("/add")
    public String addProduct(
            @ModelAttribute Product product,
            RedirectAttributes redirectAttributes) {

        productService.addProduct(product);

        redirectAttributes.addFlashAttribute(
                "successMessage", "Product added successfully!");

        return "redirect:/admin/products";
    }

    // Open Edit Product form
    @GetMapping("/edit/{id}")
    public String showEditProductForm(
            @PathVariable Long id,
            Model model) {

        Product product = productService.getProductById(id);

        model.addAttribute("product", product);

        return "edit-product";
    }


    // Update existing product
    @PostMapping("/edit/{id}")
    public String updateProduct(
            @PathVariable Long id,
            @ModelAttribute Product product,
            RedirectAttributes redirectAttributes) {

        productService.updateProduct(id, product);

        redirectAttributes.addFlashAttribute(
                "successMessage", "Product updated successfully!");

        return "redirect:/admin/products";
    }

    // Delete Product

    @PostMapping("/delete/{id}")
    public String deleteProduct(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        try {
            productService.deleteProduct(id);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Product deleted successfully!"
            );

        } catch (RuntimeException e) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    e.getMessage()
            );
        }

        return "redirect:/admin/products";
    }



}
