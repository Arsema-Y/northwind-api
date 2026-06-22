package com.northwind.northwind_api.service;

import com.northwind.northwind_api.model.Product;
import com.northwind.northwind_api.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // ----------READ----------
    public List<Product> getAllProducts() {
        return productRepository.findAllWithCategory();
    }

    public Product getProductById(int id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    public List<Product> getProductByName(String name) {
        return productRepository.findByProductNameContainsIgnoreCase(name);
    }

    public List<Product> getProductByPrice(double price) {
        return productRepository.findByUnitPrice(price);
    }

    // ----------CREATE----------
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    //-----------UPDATE---------
    public Product updateProduct(int id, Product updatedProduct) {
        Product existing = getProductById(id);
        existing.setProductName(updatedProduct.getProductName());
        existing.setSupplierId(updatedProduct.getSupplierId());
        existing.setCategoryId(updatedProduct.getCategoryId());
        existing.setQuantityPerUnit(updatedProduct.getQuantityPerUnit());
        existing.setUnitPrice(updatedProduct.getUnitPrice());
        existing.setUnitsInStock(updatedProduct.getUnitsInStock());
        existing.setUnitsOnOrder(updatedProduct.getUnitsOnOrder());
        existing.setReorderLevel(updatedProduct.getReorderLevel());
        existing.setDiscontinued(updatedProduct.isDiscontinued());

        return productRepository.save(existing);

    }

//-----------DELETE---------

    public void deleteProduct(int id) {
        productRepository.deleteById(id);

    }
}
