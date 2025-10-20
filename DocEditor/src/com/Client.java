package com;

//client usage example

import com.controller.DocumentEditor;
import com.repo.DocRepo;
import com.repo.SaveToFile;
import com.service.Document;

public class Client {
    public static void main(String[] args) throws Exception {
        Document document = new Document();
        DocRepo docRepo = new SaveToFile();

        DocumentEditor editor = new DocumentEditor(document, docRepo);
        
        //stimulate a client using the editor with common text formatting features
        editor.addText("hello world");
        editor.addNewLine();
        editor.addText("This is a real-world document editor example");
        editor.addNewLine();
        editor.addTabSpace();
        editor.addText("Indented text after a tab space");

        editor.addImage("picture.jpg");
        //Render and display the final document
        System.out.println(editor.renderDocument());

        //save to file
        docRepo.saveDocument(editor.renderDocument());
    }
}
