package com.example.jsontoxml.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.springframework.stereotype.Service;

import com.example.jsontoxml.util.ConverterFactory;
import com.example.jsontoxml.util.XMLJSONConverterI;

@Service
public class ConversionService {
    public File convertJSONtoXML(byte[] jsonBytes) throws IOException{
        File jsonFile = Files.createTempFile("json-input", ".json").toFile();
        File xmlFile = Files.createTempFile("xml-output",".xml").toFile();

        
            Files.write(jsonFile.toPath(), jsonBytes);
            XMLJSONConverterI converter = ConverterFactory.createXMLJSONConverter();
            converter.convertJSONtoXML(jsonFile, xmlFile);
            // return Files.readAllBytes(xmlFile.toPath());
            return xmlFile;
        
        
    }
}
