package com.example.ecommerce.component;

import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DataSeeder(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        Product p1 = new Product("Laptop", "High-end Gaming Laptop", 75000.0, 10);
        p1.setId("prod_laptop");
        productRepository.save(p1);

        Product p2 = new Product("Mouse", "Wireless Optical Mouse", 1500.0, 50);
        p2.setId("prod_mouse");
        productRepository.save(p2);

        Product p3 = new Product("Keyboard", "Mechanical RGB Keyboard", 3000.0, 30);
        p3.setId("prod_keyboard");
        productRepository.save(p3);

        System.out.println("--- Data Seeding Completed ---");
        System.out.println("Created Product: prod_laptop (Laptop)");
        System.out.println("Created Product: prod_mouse (Mouse)");
        System.out.println("Created Product: prod_keyboard (Keyboard)");
        System.out.println("------------------------------");
    }
}
