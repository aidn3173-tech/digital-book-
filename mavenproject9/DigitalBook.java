/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject9;

/**
 *
 * @author User
 */
public class DigitalBook extends Book implements Borrowable {

    private double fileSize;
    private String format;
    private boolean available = true;

    public DigitalBook(String title, String author, String isbn, double fileSize, String format) {
        super(title, author, isbn);
        this.fileSize = fileSize;
        this.format = format;
    }

    // Override display()
    @Override
    public void display() {
        System.out.println(getInfo() + " | File Size: " + fileSize + "MB, Format: " + format
                + " | Download link: www.download.com/" + getTitle().replace(" ", "_"));
    }

    @Override
    public void borrow() {
        if (available) {
            available = false;
            System.out.println(getTitle() + " berhasil dipinjam (digital).");
        } else {
            System.out.println("Maaf, " + getTitle() + " sedang tidak tersedia.");
        }
    }

    @Override
    public void returnBook() {
        available = true;
        System.out.println(getTitle() + " telah dikembalikan (digital).");
    }

    @Override
    public boolean isAvailable() {
        return available;
    }
}

