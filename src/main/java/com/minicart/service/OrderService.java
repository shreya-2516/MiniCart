
package com.minicart.service;

import com.minicart.entity.CartItem;
import com.minicart.entity.Order;
import com.minicart.entity.OrderItem;
import com.minicart.entity.Product;
import com.minicart.repository.OrderRepository;
import com.minicart.repository.ProductRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartService cartService;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository,
                        CartService cartService,
                        ProductRepository productRepository) {

        this.orderRepository = orderRepository;
        this.cartService = cartService;
        this.productRepository = productRepository;
    }

    @Transactional
    public Order placeOrder(String customerName,
                            String email,
                            String phone,
                            String address) {

        // Get only logged-in customer's cart items
        List<CartItem> cartItems = cartService.getCartItems();

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Your cart is empty!");
        }

        Order order = new Order();

        order.setCustomerName(customerName);
        order.setEmail(email);
        order.setPhone(phone);
        order.setAddress(address);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("PLACED");

        BigDecimal totalAmount = BigDecimal.ZERO;

        for (CartItem cartItem : cartItems) {

            Product product = productRepository.findById(
                    cartItem.getProduct().getId()
            ).orElseThrow(() ->
                    new RuntimeException("Product not found"));

            int quantity = cartItem.getQuantity();

            if (product.getStock() == null ||
                    quantity > product.getStock()) {

                throw new RuntimeException(
                        "Not enough stock for " + product.getName()
                );
            }

            // Calculate item total
            BigDecimal itemTotal = product.getPrice()
                    .multiply(BigDecimal.valueOf(quantity));

            totalAmount = totalAmount.add(itemTotal);

            // Create Order Item
            OrderItem orderItem = new OrderItem();

            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(quantity);
            orderItem.setPrice(product.getPrice());

            order.getOrderItems().add(orderItem);

            // Reduce product stock
            product.setStock(product.getStock() - quantity);
        }

        order.setTotalAmount(totalAmount);

        // Save order and its items
        Order savedOrder = orderRepository.save(order);

        // Clear only logged-in customer's cart
        cartService.clearCart();

        return savedOrder;
    }

    @Transactional
    public void cancelOrder(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));

        if (!"PLACED".equals(order.getStatus())) {
            throw new RuntimeException(
                    "This order cannot be cancelled");
        }

        for (OrderItem item : order.getOrderItems()) {

            Product product = item.getProduct();

            product.setStock(
                    product.getStock() + item.getQuantity());

            productRepository.save(product);
        }

        order.setStatus("CANCELLED");

        orderRepository.save(order);
    }
}
