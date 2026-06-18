package com.library;

import com.library.models.Book;
import com.library.services.Library;

public class Main {
    public static void main(String[] args) {

        Library lib = new Library("Dar es Salaam City Library");

        lib.addBook(new Book("Things Fall Apart",   "Chinua Achebe"));
        lib.addBook(new Book("Americanah",          "Chimamanda Ngozi Adichie"));
        lib.addBook(new Book("Weep Not, Child",     "Ngugi wa Thiong'o"));
        lib.addBook(new Book("The Alchemist",       "Paulo Coelho"));

        lib.listAllBooks();

        lib.checkOut("Americanah");
        lib.checkOut("Americanah");
        lib.listAllBooks();

        lib.returnBook("Americanah");
        lib.listAllBooks();
    }
}
