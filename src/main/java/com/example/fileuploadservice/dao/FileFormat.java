package com.example.fileuploadservice.dao;

public enum FileFormat {
    TXT(".txt"),
    CSV(".csv");
    private final String ext;

    FileFormat(String ext) {
        this.ext = ext;
    }
    public String getExt() {
        return ext;
    }
    public static boolean isAllowed(String fileName) {
        return getFormat(fileName) != null;
    }

    public static FileFormat getFormat (String fileName) {
        if(fileName == null ) return null;
        for (FileFormat format : FileFormat.values()){
            if (fileName.toLowerCase().endsWith(format.getExt())){
                return format;
            }
        }
        return null;
    }
}
