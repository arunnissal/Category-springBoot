package com.web.project.Controller;

import com.web.project.Model.Category;
import com.web.project.Service.CategoryService;
import com.web.project.Service.impl.CategoryServiceImpl;
import com.web.project.dto.CategoryDTO;
import com.web.project.dto.CategoryResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;
    private final CategoryServiceImpl categoryServiceImpl;


    @PostMapping()
    public ResponseEntity<CategoryDTO> createProduct(@Valid @RequestBody CategoryDTO categoryDTO){
        CategoryDTO savedCategory=categoryService.createCategory(categoryDTO);
        return new ResponseEntity<>(savedCategory, HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<CategoryResponse>> getAllCategory(){
        @
    }
    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id){
        return categoryService.getCategoryById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @PutMapping("/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable Long id ,@RequestBody Category category){
        return ResponseEntity.ok(categoryService.updateCategory(id,category));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCatogory(@PathVariable Long id){
        categoryService.deleteCategory(id);
        return ResponseEntity.ok("Category deleted successfully");
    }
}
