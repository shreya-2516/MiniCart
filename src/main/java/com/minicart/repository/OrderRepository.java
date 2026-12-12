
package com.minicart.repository;

import com.minicart.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import java.math.BigDecimal;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByEmailOrderByOrderDateDesc(String email);

    // Get all orders, latest first
    List<Order> findAllByOrderByOrderDateDesc();
    // Calculate total revenue from placed orders
    @Query("SELECT COALESCE(SUM(o.totalAmount), 0) FROM Order o WHERE o.status = 'PLACED'")
    BigDecimal calculateTotalRevenue();
}
