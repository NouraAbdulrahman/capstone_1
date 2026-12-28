package com.example.webapplicationdevelopment.Controller;

import com.example.webapplicationdevelopment.Api.ApiResponse;
import com.example.webapplicationdevelopment.Model.Merchant;
import com.example.webapplicationdevelopment.Service.MerchantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/merchant")
public class MerchantController {

        private final MerchantService service;

        // GET: Return all merchants
        @GetMapping("/get")
        public ResponseEntity<?> getMerchants() {
            ArrayList<Merchant> merchants =service.getMerchants();
            return ResponseEntity.status(200).body(merchants);
        }

        // ADD: Add merchant
        @PostMapping("/add")
        public ResponseEntity<?> addMerchant(@RequestBody @Valid Merchant merchant, Errors errors) {

            if (errors.hasErrors()) {
                return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
            }

            if (!service.addMerchant(merchant)) {
                return ResponseEntity.status(400).body(new ApiResponse("Merchant ID already exists"));
            }

            return ResponseEntity.status(200).body(new ApiResponse("Merchant added successfully"));
        }

        // UPDATE: Modify merchant
        @PutMapping("/update/{id}")
        public ResponseEntity<?> updateMerchant(@PathVariable String id, @RequestBody @Valid Merchant merchant, Errors errors) {

            if (errors.hasErrors()) {
                return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
            }

            if (!service.updateMerchant(id, merchant)) {
                return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
            }

            return ResponseEntity.status(200).body(new ApiResponse("Merchant updated successfully"));
        }

        // DELETE: Remove merchant
        @DeleteMapping("/delete/{id}")
        public ResponseEntity<?> deleteMerchant(@PathVariable String id) {

            if (!service.deleteMerchant(id)) {
                return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
            }

            return ResponseEntity.status(200).body(new ApiResponse("Merchant deleted successfully"));
        }
    }