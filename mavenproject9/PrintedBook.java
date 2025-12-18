/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject9;

/**
 *
 * @author User
 */
public class PrintedBook extends Book implements Borrowable {

    private int pages;
    private double weight;
    private boolean available = true;

    public PrintedBook(String title, String author, String isbn, int pages, double weight) {
        super(title, author, isbn);
        this.pages = pages;
        this.weight = weight;
    }

    // Override display()
    @Override
    public void display() {
        System.out.println(getInfo() + " | Pages: " + pages + ", Weight: " + weight + " kg"
                + " | Shelf Location: Rak-A3");
    }

    @Override
    public void borrow() {
        if (available) {
            available = false;
            System.out.println(getTitle() + " berhasil dipinjam (fisik).");
        } else {
            System.out.println("Maaf, " + getTitle() + " sedang dipinjam.");
        }
    }

    @Override
    public void returnBook() {
        available = true;
        System.out.println(getTitle() + " telah dikembalikan (fisik).");
    }

    @Override
    public boolean isAvailable() {
        return available;
    }
}
