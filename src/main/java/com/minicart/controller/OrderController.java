
package com.minicart.controller;

import com.minicart.entity.Order;
import com.minicart.repository.OrderRepository;
import com.minicart.service.OrderService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.security.core.Authentication;
import org.springframework.security.access.AccessDeniedException;

@Controller
@PreAuthorize("hasRole('CUSTOMER')")
public class OrderController {

    private final OrderService orderService;
    private final OrderRepository orderRepository;

    public OrderController(OrderService orderService,
                           OrderRepository orderRepository) {
        this.orderService = orderService;
        this.orderRepository = orderRepository;
    }

    // Show Checkout Page
    @GetMapping("/checkout")
    public String showCheckoutPage() {
        return "checkout";
    }

    // Place Order
    @PostMapping("/checkout/place-order")
    public String placeOrder(
            @RequestParam String customerName,
            @RequestParam String email,
            @RequestParam String phone,
            @RequestParam String address,
            RedirectAttributes redirectAttributes) {

        try {
            Order order = orderService.placeOrder(
                    customerName,
                    email,
                    phone,
                    address
            );

            return "redirect:/order-success/" + order.getId();

        } catch (RuntimeException e) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    e.getMessage()
            );

            return "redirect:/checkout";
        }
    }

    // Order Confirmation Page
    @GetMapping("/order-success/{id}")
    public String orderSuccess(
            @PathVariable Long id,
            Model model) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));

        model.addAttribute("order", order);

        return "order-success";
    }


    // View Customer Order History
    @GetMapping("/order-history")
    public String orderHistory(
            Model model,
            Authentication authentication) {

        String email = authentication.getName();

        model.addAttribute(
                "orders",
                orderRepository.findByEmailOrderByOrderDateDesc(email)
        );

        model.addAttribute("customerEmail", email);

        return "order-history";
    }


    @GetMapping("/my-orders")
    public String showMyOrdersPage() {
        return "my-orders";
    }


    // View Individual Order Details
    @GetMapping("/order-details/{id}")
    public String orderDetails(
            @PathVariable Long id,
            Model model,
            Authentication authentication) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));

        validateOrderOwnership(order, authentication);

        model.addAttribute("order", order);

        return "order-details";
    }

    // Cancel Order
    @PostMapping("/cancel-order/{id}")
    public String cancelOrder(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes,
            Authentication authentication) {

        try {
            Order order = orderRepository.findById(id)
                    .orElseThrow(() ->
                            new RuntimeException("Order not found"));

            // Verify order ownership
            validateOrderOwnership(order, authentication);

            orderService.cancelOrder(id);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Your order has been cancelled successfully!"
            );

        } catch (RuntimeException e) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    e.getMessage()
            );
        }

        return "redirect:/my-orders";
    }
    private void validateOrderOwnership(Order order, Authentication authentication) {

        String loggedInEmail = authentication.getName();

        if (!order.getEmail().equalsIgnoreCase(loggedInEmail)) {
            throw new AccessDeniedException("You cannot access this order");
        }
    }

}

