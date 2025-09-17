package com.example.fileuploadservice.repository;

import com.example.fileuploadservice.dao.FileData;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class FileDatabase {

    private final Map<String,FileData> database = new HashMap();

    public void saveData(FileData data){
        database.put(data.getId(),data);
    }

    public FileData getDataById(String id){
        return database.get(id);
    }
    public Collection<FileData> findAll() {
        return database.values();
    }
}
