package com.billingsoftware.billingsoftware.service;

import com.billingsoftware.billingsoftware.io.CategoryRequest;
import com.billingsoftware.billingsoftware.io.CategoryResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface CategoryService {
    CategoryResponse add(CategoryRequest request, MultipartFile file) throws IOException;
    //read for show
    List<CategoryResponse> read();
//    Delete category
    void delete(String categoryId);
}
