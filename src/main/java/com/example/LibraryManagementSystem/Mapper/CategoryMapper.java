package com.example.LibraryManagementSystem.Mapper;

import com.example.LibraryManagementSystem.DTOs.AuthorDTOs.AuthorRequestDTO;
import com.example.LibraryManagementSystem.DTOs.AuthorDTOs.AuthorResponseDTO;
import com.example.LibraryManagementSystem.DTOs.CategoryDTO.CategoryRequestDTO;
import com.example.LibraryManagementSystem.DTOs.CategoryDTO.CategoryResponseDTO;
import com.example.LibraryManagementSystem.model.Author;
import com.example.LibraryManagementSystem.model.Category;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;
@Mapper(componentModel="spring")
public interface CategoryMapper {
    Category toEntity(CategoryRequestDTO categorydto);
    CategoryResponseDTO toResponseDTO(Category category);
    List<Category> toEntityList(List<CategoryRequestDTO> CategoryRequestDTOList);
    List<CategoryResponseDTO> toResponseDTOList(List<Category> categories);
    void fromCategoryRequestDTOToCategory(CategoryRequestDTO categoryRequestDTO, @MappingTarget Category category);


}
