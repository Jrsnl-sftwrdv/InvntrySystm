package Cmprg.InvntrySystm;

import Cmprg.InvntrySystm.model.Product;
import Cmprg.InvntrySystm.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner loadSampleData(ProductRepository repo) {
        return args -> {
            repo.save(new Product("Laptop",         "Electronics", 45000.0, 25));
            repo.save(new Product("Wireless Mouse",  "Electronics", 850.0,   8));
            repo.save(new Product("USB-C Hub",       "Electronics", 1200.0,  5));
            repo.save(new Product("Office Chair",    "Furniture",   7500.0,  15));
            repo.save(new Product("Standing Desk",   "Furniture",   12000.0, 3));
            repo.save(new Product("Notebook",        "Stationery",  120.0,   100));
            repo.save(new Product("Ballpen (12pcs)", "Stationery",  80.0,    0));
            repo.save(new Product("Whiteboard",      "Office",      2500.0,  10));

            System.out.println("Sample data loaded! Visit http://localhost:8080/api/products");
        };
    }
}
