package com.northwind.northwind_api.controller;

import com.northwind.northwind_api.model.Category;
import com.northwind.northwind_api.model.Product;
import com.northwind.northwind_api.service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // ----------Read----------
    @GetMapping
    public ResponseEntity<List<Category>> getAllCategories(@RequestParam(required = false) String name,
                                                           @RequestParam(required = false) String description

    ){
        List<Category> category;
        if(name != null){
            category = categoryService.getCategoryByName(name);
        }else if(description != null){
            category = categoryService.getCategoryByDescription(description);
        }else{
            category = categoryService.getAllCategories();
        }

        return ResponseEntity.ok(category);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryId(@PathVariable int id){
        Category category = categoryService.getCategoryById(id);
        return ResponseEntity.ok(category);
    }

    // ----------Create----------
    @PostMapping
    public ResponseEntity<Category> createCategory(@RequestBody Category category) {
        Category created = categoryService.createCategory(category);

        return ResponseEntity.ok(created);
    }
    // ----------Update----------
    @PutMapping("/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable int id,
                                                   @RequestBody Category category) {

        Category updated = categoryService.updateCategory(id, category);
        return ResponseEntity.ok(updated);
    }

    // ----------Delete----------
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable int id) {
        categoryService.deleteCategory(id);

        return ResponseEntity.noContent().build();
    }
    
}
