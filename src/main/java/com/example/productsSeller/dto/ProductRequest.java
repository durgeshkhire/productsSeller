package com.example.productsSeller.dto;

import lombok.Data;

@Data
public class ProductRequest {
    private String title;
    private String description;
    private double price;
    private String category;
    private String city;
    private String imageUrl;
}
