package com.gabeagust.livraria.utils;

import com.gabeagust.livraria.model.Author;
import com.gabeagust.livraria.model.Book;
import com.gabeagust.livraria.model.Customer;
import com.gabeagust.livraria.model.Loan;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.*;

public class LibraryCsvLoader {

    public LibraryData load(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path);

        Map<String, Author> authors = new HashMap<>();
        Map<String, Book> books = new LinkedHashMap<>();
        Map<String, Customer> customers = new LinkedHashMap<>();
        List<Loan> loans = new ArrayList<>();

        for (int i = 1; i < lines.size(); i++) {
            String[] columns = lines.get(i).split(",", -1);

            String title = columns[0];
            String authorName = columns[1];
            String customerName = columns[2];
            String email = columns[3];

            Author author = authors.computeIfAbsent(authorName, Author::new);
            Book book = books.computeIfAbsent(title, t -> new Book(t, author));
            Customer customer = customers.computeIfAbsent(email, e -> new Customer(customerName, e));

            LocalDate loanDate = LocalDate.parse(columns[4]);
            LocalDate returnDate = columns[5].isBlank() ? null : LocalDate.parse(columns[5]);

            Loan loan = new Loan(customer, book, loanDate, returnDate);
            if (loan.isActive()) {
                book.setAvailable(false);
            }
            loans.add(loan);
        }

        return new LibraryData(
                new ArrayList<>(books.values()),
                new ArrayList<>(customers.values()),
                loans
        );
    }
}