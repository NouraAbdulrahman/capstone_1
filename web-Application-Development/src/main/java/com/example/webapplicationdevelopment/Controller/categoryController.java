package com.example.webapplicationdevelopment.Controller;

import com.example.webapplicationdevelopment.Api.ApiResponse;
import com.example.webapplicationdevelopment.Model.Category;
import com.example.webapplicationdevelopment.Service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;


@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/category")
public class categoryController {

        private final CategoryService service;

        // GET: Return all categories
        @GetMapping("/get")
        public ResponseEntity<?> getCategories() {
            ArrayList<Category> categories =service.getCategories();
            return ResponseEntity.status(200).body(categories);
        }

        // ADD: Validate and add category
        @PostMapping("/add")
        public ResponseEntity<?> addCategory(
                @RequestBody @Valid Category category,
                Errors errors) {

            if (errors.hasErrors()) {
                return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
            }

            if (!service.addCategory(category)) {
                return ResponseEntity.status(400).body("Category ID already exists");
            }

            return ResponseEntity.status(200).body(new ApiResponse("Category added successfully"));
        }

        // UPDATE: Modify category
        @PutMapping("/update/{id}")
        public ResponseEntity<?> updateCategory(@PathVariable String id, @RequestBody @Valid Category category, Errors errors) {

            if (errors.hasErrors()) {
                return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
            }

            if (!service.updateCategory(id, category)) {
                return ResponseEntity.status(400).body(new ApiResponse("Category not found"));
            }

            return ResponseEntity.status(200).body(new ApiResponse("Category updated successfully"));
        }

        // DELETE: Remove category
        @DeleteMapping("/delete/{id}")
        public ResponseEntity<?> deleteCategory(@PathVariable String id) {

            if (!service.deleteCategory(id)) {
                return ResponseEntity.status(400).body(new ApiResponse("Category not found"));
            }

            return ResponseEntity.status(200).body(new ApiResponse("Category deleted successfully"));
        }
    }
