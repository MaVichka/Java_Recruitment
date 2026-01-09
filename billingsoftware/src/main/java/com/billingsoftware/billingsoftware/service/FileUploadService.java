package com.billingsoftware.billingsoftware.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface FileUploadService {
    String uploadfile(MultipartFile file)throws IOException;
    boolean deleteFile(String imgUrl);
}
