package com.gabeagust.livraria.model;

import com.gabeagust.livraria.utils.*;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;


public class Library {
    private List<Book> books = new ArrayList<>();
    private List<Author> authors = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Loan> loans = new ArrayList<>();

    public Library() throws IOException {
        LibraryData data = new LibraryCsvLoader().load(Path.of("biblioteca.csv"));
        books = data.books();
        customers = data.customers();
        loans = data.loans();

    }

    public void addBook(Book book){
        books.add(book);
    }

    public void addCustomer(Customer customer){
        customers.add(customer);
    }

    public void addLoan(Loan loan){
        loans.add(loan);
    }

    public void listBooks(){
        for (Book book : books){
            System.out.println(book);
        }
    }

    public void listCustomer(){
        for(Customer customer : customers){
            System.out.println(customer);
        }
    }

    public void listLoans() {
        for(Loan loan: loans){
            if (!loan.isClosed()) System.out.println(loan);
        }
    }

    public List<Book> searchBook(String term) {
        return new BookSearch(books).search(term);
    }

    public List<Customer> searchCustormer(String term){
        return new CustomerSearch(customers).search(term);
    }

    public List<Loan> getLoans() {
        return List.copyOf(loans);
    }


    public void markBookAsDelivered(int loanId) {
        Loan loan = findLoanById(loanId);

        if (!loan.isActive()) {
            throw new IllegalStateException("Esse empréstimo já foi devolvido");
        }

        loan.markAsReturned();
        loan.getBook().setAvailable(true);
    }

    private Loan findLoanById(int loanId) {
        for (Loan loan : loans) {
            if (loan.getId() == loanId) {
                return loan;
            }
        }
        throw new IllegalArgumentException("Empréstimo não encontrado: " + loanId);
    }

}
