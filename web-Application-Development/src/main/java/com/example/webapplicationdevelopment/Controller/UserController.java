package com.example.webapplicationdevelopment.Controller;

import com.example.webapplicationdevelopment.Api.ApiResponse;
import com.example.webapplicationdevelopment.Model.User;
import com.example.webapplicationdevelopment.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user")
public class UserController {

        private final UserService service;

        // ================= CRUD =================

        // GET: Return all users
        @GetMapping("/get")
        public ResponseEntity<?> getUsers() {
            ArrayList<User> users =service.getUsers();
            return ResponseEntity.status(200).body(users);
        }

        // ADD: Create user
        @PostMapping("/add")
        public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors) {

            if (errors.hasErrors()) {
                return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
            }

            if (!service.addUser(user)) {
                return ResponseEntity.status(400).body(new ApiResponse("User ID already exists"));
            }

            return ResponseEntity.status(200).body("User added successfully");
        }

        // UPDATE: Modify user
        @PutMapping("/update/{id}")
        public ResponseEntity<?> updateUser(@PathVariable String id, @RequestBody @Valid User user, Errors errors) {

            if (errors.hasErrors()) {
                return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
            }

            if (!service.updateUser(id, user)) {
                return ResponseEntity.status(400).body(new ApiResponse("User not found"));
            }

            return ResponseEntity.status(200).body(new ApiResponse("User updated successfully"));
        }

        // DELETE: Remove user
        @DeleteMapping("/delete/{id}")
        public ResponseEntity<?> deleteUser(@PathVariable String id) {

            if (!service.deleteUser(id)) {
                return ResponseEntity.status(400).body(new ApiResponse("User not found"));
            }

            return ResponseEntity.status(200).body(new ApiResponse("User deleted successfully"));
        }

        // ================= REQUIREMENT 12 =================

        @PostMapping("/buy/{userId}/{productId}/{merchantId}")
        public ResponseEntity<?> buyProduct(@PathVariable String userId, @PathVariable String productId, @PathVariable String merchantId) {

            String result = service.buyProduct(userId, productId, merchantId);

            if (!result.equals("Product purchased successfully")) {
                return ResponseEntity.status(400).body(result);
            }

            return ResponseEntity.status(200).body(result);
        }

        // ================= EXTRA ENDPOINT 3 =================

        // Smart Product Recycling
        @PostMapping("/recycle/{userId}/{productId}/{condition}")
    public ResponseEntity<?> recycleProduct(@PathVariable String userId, @PathVariable String productId, @PathVariable String condition) {

        String result = service.recycleProduct(userId, productId, condition);

        if (result.equals("User not found") || result.equals("Product not found") || result.equals("Product condition not accepted")) {

            return ResponseEntity.status(400).body(new ApiResponse(result));
        }

        return ResponseEntity.status(200).body(new ApiResponse(result));
    }
}
