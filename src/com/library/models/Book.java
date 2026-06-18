package com.library.models;

public class Book {

    private String title;
    private String author;
    private boolean isCheckedOut;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isCheckedOut = false;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isCheckedOut() { return isCheckedOut; }

    public void setCheckedOut(boolean status) {
        this.isCheckedOut = status;
    }

    public String toString() {
        String status = isCheckedOut ? "[CHECKED OUT]" : "[AVAILABLE]  ";
        return status + " \"" + title + "\" by " + author;
    }
}
