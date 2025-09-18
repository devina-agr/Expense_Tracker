package org.spring.finance_traker.Services;

import org.spring.finance_traker.Model.Category;
import org.spring.finance_traker.Repository.CategoryRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServices {
    private final CategoryRepo categoryRepo;

    public CategoryServices(CategoryRepo categoryRepo) {
        this.categoryRepo = categoryRepo;
    }

    public List<Category> getAllCategory() {
        return categoryRepo.findAll();
    }

    public Category getCategoryById(String id) {
        return categoryRepo.findById(id).orElse(null);
    }

    public void deleteCategory(String id) {
        categoryRepo.deleteById(id);
    }

    public Category addCategory(Category category) {
        return categoryRepo.save(category);
    }
}
