package com.gabeagust.livraria.service;

import com.gabeagust.livraria.model.Book;
import com.gabeagust.livraria.model.Customer;
import com.gabeagust.livraria.model.Library;
import com.gabeagust.livraria.model.Loan;

import java.util.ArrayList;
import java.util.List;

public class LoanService {

    public LoanService() {
    }

    public Loan createLoan(Customer customer, Book book) {
        if (!book.getAvailable()) {
            throw new IllegalStateException("Esse livro já está emprestado");
        }
        Loan loan = new Loan(customer, book);
        book.setAvailable(false);
        return loan;
    }

}
