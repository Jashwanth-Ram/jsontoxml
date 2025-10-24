package com.example.jsontoxml.util;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

public class XMLJSONConverterIImpl implements XMLJSONConverterI {
    ObjectMapper jsonMapper = new ObjectMapper();
    XmlMapper xmlMapper = new XmlMapper();
    
    public void convertJSONtoXML(File json, File xml) throws IOException{
        if(json == null || xml == null){
            throw new IllegalArgumentException("json or xml file is null");
        }
        
        JsonNode rootNode = jsonMapper.readTree(json);
        //checks rootNode is an array coz xml can't have multiple root nodes.
        //so wrap it under a top node called "root".
        if(rootNode.isArray()){
            ObjectNode wrapper = jsonMapper.createObjectNode();
            wrapper.set("root", rootNode);
            xmlMapper.writerWithDefaultPrettyPrinter().writeValue(xml, wrapper);
        }
        else{
            xmlMapper.writerWithDefaultPrettyPrinter().withRootName("root").writeValue(xml, rootNode);

        }
    }
}
