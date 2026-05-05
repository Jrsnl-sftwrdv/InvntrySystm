package Cmprg.InvntrySystm.repository;

import Cmprg.InvntrySystm.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByProductId(Long productId);

    List<Order> findByStatus(Order.OrderStatus status);

    List<Order> findByCustomerNameContainingIgnoreCase(String customerName);
}
