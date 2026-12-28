package com.example.webapplicationdevelopment.Service;

import com.example.webapplicationdevelopment.Model.MerchantStock;
import com.example.webapplicationdevelopment.Model.Product;
import com.example.webapplicationdevelopment.Model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class UserService {

        private final ProductService productService;
        private final MerchantService merchantService;
        private final MerchantStockService merchantStockService;


        private final ArrayList<User> users = new ArrayList<>();

        // ================= CRUD =================

        // GET: Return all users
        public ArrayList<User> getUsers() {
            return users;
        }

        // ADD: Add user and prevent duplicate IDs
        public boolean addUser(User user) {

            for (User u : users) {
                if (u.getId().equals(user.getId())) {
                    return false;
                }
            }

            users.add(user);
            return true;
        }

        // UPDATE: Modify user information
        public boolean updateUser(String id, User user) {

            for (User u : users) {

                if (u.getId().equals(id)) {

                    u.setUsername(user.getUsername());
                    u.setPassword(user.getPassword());
                    u.setEmail(user.getEmail());
                    u.setRole(user.getRole());
                    u.setBalance(user.getBalance());

                    return true;
                }
            }

            return false;
        }

        // DELETE: Remove user
        public boolean deleteUser(String id) {

            for (User u : users) {

                if (u.getId().equals(id)) {
                    users.remove(u);
                    return true;
                }
            }

            return false;
        }

        // ================= REQUIREMENT 12 =================


        public String buyProduct(String userId, String productId, String merchantId) {

            User user = null;

            for (User u : users) {
                if (u.getId().equals(userId)) {
                    user = u;
                    break;
                }
            }

            if (user == null) {
                return "User not found";
            }
            Product product = null;

            for (Product p : productService.getProducts()) {
                if (p.getId().equals(productId)) {
                    product = p;
                    break;
                }
            }

            if (product == null) {
                return "Product not found";
            }

            boolean merchantExists = false;

            for (var m : merchantService.getMerchants()) {
                if (m.getId().equals(merchantId)) {
                    merchantExists = true;
                    break;
                }
            }

            if (!merchantExists) {
                return "Merchant not found";
            }

            MerchantStock merchantStock = null;

            for (MerchantStock s : merchantStockService.getStocks()) {

                if (s.getProductId().equals(productId) && s.getMerchantId().equals(merchantId)) {
                    merchantStock = s;
                    break;
                }
            }

            if (merchantStock == null) {
                return "Product not available from this merchant";
            }

            if (merchantStock.getStock() <= 0) {
                return "Product out of stock";
            }

            if (user.getBalance() < product.getPrice()) {
                return "Insufficient balance";
            }

            merchantStock.setStock(merchantStock.getStock() - 1);

            user.setBalance(user.getBalance() - product.getPrice());

            return "Product purchased successfully";
        }

        // ================= EXTRA ENDPOINT 3 =================

        // Smart Product Recycling
        // Check user, product and product condition
        public String recycleProduct(String userId, String productId, String condition) {

            User user = null;
            Product product = null;

            for (User u : users) {
                if (u.getId().equals(userId)) {
                    user = u;
                    break;
                }
            }

            if (user == null) {
                return "User not found";
            }

            // Find product
            for (Product p : productService.getProducts()) {
                if (p.getId().equals(productId)) {
                    product = p;
                    break;
                }
            }

            if (product == null) {
                return "Product not found";
            }

            // Determine a simulated recycling discount
            if (condition.equalsIgnoreCase("good")) {
                return "Recycling request accepted for " + product.getName() + ". Discount: 15%";

            } else if (condition.equalsIgnoreCase("damaged")) {
                return "Recycling request accepted for " + product.getName() + ". Discount: 5%";
            }

            return "Product condition not accepted";
        }
    }
