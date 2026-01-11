/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.librarymanagement;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author darsh
 */
public class LibraryManager {
    List<Book> array= new ArrayList<>();
    int bookCounter;
     
    void addBook(Book book){
        book.setBookId(++bookCounter);
        array.add(book);
    }
    
    void listAllBooks(){
        if(array.isEmpty()){
            System.out.println("book is not found");
        }
        else{
            System.out.println("======================================================");
            System.out.println("            Library");
            System.out.println("======================================================");

            for(Book arr:array){
                System.out.println(arr);
                System.out.println("------------------------------------------------------------------------------------------------");
            }
        }
    }
    
    void issueBook(int bookId){
        boolean status=true;
        if(array.isEmpty()){
            System.out.println("Book is not fount");
        }
        else{
            for(Book arr:array){
                if(bookId==arr.bookId){
                    if(arr.isAvailable){
                        arr.setStatus(false);
                        System.out.println("Book is issued sucessfully");
                        status=false;
                        break;
                    }
                }
            }
        }
        if(status){
            System.out.println("book is not issued");
        }
    }
    
    
    
    void returnBook(int bookId){
                boolean status=true;

        if(array.isEmpty()){
            System.out.println("Book is not found");
        }
        else{
             for(Book arr:array){
                 if(!arr.isAvailable) {
                    arr.setStatus(Boolean.TRUE);
                     System.out.println("Return successfully");
                     status=false;
                 } 
                  }
        }
        if(status){
            System.out.println("book is not Found");
        }
    }
    
    void deleteBook(int bookId){
                 boolean status=true;

         if(array.isEmpty()){
             System.out.println("Book is not found");
         }
         else{
             for(Book arr:array){
                 Book temp=arr;
                 if(bookId==arr.bookId){
                     array.remove(temp);
                     System.out.println("Book removed!");
                     status=false;
                     break;
                 }
             }
         }
         if(status){
             System.out.println("book is not available");
         }
    }
}
