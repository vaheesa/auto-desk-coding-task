package com.example.fileuploadservice.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileService {

    Boolean isAllowedFile (String filename);
    String processFile(MultipartFile file);
}
