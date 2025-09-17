package com.example.fileuploadservice.exception;

public class FileProcessingException extends RuntimeException {
    private final int status;

    public FileProcessingException(String message, int status){
        super(message);
        this.status = status;
    }

    public int getStatus(){
        return status;
    }
}
