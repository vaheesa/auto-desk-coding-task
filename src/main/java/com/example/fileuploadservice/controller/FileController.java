package com.example.fileuploadservice.controller;


import com.example.fileuploadservice.dao.FileData;
import com.example.fileuploadservice.repository.FileDatabase;
import com.example.fileuploadservice.service.FileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/files")
public class FileController {

    private final FileService fileService;
    private final FileDatabase fileDatabase;


    public FileController(FileService fileService, FileDatabase fileDatabase) {
        this.fileService = fileService;
        this.fileDatabase = fileDatabase;
    }

    @PostMapping("/upload")
    public ResponseEntity<Map<String,String>> uploadFile(@RequestParam("file")MultipartFile file){
        String fileId = fileService.processFile(file);
        Map<String,String> response = new HashMap<>();
        response.put("fileId",fileId);
        response.put("message","File uploaded and processed successfully.");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/all")
    public Collection<FileData> getAllFiles(){
        return fileDatabase.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<FileData> getFilesById(@PathVariable String id){
        FileData data = fileDatabase.getDataById(id);
        if (data == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(data);
    }
}
