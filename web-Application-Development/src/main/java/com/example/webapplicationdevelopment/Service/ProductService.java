package com.example.webapplicationdevelopment.Service;

import com.example.webapplicationdevelopment.Model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
@Service
public class ProductService {


        private final ArrayList<Product> products = new ArrayList<>();

        // ================= CRUD =================

        // GET: Return all products
        public ArrayList<Product> getProducts() {
            return products;
        }

        // ADD: Add a new product
        public boolean addProduct(Product product) {

            for (Product p : products) {
                if (p.getId().equals(product.getId())) {
                    return false;
                }
            }

            products.add(product);
            return true;
        }

        // UPDATE: Update product information
        public boolean updateProduct(String id, Product product) {

            for (Product p : products) {

                if (p.getId().equals(id)) {

                    p.setName(product.getName());
                    p.setPrice(product.getPrice());
                    p.setCategoryID(product.getCategoryID());

                    // Update product dimensions
                    p.setLength(product.getLength());
                    p.setWidth(product.getWidth());
                    p.setHeight(product.getHeight());

                    return true;
                }
            }

            return false;
        }

        // DELETE: Remove product
        public boolean deleteProduct(String id) {

            for (Product p : products) {

                if (p.getId().equals(id)) {
                    products.remove(p);
                    return true;
                }
            }

            return false;
        }

        // ================= EXTRA ENDPOINTS =================

        // 1. Smart Room Shopping
        // Suggest products based on the room color
        public ArrayList<Product> smartRoomShopping(String roomColor) {

            ArrayList<Product> suggestions = new ArrayList<>();

            String[] keywords;

            if (roomColor.equalsIgnoreCase("white")) {
                keywords = new String[]{"gray", "wooden", "black"};

            } else if (roomColor.equalsIgnoreCase("blue")) {
                keywords = new String[]{"white", "gray", "silver"};

            } else if (roomColor.equalsIgnoreCase("beige")) {
                keywords = new String[]{"brown", "cream", "golden"};

            } else {
                keywords = new String[]{"neutral", "white"};
            }

            // Search for matching products
            for (Product p : products) {

                for (String keyword : keywords) {

                    if (p.getName().toLowerCase().contains(keyword)) {
                        suggestions.add(p);
                        break;
                    }
                }
            }

            return suggestions;
        }

        // 2. Voice Problem Solver
        // Suggest products based on a written problem
        public ArrayList<Product> voiceProblemSolver(String problem) {

            ArrayList<Product> suggestions = new ArrayList<>();

            String[] keywords;

            if (problem.equalsIgnoreCase("back pain")) {
                keywords = new String[]{"chair", "pillow"};

            } else if (problem.equalsIgnoreCase("dark room")) {
                keywords = new String[]{"lamp", "light"};

            } else if (problem.equalsIgnoreCase("slow laptop")) {
                keywords = new String[]{"ssd", "ram"};

            } else {
                return suggestions;
            }

            for (Product p : products) {

                for (String keyword : keywords) {

                    if (p.getName().toLowerCase().contains(keyword)) {
                        suggestions.add(p);
                        break;
                    }
                }
            }

            return suggestions;
        }

        // 4. Virtual Size Assistant
        // Recommend clothing size based on chest measurement
        public String virtualSizeAssistant(String productId, int chestSize) {

            if (chestSize <= 0) {
                return "Invalid chest size";
            }

            for (Product p : products) {

                if (p.getId().equals(productId)) {

                    String size;

                    if (chestSize < 90) {
                        size = "S";

                    } else if (chestSize < 100) {
                        size = "M";

                    } else if (chestSize < 110) {
                        size = "L";

                    } else {
                        size = "XL";
                    }

                    return "Product: " + p.getName() + " | Recommended size: " + size;
                }
            }

            return "Product not found";
        }

        // 5. Product Compatibility Checker
        // Compare two products using their names
        public String checkCompatibility(String productId1, String productId2) {

            Product product1 = null;
            Product product2 = null;

            for (Product p : products) {

                if (p.getId().equals(productId1)) {
                    product1 = p;
                }

                if (p.getId().equals(productId2)) {
                    product2 = p;
                }
            }

            if (product1 == null || product2 == null) {
                return "Product not found";
            }

            String name1 = product1.getName().toLowerCase();
            String name2 = product2.getName().toLowerCase();

            if ((name1.contains("laptop") && name2.contains("charger")) || (name2.contains("laptop") && name1.contains("charger"))) {

                return "Potentially compatible: " + product1.getName() + " and " + product2.getName();
            }

            return "Compatibility not confirmed";
        }

        // 6. Smart Gift Finder
        // Find gifts matching the budget and interest
        public ArrayList<Product> smartGiftFinder(double budget, String interest) {

            ArrayList<Product> suggestions = new ArrayList<>();

            if (budget <= 0 || interest == null || interest.isBlank()) {
                return suggestions;
            }

            for (Product p : products) {

                if (p.getPrice() <= budget && p.getName().toLowerCase().contains(interest.toLowerCase())) {
                    suggestions.add(p);
                }
            }

            return suggestions;
        }

        // 7. Eco-Friendly Shopping Assistant
        // Find products with eco-related keywords
        public ArrayList<Product> ecoFriendlyProducts() {

            ArrayList<Product> suggestions = new ArrayList<>();

            String[] keywords = {"eco", "recycled", "reusable", "bamboo", "solar"};

            for (Product p : products) {

                String productName = p.getName().toLowerCase();

                for (String keyword : keywords) {

                    if (productName.contains(keyword)) {
                        suggestions.add(p);
                        break;
                    }
                }
            }

            return suggestions;
        }

        // 8. Smart Return Prevention
        // Check budget and available space before purchase
        public String checkProductSuitability(String productId, double budget, double availableLength, double availableWidth, double availableHeight) {

            // Validate customer inputs
            if (budget <= 0 || availableLength <= 0 || availableWidth <= 0 || availableHeight <= 0) {

                return "Invalid budget or dimensions";
            }

            for (Product p : products) {

                if (p.getId().equals(productId)) {

                    // Check if the product is within budget
                    if (p.getPrice() > budget) {
                        return "Product exceeds your budget";
                    }

                    // Check if the product fits the available space
                    if (p.getLength() > availableLength || p.getWidth() > availableWidth || p.getHeight() > availableHeight) {

                        return "Product does not fit your available space";
                    }

                    return "Product is suitable for your budget and space";
                }
            }

            return "Product not found";
        }
    }