package com.repo;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
//FileStorage implementation of Persistence
public class SaveToFile implements DocRepo{

    @Override
    public void saveDocument(String document) {
        try(BufferedWriter outFile = new BufferedWriter(new FileWriter("document.txt"))){
            outFile.write(document);
            System.out.println("Document saved to document.txt");
        }
        catch(IOException e){
            System.out.println("Error: unable to open file or writing");
            e.printStackTrace();
        }
    }

}