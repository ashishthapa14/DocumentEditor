package com.repo;

//placeholder DBStorage implementation
public class SaveToDB implements DocRepo {

    @Override
    public void saveDocument(String document) {
       System.out.println("Successfully saved to db");
    }

}