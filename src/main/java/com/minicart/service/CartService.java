
package com.minicart.service;

import com.minicart.entity.CartItem;
import com.minicart.entity.Product;
import com.minicart.entity.User;

import com.minicart.repository.CartRepository;
import com.minicart.repository.ProductRepository;
import com.minicart.repository.UserRepository;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public CartService(CartRepository cartRepository,
                       ProductRepository productRepository,
                       UserRepository userRepository) {

        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    // Get currently logged-in user
    private User getLoggedInUser() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }

    // Add product to customer's cart
    public CartItem addToCart(Long productId, Integer quantity) {

        User user = getLoggedInUser();

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        if (quantity == null || quantity <= 0) {
            throw new RuntimeException("Invalid quantity");
        }

        CartItem cartItem = cartRepository
                .findByProductAndUser(product, user)
                .orElse(null);

        int requestedQuantity = quantity;

        if (cartItem != null) {
            requestedQuantity += cartItem.getQuantity();
        }

        if (product.getStock() == null ||
                requestedQuantity > product.getStock()) {
            throw new RuntimeException("Not enough stock available");
        }

        if (cartItem != null) {
            cartItem.setQuantity(requestedQuantity);
        } else {
            cartItem = new CartItem();
            cartItem.setProduct(product);
            cartItem.setUser(user);
            cartItem.setQuantity(quantity);
            cartItem.setPrice(product.getPrice().doubleValue());
        }

        return cartRepository.save(cartItem);
    }

    // Get only logged-in customer's cart
    public List<CartItem> getCartItems() {

        User user = getLoggedInUser();

        return cartRepository.findByUser(user);
    }

    // Update cart quantity
    public CartItem updateQuantity(Long id, Integer quantity) {

        User user = getLoggedInUser();

        CartItem cartItem = cartRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Cart item not found"));

        if (!cartItem.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized cart access");
        }

        if (quantity == null || quantity <= 0) {
            throw new RuntimeException("Invalid quantity");
        }

        Product product = cartItem.getProduct();

        if (quantity > product.getStock()) {
            throw new RuntimeException("Not enough stock available");
        }

        cartItem.setQuantity(quantity);

        return cartRepository.save(cartItem);
    }

    // Remove item from customer's cart
    public void removeFromCart(Long id) {

        User user = getLoggedInUser();

        CartItem cartItem = cartRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Cart item not found"));

        if (!cartItem.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized cart access");
        }

        cartRepository.delete(cartItem);
    }

    // Clear only the logged-in customer's cart
    public void clearCart() {
        User user = getLoggedInUser();
        List<CartItem> cartItems = cartRepository.findByUser(user);
        cartRepository.deleteAll(cartItems);
    }
}
