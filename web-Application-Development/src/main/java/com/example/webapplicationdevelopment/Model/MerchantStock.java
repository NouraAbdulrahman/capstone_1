package com.example.webapplicationdevelopment.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MerchantStock {

    @NotEmpty(message = "ID cannot be empty")
    private String id;

    @NotEmpty(message = "Product ID cannot be empty")
    private String productId;

    @NotEmpty(message = "Merchant ID cannot be empty")
    private String merchantId;
//راجعي
    @NotNull(message = "Stock cannot be null")
    @PositiveOrZero(message = "Stock cannot be negative")
    private Integer stock;
}


