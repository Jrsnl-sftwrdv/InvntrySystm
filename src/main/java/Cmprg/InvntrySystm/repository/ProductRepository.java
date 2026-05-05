package Cmprg.InvntrySystm.repository;

import Cmprg.InvntrySystm.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategory(String category);

    @Query("SELECT p FROM Product p WHERE p.stockQuantity <= p.lowStockThreshold")
    List<Product> findLowStockProducts();

    List<Product> findByStockQuantity(Integer stockQuantity);

    List<Product> findByNameContainingIgnoreCase(String name);
}
