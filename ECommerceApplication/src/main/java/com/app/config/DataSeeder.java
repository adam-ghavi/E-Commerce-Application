package com.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.CommandLineRunner;

import com.app.repositories.ProductRepo;
import com.app.repositories.CategoryRepo;
import com.app.entites.Product;
import com.app.entites.Category;

import java.util.Random;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner initDatabase(ProductRepo productRepo, CategoryRepo categoryRepo) {
        Random random = new Random();

        return args -> {
            if (categoryRepo.count() == 0) {
                // categories
                Category category0 = new Category();
                category0.setCategoryName("Category 0");
                categoryRepo.save(category0);

                // products
                for (int i = 0; i < 10; i++) {
                    Product product = new Product();
                    product.setProductName("Product " + i);
                    product.setImage("product" + i + ".jpg");
                    product.setDescription("This is Product " + i);
                    product.setQuantity(random.nextInt(1, 100));
                    product.setPrice(random.nextInt(10000, 1000000));
                    product.setDiscount(random.nextInt(100));
                    product.setSpecialPrice(random.nextInt(10000, 1000000));
                    product.setCategory(category0);

                    productRepo.save(product);
                }
            }
        };
    }
}
