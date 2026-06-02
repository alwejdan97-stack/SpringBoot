package com.example.demo;

public class Book {
    String Title;
    String Author;
    String ID;

    public Book(String title, String author, String ID) {
        Title = title;
        Author = author;
        this.ID = ID;
    }

    public String getTitle() {
        return Title;
    }

    public void setTitle(String title) {
        Title = title;
    }

    public String getAuthor() {
        return Author;
    }

    public void setAuthor(String author) {
        Author = author;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }
}
