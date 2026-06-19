package com.web.project.Service;

import com.web.project.Model.Category;
import com.web.project.dto.CategoryDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface CategoryService {


    Optional<Category> getCategoryById(Long id);

    List<Category> getAllCatergories();

    CategoryDTO createCategory(CategoryDTO categoryDTO);

    Category updateCategory(Long id, Category category);

    void deleteCategory(Long id);
}
