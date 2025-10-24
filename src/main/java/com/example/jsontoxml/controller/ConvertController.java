package com.example.jsontoxml.controller;

import java.io.IOException;
import java.nio.file.Files;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.jsontoxml.service.ConversionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.core.io.FileSystemResource;

@RestController
@RequestMapping("/api/convert")
public class ConvertController {
    @Autowired
    private ConversionService conversionService;

    @PostMapping("/jsontoxml")
    public Object convertJSONtoXML(@RequestParam("file") MultipartFile file) throws IOException {
     
        return Files.readAllBytes(conversionService.convertJSONtoXML(file.getBytes()).toPath());
    }
    
}
