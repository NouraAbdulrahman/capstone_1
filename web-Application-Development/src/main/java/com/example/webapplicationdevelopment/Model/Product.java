package com.example.webapplicationdevelopment.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import javax.crypto.Mac;

@Data
@AllArgsConstructor
public class Product {

    @NotEmpty(message = "ID cannot be empty")
    private String id;

    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 4, message = "Name must be more than 3 characters")
    private String name;
    @NotNull(message = "Price cannot be null")
    @Positive(message = "Price must be positive")
    private Double price;

    @NotEmpty(message = "Category ID cannot be empty")
    private String categoryID;

    @NotNull(message = "Length cannot be null")
    @Positive(message = "Length must be positive")
    private Double length;

    @NotNull(message = "Width cannot be null")
    @Positive(message = "Width must be positive")
    private Double width;

    @NotNull(message = "Height cannot be null")
    @Positive(message = "Height must be positive")
    private Double height;
   @NotEmpty(message = "Color cannot be empty")
    private String color;
}
