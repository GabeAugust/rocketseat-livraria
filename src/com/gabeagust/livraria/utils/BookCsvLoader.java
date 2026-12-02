package com.gabeagust.livraria.utils;

import com.gabeagust.livraria.model.Author;
import com.gabeagust.livraria.model.Book;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class BookCsvLoader {

        public List<Book> load(Path path) throws IOException {
            List<String> lines = Files.readAllLines(path);
            List<Book> books = new ArrayList<>();

            for (int i = 1; i < lines.size(); i++) {
                String[] columns = lines.get(i).split(",");

                Author author = new Author(columns[1]);
                Book book = new Book(columns[0], author);
                books.add(book);
            }
            return books;
        }

}
