package com.controller;

import com.dto.ImageElement;
import com.dto.NewLineElement;
import com.dto.TabSpaceElement;
import com.dto.TextElement;
import com.repo.DocRepo;
import com.service.Document;

//DocumentEditor class managing client interactions
public class DocumentEditor {

    private Document document;
    private DocRepo docRepo;
    private String renderedDocument = "";

    public DocumentEditor(Document document, DocRepo docRepo){
        this.docRepo = docRepo;
        this.document = document;
    }

    public void addText(String text){
        document.addDocument(new TextElement(text));
    }

    public void addImage(String imagePath){
        document.addDocument(new ImageElement(imagePath));
    }

    //Adds a new line to the document.
    public void addNewLine(){
        document.addDocument(new NewLineElement());
    }

    //Adds a tab space to the document.
    public void addTabSpace(){
        document.addDocument(new TabSpaceElement());
    }

    public String renderDocument(){
        if(renderedDocument.isEmpty()) renderedDocument = document.render();
        return renderedDocument;
    }


    public void saveDocument(){
        docRepo.saveDocument(renderedDocument);
    }


}