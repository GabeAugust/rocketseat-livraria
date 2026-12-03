package com.gabeagust.livraria.model;

import com.gabeagust.livraria.model.Book;
import com.gabeagust.livraria.model.Customer;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import static com.gabeagust.livraria.model.Book.DATE_FORMAT;

public class Loan {
    private static int nextId = 1;

    private final int id = nextId++;
    private final Customer customer;
    private final Book book;
    private LocalDate loanDate = LocalDate.now();
    private LocalDate returnDate; // null enquanto o livro não volta

    public Loan(Customer customer, Book book) {
        this.customer = customer;
        this.book = book;
    }

    public Loan(Customer customer, Book book, LocalDate loanDate, LocalDate returnDate) {
        this.customer = customer;
        this.book = book;
        this.loanDate = loanDate;
        this.returnDate = returnDate;
    }

    public boolean isActive() {
        return returnDate == null;
    }

    public void markAsReturned() {
        this.returnDate = LocalDate.now();
    }

    public Customer getCustomer() {
        return customer;
    }

    public Book getBook() {
        return book;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        String status = isActive()
                ? "Ativo há %d dias".formatted(ChronoUnit.DAYS.between(loanDate, LocalDate.now()))
                : "Devolvido em " + returnDate.format(DATE_FORMAT);

        return """
            Empréstimo #%d
               Livro: %s (%s)
               Cliente: %s <%s>
               Retirada: %s
               Status: %s
            """.formatted(
                id,
                book.getTitle(),
                book.getAuthor().getName(),
                customer.getName(),
                customer.getEmail(),
                loanDate.format(DATE_FORMAT),
                status
        );
    }

}