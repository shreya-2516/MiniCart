
package com.minicart.controller;

import com.minicart.repository.OrderRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/orders")
public class AdminOrderController {

    private final OrderRepository orderRepository;

    public AdminOrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // Display all customer orders
    @GetMapping
    public String showAllOrders(Model model) {

        model.addAttribute(
                "orders",
                orderRepository.findAllByOrderByOrderDateDesc()
        );

        return "admin-orders";
    }
}
