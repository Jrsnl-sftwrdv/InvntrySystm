    package Cmprg.InvntrySystm.model;

    import jakarta.persistence.*;
    import jakarta.validation.constraints.*;

    @Entity //This means that whatever it is that's inside this one is a model and the model would have certain attributes that would be stored in a table in our H2 Database
    @Table(name = "products") //the name of the table in our H2 Database
    public class Product { //our class of model (Product)

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY) // This automates the ID used (Incriments) the Id per product so that each product has its own unique Id 
        private Long id;

        @NotBlank(message = "Product name is required") //Bean Validation constraint, it allows us to automatically evaluates if the Name field is filled, if not or it contains spaces, the message will automatically displayed
        @Column(nullable = false)   //This constraints on our Database rather than our Front end field 
        private String name;

        @NotBlank(message = "Category is required") //Bean Validation constraint
        private String category;

        @NotNull(message = "Price is required") //Bean Validation constraint
        @DecimalMin(value = "0.0", inclusive = false, message = "Price must be positive")
        private Double price;

        @NotNull(message = "Stock quantity is required") //Bean Validation constraint
        @Min(value = 0, message = "Stock cannot be negative")
        private Integer stockQuantity;

        private Integer lowStockThreshold = 10;

        public Product() {} //Spring Boot requires this as a blueprint for our final Model (Product) to be field in our constructor 
    
        public Product(String name, String category, Double price, Integer stockQuantity) {     //Our constructor 
            this.name = name;
            this.category = category;
            this.price = price;
            this.stockQuantity = stockQuantity;
        }
        //Business logic that evaluates the Stock Threshold if its low on stock 
        public boolean isLowStock() {
            return this.stockQuantity <= this.lowStockThreshold;
        }

        //Getters for StockStatus after the evaluation on our threshold 
        public String getStockStatus() {
            if (this.stockQuantity == 0) return "OUT_OF_STOCK"; 
            if (isLowStock()) return "LOW_STOCK";
            return "IN_STOCK";
        }

        //Getters and setters for our Model (Product) attributes
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getCategory() { return category; }
        public void setCategory(String category) { this.category = category; }

        public Double getPrice() { return price; }
        public void setPrice(Double price) { this.price = price; }

        public Integer getStockQuantity() { return stockQuantity; }
        public void setStockQuantity(Integer stockQuantity) { this.stockQuantity = stockQuantity; }

        public Integer getLowStockThreshold() { return lowStockThreshold; }
        public void setLowStockThreshold(Integer lowStockThreshold) { this.lowStockThreshold = lowStockThreshold; }
    }
