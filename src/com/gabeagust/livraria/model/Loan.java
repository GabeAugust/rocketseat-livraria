package com.gabeagust.livraria.model;

import java.time.LocalDate;

import static com.gabeagust.livraria.model.Book.DATE_FORMAT;

public class Loan {
    private static int nextId = 1;

    private final int id = nextId++;
    private final Customer customer;
    private final Book book;
    private LocalDate loanDate = LocalDate.now();
    private LocalDate returnDate;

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

        String status = isActive() ? "Devolução pendente" : "O livro já foi devolvido";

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