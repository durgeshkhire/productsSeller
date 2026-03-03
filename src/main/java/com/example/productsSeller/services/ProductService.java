package com.example.productsSeller.services;


import com.example.productsSeller.dto.ProductRequest;
import com.example.productsSeller.entity.Products;
import com.example.productsSeller.entity.User;
import com.example.productsSeller.repository.ProductRepository;
import com.example.productsSeller.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final UserRepo userRepo;

    public Products addProduct(ProductRequest productRequest){
        String email = (String) SecurityContextHolder.getContext()
                .getAuthentication()
                .getPrincipal();

        User user = userRepo.findByEmail(email).orElseThrow();

        Products products = Products.builder()
                .title(productRequest.getTitle())
                .description(productRequest.getDescription())
                .price(productRequest.getPrice())
                .category(productRequest.getCategory())
                .city(productRequest.getCity())
                .imageUrl(productRequest.getImageUrl())
                .status("Available")
                .user(user)
                .build();

        return productRepository.save(products);
    }

    public List<Products> getAllProducts(){
        return productRepository.findAll();
    }

    public List<Products> getByCities(String city){
        return productRepository.findByCity(city);
    }

    public Products getById(Long id){
        return productRepository.findById(id).orElseThrow();
    }

    public List<Products> getBycity(String city){
        return productRepository.findByCity(city);
    }

    public void delete(Long id){
        productRepository.deleteById(id);
    }
}
