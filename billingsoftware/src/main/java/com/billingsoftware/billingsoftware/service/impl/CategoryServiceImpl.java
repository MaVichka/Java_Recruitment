package com.billingsoftware.billingsoftware.service.impl;

import com.billingsoftware.billingsoftware.repository.CategoryRepository;
import com.billingsoftware.billingsoftware.entity.CategoryEntity;
import com.billingsoftware.billingsoftware.io.CategoryRequest;
import com.billingsoftware.billingsoftware.io.CategoryResponse;
import com.billingsoftware.billingsoftware.service.CategoryService;
import com.billingsoftware.billingsoftware.service.FileUploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final FileUploadService fileUploadService;
    @Override
// Add and  Process and save to Database
    public CategoryResponse add(CategoryRequest request, MultipartFile file) throws IOException {
        String imgUrl = fileUploadService.uploadfile(file);
        CategoryEntity newCategory = convertToEntity(request);
        newCategory.setImageUrl(imgUrl);
        newCategory= categoryRepository.save(newCategory);
        return covertToResponse(newCategory);
    }
//Read Database
    @Override
    public List<CategoryResponse> read() {
        return categoryRepository.findAll()
                .stream()
                .map(categoryEntity -> covertToResponse(categoryEntity))
                .collect(Collectors.toList());
    }
//Delete
    @Override
    public void delete(String categoryId) {
        CategoryEntity exisCategory = categoryRepository.findByCategoryId(categoryId)
                .orElseThrow(()-> new RuntimeException("Category Not Found:"+categoryId));
        fileUploadService.deleteFile(exisCategory.getImageUrl());
        categoryRepository.delete(exisCategory);

    }

    //    convert from database to frontend
    private CategoryResponse covertToResponse(CategoryEntity newCategory) {
        return CategoryResponse.builder()
                .categoryId(newCategory.getCategoryId())
                .name(newCategory.getName())
                .description(newCategory.getDescription())
                .bgColor(newCategory.getBgColor())
                .imageUrl(newCategory.getImageUrl())
                .createdAt(newCategory.getCreatedAt())
                .updatedAt(newCategory.getUpdatedAt())
                .build();
    }
//    Convert entity to database
    private CategoryEntity convertToEntity(CategoryRequest request) {
        return CategoryEntity.builder()
                .categoryId(UUID.randomUUID().toString())
                .name(request.getName())
                .description(request.getDescription())
                .bgColor(request.getBgColor())
                .build();
    }
}
