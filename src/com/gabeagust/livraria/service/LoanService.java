package com.gabeagust.livraria.service;

import com.gabeagust.livraria.model.Book;
import com.gabeagust.livraria.model.Customer;
import com.gabeagust.livraria.model.Library;
import com.gabeagust.livraria.model.Loan;

import java.util.ArrayList;
import java.util.List;

public class LoanService {
    private final Library library;

    public LoanService(Library library) {
        this.library = library;
    }

    public Loan createLoan(Customer customer, Book book) {
        if (!book.getAvailable()) {
            throw new IllegalStateException("Esse livro já está emprestado");
        }
        Loan loan = new Loan(customer, book);
        book.setAvailable(false);
        library.addLoan(loan);
        return loan;
    }

    public void returnBook(Book book) {
        Loan loan = findActiveLoan(book);
        loan.markAsReturned();
        book.setAvailable(true);
    }

    public List<Loan> listActiveLoans() {
        List<Loan> result = new ArrayList<>();
        for (Loan loan : library.getLoans()) {
            if (loan.isActive()) {
                result.add(loan);
            }
        }
        return result;
    }

    private Loan findActiveLoan(Book book) {
        for (Loan loan : library.getLoans()) {
            if (loan.getBook().equals(book) && loan.isActive()) {
                return loan;
            }
        }
        throw new IllegalStateException("Esse livro não está emprestado");
    }
}
