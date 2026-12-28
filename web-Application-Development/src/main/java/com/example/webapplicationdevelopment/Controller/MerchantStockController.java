package com.example.webapplicationdevelopment.Controller;

import com.example.webapplicationdevelopment.Api.ApiResponse;
import com.example.webapplicationdevelopment.Model.MerchantStock;
import com.example.webapplicationdevelopment.Service.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/merchantStock")
public class MerchantStockController {

        private final MerchantStockService service;

        // GET: Return all stock records
        @GetMapping("/get")
        public ResponseEntity<?> getStocks() {
            ArrayList<MerchantStock> stocks =service.getStocks();
            return ResponseEntity.status(200).body(stocks);
        }

        // ADD: Create stock record
        @PostMapping("/add")
        public ResponseEntity<?> addStock(@RequestBody @Valid MerchantStock stock, Errors errors) {

            if (errors.hasErrors()) {
                return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
            }

            String result = service.addStock(stock);

            if (!result.equals("Stock added successfully")) {
                return ResponseEntity.status(400).body(result);
            }

            return ResponseEntity.status(200).body(result);
        }

        // UPDATE: Modify stock record
        @PutMapping("/update/{id}")
        public ResponseEntity<?> updateStock(@PathVariable String id, @RequestBody @Valid MerchantStock stock, Errors errors) {

            if (errors.hasErrors()) {
                return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
            }

            String result = service.updateStock(id, stock);

            if (!result.equals("Stock updated successfully")) {
                return ResponseEntity.status(400).body(result);
            }

            return ResponseEntity.status(200).body(result);
        }

        // DELETE: Remove stock record
        @DeleteMapping("/delete/{id}")
        public ResponseEntity<?> deleteStock(@PathVariable String id) {

            if (!service.deleteStock(id)) {
                return ResponseEntity.status(400).body(new ApiResponse("Stock not found"));
            }

            return ResponseEntity.status(200).body(new ApiResponse("Stock deleted successfully"));
        }

        // REQUIREMENT 11: Increase merchant stock
        @PutMapping("/add-more-stock/{productId}/{merchantId}/{amount}")
        public ResponseEntity<?> addMoreStock(@PathVariable String productId, @PathVariable String merchantId, @PathVariable int amount) {

            String result = service.addMoreStock(productId, merchantId, amount);

            if (!result.equals("Stock increased successfully")) {
                return ResponseEntity.status(400).body(result);
            }

            return ResponseEntity.status(200).body(result);
        }
    }
