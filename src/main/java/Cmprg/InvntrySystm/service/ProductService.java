package Cmprg.InvntrySystm.service;

import Cmprg.InvntrySystm.model.Product;
import Cmprg.InvntrySystm.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service 
public class ProductService {

    @Autowired  //Calling the Product repository object 
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }   //This is called from our Product repository and since it is JPA extended, we are able to call the findAll method on that class so that we can call it here on our service

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }//Optional is used since there is no guarantee that the return statement would return anything since it is conditional whether the Id searched would be found, Optional handles both null and with value

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }  //This saves data unto our repository and from our repository to our H2SQL Database


    //  ------------------UNFINISHED FEATURE------------------------

    // issue: Front end edit fields 

    public Product updateProduct(Long id, Product updatedProduct) {
        Product existing = productRepository.findById(id)  //Fetches the product Id first and then if there is Id found then we store it into the existing variable so that we're able to rewrite the attributes of the model
            .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        //If there's no Id found in that search then the program would stumble in this orElseThrow and would totally stop the process and run the exception message

        existing.setName(updatedProduct.getName());
        existing.setCategory(updatedProduct.getCategory());
        existing.setPrice(updatedProduct.getPrice());
        existing.setStockQuantity(updatedProduct.getStockQuantity());
        existing.setLowStockThreshold(updatedProduct.getLowStockThreshold());

        return productRepository.save(existing);    //Saves our new edited product that was retreived in our Front end dashboard
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }   //Extracts the Id so that our backend knows which product that has the unique Id to delete

    public Product restockProduct(Long id, int quantity) {
        Product product = productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        product.setStockQuantity(product.getStockQuantity() + quantity);
        return productRepository.save(product);
    }   



    public Product reduceStock(Long id, int quantity) {
        Product product = productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        if (product.getStockQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock. Available: " + product.getStockQuantity());
        }



        product.setStockQuantity(product.getStockQuantity() - quantity);
        return productRepository.save(product);
    }

    public List<Product> getLowStockProducts() {
        return productRepository.findLowStockProducts();
    }

    public List<Product> getOutOfStockProducts() {
        return productRepository.findByStockQuantity(0);
    }

    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    public List<Product> searchProducts(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }
}
