package com.gabeagust.livraria.service;

import com.gabeagust.livraria.model.Book;
import com.gabeagust.livraria.model.Library;
import com.gabeagust.livraria.utils.BookCsvLoader;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

public class LibraryService {
    private final Library library;

    public LibraryService(Library library) throws IOException {
        this.library = new Library();
    }

    public void addBook(Book book){
       library.addBook(book);
    }

    public void listBooks(){
       library.listBooks();
    }
}
