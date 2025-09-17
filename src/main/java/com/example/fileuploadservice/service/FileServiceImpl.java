package com.example.fileuploadservice.service;

import com.example.fileuploadservice.dao.FileData;
import com.example.fileuploadservice.dao.FileFormat;
import com.example.fileuploadservice.exception.FileProcessingException;
import com.example.fileuploadservice.repository.FileDatabase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.UUID;

@Service
public class FileServiceImpl implements FileService {

    private static final Logger logger = LoggerFactory.getLogger(FileServiceImpl.class);
    private final FileDatabase fileDatabase;

    public FileServiceImpl(FileDatabase fileDatabase) {
        this.fileDatabase = fileDatabase;
    }

    @Override
    public Boolean isAllowedFile(String filename) {
        return FileFormat.isAllowed(filename);
    }

    @Override
    public String processFile(MultipartFile file) {
        if(file == null || file.isEmpty()){
            logger.error("No file uploaded");
            throw new FileProcessingException("No file uploaded", 400);
        }

        String fileName = file.getOriginalFilename();

        if (!isAllowedFile(fileName)) {
            logger.error("File type not allowed: {}", fileName);
            throw new FileProcessingException("Only .txt and .csv files are allowed", 400);
        }

        logger.info("Processing file: {}", fileName);

        int lineCount = 0;
        int wordCount = 0;
        FileFormat fileFormat = FileFormat.getFormat(fileName);

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            String line;
            boolean isEmptyFile = true;
            while ((line = reader.readLine()) != null) {
                isEmptyFile = false;
                lineCount++;
                wordCount += countWords(line,fileFormat);
            }
            if(isEmptyFile && file.getSize() >0 ) {
                lineCount=1;
                String content = new String(file.getBytes()).trim();
                wordCount = countWords(content,fileFormat);
            }
        } catch (Exception e) {
            logger.error("Error processing file {} : {}", fileName, e.getMessage());
            throw new FileProcessingException("Failed to process the file", 500);
        }
        String fileId = UUID.randomUUID().toString();
        FileData data = new FileData(fileId,fileName, lineCount, wordCount);
        fileDatabase.saveData(data);
        logger.info("File processed successfully: {}", fileName);
        return fileId;
    }

    private int countWords(String line, FileFormat fileFormat) {
        line =line.trim();
        if(line.isEmpty()){
            return 0;
        }
        return switch (fileFormat) {
            case TXT -> line.split("\\s+").length;
            case CSV -> line.split(",").length;
        };
    }
}
