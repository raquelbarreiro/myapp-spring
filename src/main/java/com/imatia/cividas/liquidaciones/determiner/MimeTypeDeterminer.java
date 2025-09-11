package com.imatia.cividas.liquidaciones.determiner;

import java.util.HashMap;
import java.util.Map;

public class MimeTypeDeterminer {

    private static final Map<String, String> mimeTypeMap;

    static {
        mimeTypeMap = new HashMap<>();
        mimeTypeMap.put("txt", "text/plain");
        mimeTypeMap.put("pdf", "application/pdf");
        mimeTypeMap.put("png", "image/png");
        mimeTypeMap.put("jpg", "image/jpeg");
        mimeTypeMap.put("jpeg", "image/jpeg");
        mimeTypeMap.put("zip", "application/zip");
    }

    public static String determineMimeType(String fileName) {
        int lastDotIndex = fileName.lastIndexOf('.');
        if (lastDotIndex > 0 && lastDotIndex < fileName.length() - 1) {
            String extension = fileName.substring(lastDotIndex + 1).toLowerCase();
            return mimeTypeMap.getOrDefault(extension, "application/octet-stream");
        }
        return "application/octet-stream";
    }

    public static String determineMimeTypeByExtension(String extension) {
        return mimeTypeMap.getOrDefault(extension, "application/octet-stream");
    }

    public static String determineExtensionByMimeType(String mimeType) {
        for (Map.Entry<String, String> entry : mimeTypeMap.entrySet()) {
            if (entry.getValue().equals(mimeType)) {
                return entry.getKey();
            }
        }
        return null;
    }

    public static String getExtension(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        if (input.contains("/")) {
            String[] parts = input.split("/");
            return parts[parts.length - 1];
        } else {
            return input;
        }
    }

}

