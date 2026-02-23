package com.app.config;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.app.entites.Address;
import com.app.entites.Cart;
import com.app.entites.CartItem;
import com.app.entites.Category;
import com.app.entites.CreditCardPayment;
import com.app.entites.Order;
import com.app.entites.OrderItem;
import com.app.entites.Product;
import com.app.entites.Role;
import com.app.entites.User;
import com.app.repositories.AddressRepo;
import com.app.repositories.CartItemRepo;
import com.app.repositories.CartRepo;
import com.app.repositories.CategoryRepo;
import com.app.repositories.OrderItemRepo;
import com.app.repositories.OrderRepo;
import com.app.repositories.PaymentRepo;
import com.app.repositories.ProductRepo;
import com.app.repositories.RoleRepo;
import com.app.repositories.UserRepo;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(
            ProductRepo productRepo,
            CategoryRepo categoryRepo,
            RoleRepo roleRepo,
            UserRepo userRepo,
            AddressRepo addressRepo,
            CartRepo cartRepo,
            CartItemRepo cartItemRepo,
            OrderRepo orderRepo,
            OrderItemRepo orderItemRepo,
            PaymentRepo paymentRepo,
            PasswordEncoder passwordEncoder) {
        Random random = new Random();

        return args -> {
            if (categoryRepo.count() == 0) {
                // Roles
                Role roleAdmin = new Role(101L, "ROLE_ADMIN");
                Role roleUser = new Role(102L, "ROLE_USER");
                roleRepo.save(roleAdmin);
                roleRepo.save(roleUser);

                // Categories
                Category categoryElectronics = new Category();
                categoryElectronics.setCategoryName("Electronics");
                categoryRepo.save(categoryElectronics);

                Category categoryClothing = new Category();
                categoryClothing.setCategoryName("Clothing");
                categoryRepo.save(categoryClothing);

                Category categoryBooks = new Category();
                categoryBooks.setCategoryName("Books");
                categoryRepo.save(categoryBooks);

                // Products
                Category[] categories = { categoryElectronics, categoryClothing, categoryBooks };
                List<Product> products = new ArrayList<>();
                for (int i = 0; i < 10; i++) {
                    Product product = new Product();
                    product.setProductName("Product " + i);
                    product.setImage("product" + i + ".jpg");
                    product.setDescription("This is Product " + i + " - a great item for your needs");
                    product.setQuantity(random.nextInt(1, 100));
                    product.setPrice(random.nextInt(10000, 1000000));
                    product.setDiscount(random.nextInt(100));
                    product.setSpecialPrice(random.nextInt(10000, 1000000));
                    product.setCategory(categories[i % categories.length]);
                    productRepo.save(product);
                    products.add(product);
                }

                // Users
                Set<Role> adminRoles = new HashSet<>();
                adminRoles.add(roleAdmin);
                adminRoles.add(roleUser);

                Set<Role> userRoles = new HashSet<>();
                userRoles.add(roleUser);

                User admin = new User();
                admin.setFirstName("Admin");
                admin.setLastName("User");
                admin.setMobileNumber("1234567890");
                admin.setEmail("admin@example.com");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setAccountBalance(BigDecimal.valueOf(50000));
                admin.setRoles(adminRoles);
                userRepo.save(admin);

                User customer = new User();
                customer.setFirstName("John");
                customer.setLastName("Doe");
                customer.setMobileNumber("9876543210");
                customer.setEmail("user@example.com");
                customer.setPassword(passwordEncoder.encode("user123"));
                customer.setAccountBalance(BigDecimal.valueOf(25000));
                customer.setRoles(userRoles);
                userRepo.save(customer);

                // Addresses
                Address address1 = new Address("Indonesia", "Jakarta", "Jakarta Selatan", "123456", "Jalan Sudirman No 10", "Gedung Plaza");
                address1 = addressRepo.save(address1);

                Address address2 = new Address("Indonesia", "West Java", "Bandung", "40111", "Jalan Braga No 25", "Gedung Braga City");
                address2 = addressRepo.save(address2);

                // Link addresses to users
                admin.getAddresses().add(address1);
                admin.getAddresses().add(address2);
                userRepo.save(admin);

                customer.getAddresses().add(address1);
                userRepo.save(customer);

                // Carts
                Cart adminCart = new Cart();
                adminCart.setUser(admin);
                adminCart.setTotalPrice(0.0);
                adminCart = cartRepo.save(adminCart);
                admin.setCart(adminCart);
                userRepo.save(admin);

                Cart customerCart = new Cart();
                customerCart.setUser(customer);
                customerCart.setTotalPrice(0.0);
                customerCart = cartRepo.save(customerCart);
                customer.setCart(customerCart);
                userRepo.save(customer);

                // Cart items for customer
                Product p0 = products.get(0);
                Product p1 = products.get(1);
                CartItem cartItem1 = new CartItem();
                cartItem1.setCart(customerCart);
                cartItem1.setProduct(p0);
                cartItem1.setQuantity(2);
                cartItem1.setDiscount(p0.getDiscount());
                cartItem1.setProductPrice(p0.getPrice());
                cartItemRepo.save(cartItem1);

                CartItem cartItem2 = new CartItem();
                cartItem2.setCart(customerCart);
                cartItem2.setProduct(p1);
                cartItem2.setQuantity(1);
                cartItem2.setDiscount(p1.getDiscount());
                cartItem2.setProductPrice(p1.getPrice());
                cartItemRepo.save(cartItem2);

                double cartTotal = (p0.getPrice() * 2 * (100 - p0.getDiscount()) / 100) + (p1.getPrice() * (100 - p1.getDiscount()) / 100);
                customerCart.setTotalPrice(cartTotal);
                cartRepo.save(customerCart);

                // Payment
                CreditCardPayment payment = new CreditCardPayment();
                payment.setPaymentMethod("Credit Card");
                payment.setCardHolderName("John Doe");
                payment.setCardLast4("4242");
                payment.setCardExpMonth(12);
                payment.setCardExpYear(2027);
                payment = (CreditCardPayment) paymentRepo.save(payment);

                // Order
                Order order = new Order();
                order.setEmail(customer.getEmail());
                order.setOrderDate(LocalDate.now());
                order.setPayment(payment);
                order.setOrderStatus("DELIVERED");
                order.setTotalAmount(cartTotal);
                order = orderRepo.save(order);

                // Order items
                OrderItem orderItem1 = new OrderItem();
                orderItem1.setOrder(order);
                orderItem1.setProduct(p0);
                orderItem1.setQuantity(2);
                orderItem1.setDiscount(p0.getDiscount());
                orderItem1.setOrderedProductPrice(p0.getPrice());
                orderItemRepo.save(orderItem1);

                OrderItem orderItem2 = new OrderItem();
                orderItem2.setOrder(order);
                orderItem2.setProduct(p1);
                orderItem2.setQuantity(1);
                orderItem2.setDiscount(p1.getDiscount());
                orderItem2.setOrderedProductPrice(p1.getPrice());
                orderItemRepo.save(orderItem2);
            }
        };
    }
}
