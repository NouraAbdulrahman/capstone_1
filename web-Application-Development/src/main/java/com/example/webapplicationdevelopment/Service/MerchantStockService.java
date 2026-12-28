package com.example.webapplicationdevelopment.Service;

import com.example.webapplicationdevelopment.Model.MerchantStock;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class MerchantStockService {

        private final ProductService productService;
        private final MerchantService merchantService;

        private final ArrayList<MerchantStock> stocks = new ArrayList<>();

        // GET: Return all stock records
        public ArrayList<MerchantStock> getStocks() {
            return stocks;
        }

        // ADD: Create a stock record
        public String addStock(MerchantStock stock) {

            for (MerchantStock s : stocks) {

                if (s.getId().equals(stock.getId())) {
                    return "Stock ID already exists";
                }

                if (s.getProductId().equals(stock.getProductId()) && s.getMerchantId().equals(stock.getMerchantId())) {

                    return "Stock record already exists for this product and merchant";
                }
            }

            boolean productExists = false;

            for (var p : productService.getProducts()) {
                if (p.getId().equals(stock.getProductId())) {
                    productExists = true;
                    break;
                }
            }

            if (!productExists) {
                return "Product not found";
            }

            boolean merchantExists = false;

            for (var m : merchantService.getMerchants()) {
                if (m.getId().equals(stock.getMerchantId())) {
                    merchantExists = true;
                    break;
                }
            }

            if (!merchantExists) {
                return "Merchant not found";
            }

            // Initial stock must be greater than 10
            if (stock.getStock() == null || stock.getStock() <= 10) {
                return "Initial stock must be more than 10";
            }

            stocks.add(stock);
            return "Stock added successfully";
        }

        // UPDATE: Modify stock record
        public String updateStock(String id, MerchantStock stock) {

            for (MerchantStock s : stocks) {

                if (s.getId().equals(id)) {

                    boolean productExists = false;
                    boolean merchantExists = false;

                    for (var p : productService.getProducts()) {
                        if (p.getId().equals(stock.getProductId())) {
                            productExists = true;
                            break;
                        }
                    }

                    for (var m : merchantService.getMerchants()) {
                        if (m.getId().equals(stock.getMerchantId())) {
                            merchantExists = true;
                            break;
                        }
                    }

                    if (!productExists) {
                        return "Product not found";
                    }

                    if (!merchantExists) {
                        return "Merchant not found";
                    }

                    if (stock.getStock() == null || stock.getStock() < 0) {
                        return "Stock cannot be negative";
                    }


                    for (MerchantStock other : stocks) {
                        if (!other.getId().equals(id) && other.getProductId().equals(stock.getProductId()) && other.getMerchantId().equals(stock.getMerchantId())) {

                            return "Stock record already exists for this product and merchant";
                        }
                    }

                    s.setProductId(stock.getProductId());
                    s.setMerchantId(stock.getMerchantId());
                    s.setStock(stock.getStock());

                    return "Stock updated successfully";
                }
            }

            return "Stock not found";
        }

        // DELETE: Remove stock record
        public boolean deleteStock(String id) {

            for (MerchantStock s : stocks) {

                if (s.getId().equals(id)) {
                    stocks.remove(s);
                    return true;
                }
            }

            return false;
        }

        // ================= REQUIREMENT 11 =================


        public String addMoreStock(String productId, String merchantId, int amount) {


            if (amount <= 0) {
                return "Amount must be positive";
            }

            boolean productExists = false;

            for (var p : productService.getProducts()) {
                if (p.getId().equals(productId)) {
                    productExists = true;
                    break;
                }
            }

            if (!productExists) {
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

            for (MerchantStock s : stocks) {

                if (s.getProductId().equals(productId) && s.getMerchantId().equals(merchantId)) {

                    if (s.getStock() > Integer.MAX_VALUE - amount) {
                        return "Stock amount is too large";
                    }
                    s.setStock(s.getStock() + amount);

                    return "Stock increased successfully";
                }
            }

            return "Merchant stock not found";
        }
    }