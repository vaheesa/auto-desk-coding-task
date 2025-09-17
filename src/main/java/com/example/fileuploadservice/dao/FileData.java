package com.example.fileuploadservice.dao;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FileData {
    private String id;
    private String fileName;
    private int lineCount;
    private int wordCount;

}
