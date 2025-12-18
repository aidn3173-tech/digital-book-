/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject9;

/**
 *
 * @author User
 */
public class Main {
    public static void main(String[] args) {
        Book b1 = new DigitalBook("Java OOP", "John Doe", "12345", 5.2, "PDF");
        Book b2 = new PrintedBook("Web Programming", "Alice Smith", "67890", 250, 0.8);

        System.out.println("=== POLYMORPHISM DISPLAY ===");
        b1.display();
        b2.display();

        System.out.println("\n=== BORROW SYSTEM ===");
        Borrowable book1 = (Borrowable) b1;
        book1.borrow();
        book1.borrow();
        book1.returnBook();
        System.out.println("Available? " + book1.isAvailable());

        System.out.println("\n");
        Borrowable book2 = (Borrowable) b2;
        book2.borrow();
        book2.returnBook();
    }
}

