package com.gabeagust.livraria.model;

import com.gabeagust.livraria.utils.BookCsvLoader;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;


public class Library {
    private List<Book> books = new ArrayList<>();
    private List<Author> authors = new ArrayList<>();
    private final BookCsvLoader bookCsvLoader = new BookCsvLoader();

    public Library() throws IOException {
        books =  bookCsvLoader.load(Path.of("livros.csv"));
    }

    public void addBook(Book book){
        books.add(book);
    }

    public void listBooks(){
        for (Book book : books){
            System.out.println(book);
        }
    }

    public List<Book> searchBook(String term) {
        String searchTerm = term.trim().toLowerCase();
        List<Book> result = new ArrayList<>();

        for (Book book : books) {
            Author author = book.getAuthor();

            boolean matchesId = String.valueOf(book.getId()).equals(searchTerm);
            boolean matchesTitle = book.getTitle().toLowerCase().contains(searchTerm);
            boolean matchesAuthor = author.getName().toLowerCase().contains(searchTerm);

            if (matchesId || matchesTitle || matchesAuthor) {
                result.add(book);
            }
        }
        return result;
    }
}
