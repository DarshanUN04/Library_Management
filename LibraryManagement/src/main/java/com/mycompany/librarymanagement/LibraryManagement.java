/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.librarymanagement;

import java.util.Scanner;

/**
 *
 * @author darsh
 */
public class LibraryManagement {

    public static void main(String[] args) {
        Scanner read=new Scanner(System.in);
        LibraryManager obj=new LibraryManager();
        while(true){
            System.out.println("""
                           1. Add Book 
                           2. Issue Book 
                           3. Return Book 
                           4. Delete Book 
                           5. View All Books 
                           6. Exit
                           """);
        int choose,id;
        String name,author;
        System.out.println("Enter the choose");
        choose=read.nextInt();
        switch(choose){
            case 1->{
                System.out.print("Enter the book name:");
                name=read.next();
                System.out.print("Enter the author:");
                author=read.next();
                Book objBook=new Book(name,author);
                obj.addBook(objBook);
            }
            case 2->{
                System.out.print("Enter the book Id :");
                id=read.nextInt();
                obj.issueBook(id);
            }
            
            case 3->{
                System.out.print("Enter the book id:");
                id=read.nextInt();
                obj.returnBook(id);
            }
            case 4->{
                System.out.print("Enter the book id :");
                id=read.nextInt();
                obj.deleteBook(id);
            }
            
            case 5->{
                obj.listAllBooks();
            }
            case 6->{
                System.out.println("Thank you");
                System.exit(0);
            }
            default->{
                System.out.println("Enter the correct option");
            }
        }
        }
        
        
    }
}
