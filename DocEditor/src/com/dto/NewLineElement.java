package com.dto;

//New line element represent a line break in the document
public class NewLineElement implements DocumentElement{
    @Override
    public String render(){
        return "\n";
    }
}