package com.example.LibraryManagementSystem.Controller;

import com.example.LibraryManagementSystem.DTOs.CategoryDTO.CategoryRequestDTO;
import com.example.LibraryManagementSystem.DTOs.CategoryDTO.CategoryResponseDTO;
import com.example.LibraryManagementSystem.Service.CategoryService;
import com.example.LibraryManagementSystem.model.Category;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "Category Operations")
@RequestMapping("api/categories")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @PostMapping("/createCategory")
    public ResponseEntity<CategoryResponseDTO> createCategory(@RequestBody CategoryRequestDTO categorydto) {
        return new ResponseEntity<>(categoryService.createCategory(categorydto), HttpStatus.CREATED);
    }

    @GetMapping("/getAllCategories")
    public ResponseEntity<List<CategoryResponseDTO>> getAllCategories() {
        return new ResponseEntity<>(categoryService.getAllCategories(), HttpStatus.OK);
    }

    @GetMapping("/getCategoryById/{id}")
    public ResponseEntity<CategoryResponseDTO> getCategoryById(@PathVariable  int id) {
        return new ResponseEntity<>(categoryService.getCategoryById(id), HttpStatus.OK);
    }

    @PutMapping("/updateCategory/{id}")
    public ResponseEntity<CategoryResponseDTO> updateCategory(@PathVariable int id,
                                                   @RequestBody CategoryRequestDTO categorydto) {
        return new ResponseEntity<>(categoryService.updateCategory(id, categorydto), HttpStatus.OK);
    }

    @DeleteMapping("/deleteCategory/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable int id) {
        categoryService.deleteCategory(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
