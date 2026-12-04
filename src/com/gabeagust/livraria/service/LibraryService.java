package com.gabeagust.livraria.service;

import com.gabeagust.livraria.model.Book;
import com.gabeagust.livraria.model.Customer;
import com.gabeagust.livraria.model.Library;
import com.gabeagust.livraria.model.Loan;

import java.io.IOException;
import java.util.List;

public class LibraryService {
    private final Library library;
    private final LoanService loanService;

    public LibraryService(Library library) throws IOException {
        this.library = new Library();
        loanService = new LoanService();
    }

    public void addBook(Book book){
       library.addBook(book);
    }

    public void addCustomer(Customer customer){
        library.addCustomer(customer);
    }

    public void addLoan(Loan loan){library.addLoan(loan);}

    public void listBooks(){
       library.listBooks();
    }

    public  void listCustomers(){library.listCustomer();}

    public void listLoans(){library.listLoans();}

    public void registerLoan(Customer customer, Book book){
        Loan createdLoan =  loanService.createLoan(customer,book);
        library.addLoan(createdLoan);

    }

    public List<Book> searchBook(String term){
        return library.searchBook(term);
    }

    public List<Customer> searchCustormer(String term){
        return library.searchCustormer(term);
    }

    public void markBookAsDelivered(int loanId) {
        library.markBookAsDelivered(loanId);
    }

    public List<Loan> getLoans(){
        return library.getLoans();
    }
}
