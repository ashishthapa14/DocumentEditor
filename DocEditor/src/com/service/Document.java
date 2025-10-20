package com.service;

import java.util.List;

import com.dto.DocumentElement;
import java.util.ArrayList;

//Document class responsible for holding a collection of elements
public class Document {

    private List<DocumentElement> documentElements = new ArrayList<>();

    public void addDocument(DocumentElement element){
        documentElements.add(element);
    }

    public String render(){
        String result = "";
        for(var element: documentElements){
            result += element.render();
        }
        return result;
    }
}