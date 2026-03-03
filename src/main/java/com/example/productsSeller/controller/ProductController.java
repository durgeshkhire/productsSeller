package com.example.productsSeller.controller;

import com.example.productsSeller.dto.ProductRequest;
import com.example.productsSeller.entity.Products;
import com.example.productsSeller.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public Products add(@RequestBody ProductRequest request){
        return productService.addProduct(request);
    }

    @GetMapping
    public List<Products> getAllProducts(){
        return productService.getAllProducts();
    }

    @GetMapping("/city/{city}")
    public List<Products> getByCity(@PathVariable String city){
        return productService.getByCities(city);
    }

    @GetMapping("/{id}")
    public Products getById(@PathVariable Long id){
        return productService.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        productService.delete(id);
    }
}
