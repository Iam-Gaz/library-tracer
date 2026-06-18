package com.library.services;

import com.library.models.Book;
import java.util.ArrayList;

public class Library {

    private String name;
    private ArrayList<Book> books;

    public Library(String name) {
        this.name = name;
        this.books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Added: " + book.getTitle());
    }

    public void checkOut(String title) {
        Book book = findBook(title);
        if (book == null) {
            System.out.println("Book not found: " + title);
        } else if (book.isCheckedOut()) {
            System.out.println("Sorry, \"" + title + "\" is already checked out.");
        } else {
            book.setCheckedOut(true);
            System.out.println("You checked out: \"" + title + "\"");
        }
    }

    public void returnBook(String title) {
        Book book = findBook(title);
        if (book == null) {
            System.out.println("We don't have that book.");
        } else if (!book.isCheckedOut()) {
            System.out.println("\"" + title + "\" was not checked out.");
        } else {
            book.setCheckedOut(false);
            System.out.println("Returned: \"" + title + "\" - thank you!");
        }
    }

    public void listAllBooks() {
        System.out.println("\n=== " + name + " ===");
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
        } else {
            for (Book b : books) {
                System.out.println("  " + b);
            }
        }
        System.out.println();
    }

    private Book findBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) return b;
        }
        return null;
    }
}
