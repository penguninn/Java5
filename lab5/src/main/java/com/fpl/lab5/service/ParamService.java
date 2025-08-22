package com.fpl.lab5.service;

import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ParamService {

    @Autowired
    HttpServletRequest request;

    public String getString(String name, String defaultValue) {
        String value = request.getParameter(name);
        return value != null ? value : defaultValue;
    }

    public int getInt(String name, int defaultValue) {
        String value = request.getParameter(name);
        if (value == null)
            return defaultValue;
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    public double getDouble(String name, double defaultValue) {
        String value = request.getParameter(name);
        if (value == null)
            return defaultValue;
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    public boolean getBoolean(String name, boolean defaultValue) {
        String value = request.getParameter(name);
        if (value == null)
            return defaultValue;
        return Boolean.parseBoolean(value);
    }

    public Date getDate(String name, String pattern) throws ParseException {
        String value = request.getParameter(name);
        if (value == null)
            return null;
        SimpleDateFormat sdf = new SimpleDateFormat(pattern);
        try {
            return sdf.parse(value);
        } catch (NumberFormatException e) {
            throw new RuntimeException("Invalid date format", e);
        }
    }

    public File save(MultipartFile file, String path) {
        if (file == null || file.isEmpty()) {
            return null;
        }
        String dirPath = request.getServletContext().getRealPath(path);
        File dir = new File(dirPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        String originalFilenme = file.getOriginalFilename();
        String filename = UUID.randomUUID().toString() + "_" + originalFilenme;
        File savedFile = new File(dir, filename);
        try {
            file.transferTo(savedFile);
            return savedFile;
        } catch (Exception e) {
            throw new RuntimeException("Failed to save file", e);
        }

    }

}
