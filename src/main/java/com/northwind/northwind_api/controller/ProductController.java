
package com.northwind.northwind_api.controller;

import com.northwind.northwind_api.model.Product;
import com.northwind.northwind_api.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // ----------READ----------
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {

        Product product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }

    @GetMapping("productName/{name}")
    public ResponseEntity<List<Product>> getProductsByProductName(@PathVariable String name) {
        List<Product> product = productService.getProductByName(name);

        return ResponseEntity.ok(product);
    }

    @GetMapping("/unitprice/{price}")
    public ResponseEntity<List<Product>> getProductsByPrice(@PathVariable double price) {
        List<Product> product = productService.getProductByPrice(price);

        return ResponseEntity.ok(product);
    }

    // ----------Create----------
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        Product created = productService.createProduct(product);

        return ResponseEntity.ok(created);
    }

    // ----------Update----------
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable int id,
            @RequestBody Product product) {
        Product updated = productService.updateProduct(id, product);

        return ResponseEntity.ok(updated);
    }

    // ----------Delete----------
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable int id) {
        productService.deleteProduct(id);

        return ResponseEntity.noContent().build();
    }

}

