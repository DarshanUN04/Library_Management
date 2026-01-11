package com.mycompany.librarymanagement;

public class Book {
    int bookId;
    String title; 
    String author; 
    boolean isAvailable;
    
    
    Book(String title,String author){
        this.title=title;
        this.author=author;
        this.isAvailable=true;
    }
    
    void setBookId(int bookId){
        this.bookId=bookId;
    }
    
    @Override
    public String  toString(){
        return "Id :"+this.bookId+
                "\nTitle :"+this.title+
                "\nAuthor :"+this.author+
                "\nStatus : " + (this.isAvailable ? "Available" : "Not Available");
    }
    
    void setStatus(Boolean status){
        this.isAvailable=status;
    }
}
