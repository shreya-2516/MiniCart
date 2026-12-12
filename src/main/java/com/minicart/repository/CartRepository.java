
package com.minicart.repository;

import com.minicart.entity.CartItem;
import com.minicart.entity.Product;
import com.minicart.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<CartItem, Long> {

    Optional<CartItem> findByProductAndUser(Product product, User user);

    List<CartItem> findByUser(User user);
}
