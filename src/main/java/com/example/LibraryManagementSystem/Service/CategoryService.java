package com.example.LibraryManagementSystem.Service;

import com.example.LibraryManagementSystem.DTOs.CategoryDTO.CategoryRequestDTO;
import com.example.LibraryManagementSystem.DTOs.CategoryDTO.CategoryResponseDTO;
import com.example.LibraryManagementSystem.GlobalExceptionHandler.CategoryNotFoundException;
import com.example.LibraryManagementSystem.Mapper.CategoryMapper;
import com.example.LibraryManagementSystem.model.Category;
import com.example.LibraryManagementSystem.Repository.CategoryRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.LibraryManagementSystem.Mapper.AuthorMapper;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryMapper mapper;

    @Autowired
    private CategoryRepo categoryRepo;

    public CategoryResponseDTO createCategory(CategoryRequestDTO categorydto) {
        Category category = mapper.toEntity(categorydto);
        categoryRepo.save(category);
        return mapper.toResponseDTO(category);
    }

    public List<CategoryResponseDTO> getAllCategories() {
         List<Category> categories = categoryRepo.findAll();
         return mapper.toResponseDTOList(categories);
    }

    public CategoryResponseDTO getCategoryById(int id) {
      Category category = categoryRepo.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException("Category not found with id: " + id));
       return mapper.toResponseDTO(category);
    }

    public CategoryResponseDTO updateCategory(int id, CategoryRequestDTO categorydto) {

        Category existingCategory = categoryRepo.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException("Category not found with id: " + id));

        mapper.fromCategoryRequestDTOToCategory(categorydto, existingCategory);

       Category savedCategory = categoryRepo.save(existingCategory);
       return mapper.toResponseDTO(savedCategory);

    }

    public void deleteCategory(int id) {

        Category existingCategory = categoryRepo.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException("Category not found with id: " + id));

        categoryRepo.delete(existingCategory);
    }
}