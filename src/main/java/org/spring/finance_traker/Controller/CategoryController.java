package org.spring.finance_traker.Controller;

import jakarta.validation.Valid;
import org.spring.finance_traker.Model.Category;
import org.spring.finance_traker.Repository.CategoryRepo;
import org.spring.finance_traker.Services.CategoryServices;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    private final CategoryServices categoryServices;
    private final CategoryRepo categoryRepo;

    public CategoryController(CategoryServices categoryServices, CategoryRepo categoryRepo) {
        this.categoryServices = categoryServices;
        this.categoryRepo = categoryRepo;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<List<Category>> getAllCategory(){
        return ResponseEntity.ok(categoryServices.getAllCategory());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<?> getCategoryById(@PathVariable String id){
        Category category = categoryServices.getCategoryById(id);
        if(category==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(category);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> addCategory(@Valid @RequestBody Category category) {
        if(!categoryRepo.existsByName(category.getName())){
            return ResponseEntity.ok(categoryServices.addCategory(category));

        }
        return ResponseEntity.badRequest().build();

    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteCategory(@PathVariable String id){
        Category category = categoryServices.getCategoryById(id);
        if(category==null){
            return ResponseEntity.notFound().build();
        }
        categoryServices.deleteCategory(id);
        return ResponseEntity.ok("Category deleted successfully!");
    }

}
