package com.gabeagust.livraria.service;

import com.gabeagust.livraria.model.Book;
import com.gabeagust.livraria.model.Library;

import java.io.IOException;
import java.util.List;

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

    public List<Book> searchBook(String term){
        return library.searchBook(term);
    }
}
