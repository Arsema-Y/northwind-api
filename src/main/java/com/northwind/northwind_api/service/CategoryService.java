package com.northwind.northwind_api.service;

import com.northwind.northwind_api.model.Category;
import com.northwind.northwind_api.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;


    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

//-----------READ ------------
    public List<Category> getAllCategories(){
        return categoryRepository.findAll();
    }

    public Category getCategoryById(int id){
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
    }

    public List<Category> getCategoryByName(String name){
        return categoryRepository.findByCategoryNameContainsIgnoreCase(name);
    }

    public List<Category> getCategoryByDescription(String description){
        return categoryRepository.findByDescriptionContainsIgnoreCase(description);
    }

//-----------CREATE ------------
    public Category createCategory(Category category) {
        return categoryRepository.save(category);
    }

//-----------UPDATE ------------
    public Category updateCategory(int id, Category updatedCategory) {
        Category existing = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
        existing.setCategoryName(updatedCategory.getCategoryName());
        existing.setDescription(updatedCategory.getDescription());

        return categoryRepository.save(existing);

    }

//-----------DELETE ------------
    public void deleteCategory(int id) {
        categoryRepository.deleteById(id);

    }

}
