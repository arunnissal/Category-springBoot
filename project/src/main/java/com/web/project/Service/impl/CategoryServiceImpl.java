package com.web.project.Service.impl;

import com.web.project.Model.Category;
import com.web.project.Repository.CategoryRepository;
import com.web.project.Service.CategoryService;
import com.web.project.dto.CategoryDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final ModelMapper modelMapper;
    private final CategoryRepository categoryRepository;
    public CategoryDTO createCategory(CategoryDTO categoryDTO) {
        Category category=modelMapper.map(categoryDTO,Category.class);
        Category savedCategory=categoryRepository.save(category);
        return modelMapper.map(savedCategory, categoryDTO.class);
    }

    public List<Category> getAllCatergories() {
        return categoryRepository.findAll();
    }
    public Optional<Category> getCategoryById(Long id){
        return categoryRepository.findById(id);
    }
    public Category updateCategory(Long id ,Category category){
        Category existingCategory=categoryRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Category not found"));
        existingCategory.setCategoryName(category.getCategoryName());
        return categoryRepository.save(existingCategory);
    }
    public void deleteCategory(Long id){
        categoryRepository.deleteById(id);
    }
}
