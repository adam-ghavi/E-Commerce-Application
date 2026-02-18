package com.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.CommandLineRunner;

import com.app.repositories.ProductRepo;
import com.app.repositories.RoleRepo;
import com.app.repositories.UserRepo;
import com.app.repositories.AddressRepo;
import com.app.repositories.CartItemRepo;
import com.app.repositories.CartRepo;
import com.app.repositories.CategoryRepo;
import com.app.repositories.OrderItemRepo;
import com.app.repositories.OrderRepo;
import com.app.repositories.PaymentRepo;
import com.app.entites.Product;
import com.app.entites.Role;
import com.app.entites.User;
import com.app.entites.Address;
import com.app.entites.Cart;
import com.app.entites.CartItem;
import com.app.entites.Category;
import com.app.entites.Order;
import com.app.entites.OrderItem;
import com.app.entites.Payment;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner initDatabase(
            ProductRepo productRepo,
            CategoryRepo categoryRepo,
            AddressRepo addressRepo,
            UserRepo userRepo,
            RoleRepo roleRepo,
            CartRepo cartRepo,
            CartItemRepo cartItemRepo,
            OrderRepo orderRepo,
            OrderItemRepo orderItemRepo,
            PaymentRepo paymentRepo) {
        Random random = new Random();

        return args -> {
            if (categoryRepo.count() == 0) {
                // address
                Address address = new Address();
                address.setPincode("69108");
                address.setBuildingName("Empire State");
                address.setCity("New York");
                address.setCountry("USA");
                address.setState("Washington");
                address.setStreet("Empire Street");

                // user
                User user = new User();
                user.setFirstName("Andrew");
                user.setLastName("Kolenski");
                Role userRole = roleRepo.findById(AppConstants.USER_ID).orElse(null);
                Set<Role> roles = new HashSet<>();
                roles.add(userRole);
                user.setRoles(roles);

                List<Address> userAddresses = new ArrayList<Address>();
                userAddresses.add(address);
                user.setAddresses(userAddresses);

                List<User> addressUsers = new ArrayList<User>();
                addressUsers.add(user);
                address.setUsers(addressUsers);
                user.setEmail("ankol@email.com");
                user.setPassword("AnKol@123");
                user.setMobileNumber("081111111111");
                userRepo.save(user);
                addressRepo.save(address);

                // categories
                Category category0 = new Category();
                category0.setCategoryName("Category 0");
                categoryRepo.save(category0);

                // products
                List<Product> products = new ArrayList<>();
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
                    products.add(product);
                    productRepo.save(product);
                }

                /*
                 * =======================
                 * CART + CART ITEMS
                 * =======================
                 */
                Cart cart = new Cart();
                cart.setUser(user);

                List<CartItem> cartItems = new ArrayList<>();

                for (int i = 0; i < 2; i++) {
                    Product prod = products.get(i);

                    CartItem item = new CartItem();
                    item.setCart(cart);
                    item.setProduct(prod);
                    item.setQuantity(2);
                    item.setDiscount(5);
                    item.setProductPrice(prod.getSpecialPrice());

                    cartItems.add(item);
                }

                cart.setCartItems(cartItems);
                cart.setTotalPrice(cartItems.stream()
                        .mapToDouble(ci -> ci.getProductPrice() * ci.getQuantity())
                        .sum());

                cartRepo.save(cart);

                /*
                 * =======================
                 * ORDERS + ORDER ITEMS
                 * =======================
                 */
                Order order1 = new Order();
                order1.setEmail(user.getEmail());
                order1.setOrderDate(LocalDate.now());
                order1.setOrderStatus("PLACED");

                Order order2 = new Order();
                order2.setEmail(user.getEmail());
                order2.setOrderDate(LocalDate.now());
                order2.setOrderStatus("SHIPPED");

                orderRepo.saveAll(Arrays.asList(order1, order2));

                List<OrderItem> orderItems = new ArrayList<>();

                for (int i = 2; i < 4; i++) {
                    Product prod = products.get(i);

                    OrderItem oi = new OrderItem();
                    oi.setOrder(order1);
                    oi.setProduct(prod);
                    oi.setQuantity(1);
                    oi.setDiscount(5);
                    oi.setOrderedProductPrice(prod.getSpecialPrice());

                    orderItems.add(oi);
                }

                for (int i = 4; i < 6; i++) {
                    Product prod = products.get(i);

                    OrderItem oi = new OrderItem();
                    oi.setOrder(order2);
                    oi.setProduct(prod);
                    oi.setQuantity(1);
                    oi.setDiscount(10);
                    oi.setOrderedProductPrice(prod.getSpecialPrice());

                    orderItems.add(oi);
                }

                orderItemRepo.saveAll(orderItems);

                order1.setTotalAmount(orderItems.stream()
                        .filter(i -> i.getOrder().equals(order1))
                        .mapToDouble(i -> i.getOrderedProductPrice() * i.getQuantity())
                        .sum());

                order2.setTotalAmount(orderItems.stream()
                        .filter(i -> i.getOrder().equals(order2))
                        .mapToDouble(i -> i.getOrderedProductPrice() * i.getQuantity())
                        .sum());

                /*
                 * =======================
                 * PAYMENTS
                 * =======================
                 */
                Payment pay1 = new Payment();
                pay1.setPaymentMethod("Credit Card");
                pay1.setOrder(order1);
                order1.setPayment(pay1);

                Payment pay2 = new Payment();
                pay2.setPaymentMethod("Bank Transfer");
                pay2.setOrder(order2);
                order2.setPayment(pay2);

                paymentRepo.saveAll(Arrays.asList(pay1, pay2));

                orderRepo.saveAll(Arrays.asList(order1, order2));
            }
        };
    }
}
