package com.example.webapplicationdevelopment.Controller;

import com.example.webapplicationdevelopment.Api.ApiResponse;
import com.example.webapplicationdevelopment.Model.Product;
import com.example.webapplicationdevelopment.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;


@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/product")
public class productController {

        private final ProductService service;

        // ================= CRUD =================

        // GET: Return all products
        @GetMapping("/get")
        public ResponseEntity<?> getProducts() {
            ArrayList<Product> products =service.getProducts();
            return ResponseEntity.status(200).body(products);
        }

        // ADD: Add product after validation
        @PostMapping("/add")
        public ResponseEntity<?> addProduct(@RequestBody @Valid Product product, Errors errors) {

            if (errors.hasErrors()) {
                return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
            }

            if (!service.addProduct(product)) {
                return ResponseEntity.status(400).body(new ApiResponse("Product ID already exists"));
            }

            return ResponseEntity.status(200).body(new ApiResponse("Product added successfully"));
        }

        // UPDATE: Modify product information and dimensions
        @PutMapping("/update/{id}")
        public ResponseEntity<?> updateProduct(@PathVariable String id, @RequestBody @Valid Product product, Errors errors) {

            if (errors.hasErrors()) {
                return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
            }

            if (!service.updateProduct(id, product)) {
                return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
            }

            return ResponseEntity.status(200).body(new ApiResponse("Product updated successfully"));
        }

        // DELETE: Remove product
        @DeleteMapping("/delete/{id}")
        public ResponseEntity<?> deleteProduct(@PathVariable String id) {

            if (!service.deleteProduct(id)) {
                return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
            }

            return ResponseEntity.status(200).body(new ApiResponse("Product deleted successfully"));
        }

        // ================= EXTRA ENDPOINTS =================

        // 1. Smart Room Shopping
        @GetMapping("/smart-room/{roomColor}")
        public ResponseEntity<?> smartRoomShopping(@PathVariable String roomColor) {
            ArrayList<Product> products =service.smartRoomShopping(roomColor);
            return ResponseEntity.status(200).body(products);
        }

        // 2. Voice Problem Solver
        @GetMapping("/voice-problem/{problem}")
        public ResponseEntity<?> voiceProblemSolver(@PathVariable String problem) {
            ArrayList<Product> products =service.voiceProblemSolver(problem);
            return ResponseEntity.status(200).body(products);
        }

        // 4. Virtual Size Assistant
        @GetMapping("/size-assistant/{productId}/{chestSize}")
        public ResponseEntity<?> virtualSizeAssistant(@PathVariable String productId, @PathVariable int chestSize) {

            String result = service.virtualSizeAssistant(productId, chestSize);

            if (result.equals("Product not found") || result.equals("Invalid chest size")) {

                return ResponseEntity.status(400).body(result);
            }

            return ResponseEntity.status(200).body(result);
        }

        // 5. Product Compatibility Checker
        @GetMapping("/compatibility/{productId1}/{productId2}")
        public ResponseEntity<?> checkCompatibility(@PathVariable String productId1, @PathVariable String productId2) {

            String result = service.checkCompatibility(productId1, productId2);

            if (result.equals("Product not found")) {
                return ResponseEntity.status(400).body(result);
            }

            return ResponseEntity.status(200).body(result);
        }

        // 6. Smart Gift Finder
        @GetMapping("/smart-gift/{budget}/{interest}")
        public ResponseEntity<?> smartGiftFinder(@PathVariable double budget, @PathVariable String interest) {

            if (budget <= 0 || interest.isBlank()) {
                return ResponseEntity.status(400).body(new ApiResponse("Invalid budget or interest"));
            }

            return ResponseEntity.status(200).body(service.smartGiftFinder(budget, interest));
        }

        // 7. Eco-Friendly Shopping Assistant
        @GetMapping("/eco-friendly")
        public ResponseEntity<?> ecoFriendlyProducts() {
            ArrayList<Product> products =service.ecoFriendlyProducts();
            return ResponseEntity.status(200).body(products);
        }

        // 8. Smart Return Prevention
        @GetMapping("/check-suitability/{productId}/{budget}/{length}/{width}/{height}")
        public ResponseEntity<?> checkProductSuitability(@PathVariable String productId, @PathVariable double budget, @PathVariable double length, @PathVariable double width, @PathVariable double height) {

            String result = service.checkProductSuitability(productId, budget, length, width, height);

            if (result.equals("Product not found") || result.equals("Invalid budget or dimensions")) {

                return ResponseEntity.status(400).body(result);
            }

            return ResponseEntity.status(200).body(result);
        }
    }