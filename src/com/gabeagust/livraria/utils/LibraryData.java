package com.gabeagust.livraria.utils;

import com.gabeagust.livraria.model.Book;
import com.gabeagust.livraria.model.Customer;
import com.gabeagust.livraria.model.Loan;

import java.util.List;

public record LibraryData(List<Book> books, List<Customer> customers, List<Loan> loans) {}