package com.gabeagust.livraria.utils;


import com.gabeagust.livraria.model.*;
import com.gabeagust.livraria.service.LibraryService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private final Scanner scanner = new Scanner(System.in);
    private final LibraryService libraryService = new LibraryService(new Library());

    public Menu() throws IOException {
    }

    private Book addBookMenu(){
        System.out.println("Digite o título do seu livro");

        String title = scanner.nextLine();

        System.out.println("Digite o nome do seu autor");
        String author = scanner.nextLine();

        return new Book(title, new Author(author));
    }

    private void createLoan() {
        System.out.println();
        System.out.println("Cadastro de Empréstimo");

        Book book = selectBook();
        if (book == null) return;

        Customer customer = selectCustomer();
        if (customer == null) return;

        try {
            libraryService.registerLoan(customer, book);
            System.out.println("Empréstimo realizado");
        } catch (IllegalStateException e) {
            System.err.println(e.getMessage());
        }
    }

    private Book selectBook() {
        System.out.println("Digite o título, autor ou id do livro:");
        List<Book> found = libraryService.searchBook(scanner.nextLine());

        if (found.isEmpty()) {
            System.out.println("Nenhum livro encontrado");
            return null;
        }

        Book book = found.get(0);
        System.out.println(book);
        if (!book.getAvailable()){
            System.out.println("Esse livro não pode ser emprestado");
            return null;
        }
        System.out.println("Confirma esse livro? (s/n)");

        return scanner.nextLine().equalsIgnoreCase("s") ? book : null;
    }

    private Customer selectCustomer() {
        System.out.println("Digite o nome, e-mail ou id do cliente:");
        List<Customer> found = libraryService.searchCustomer(scanner.nextLine());

        if (found.isEmpty()) {
            System.out.println("Nenhum cliente encontrado");
            return null;
        }

        Customer customer = found.get(0);
        System.out.println(customer);
        System.out.println("Confirma esse cliente? (s/n)");

        return scanner.nextLine().equalsIgnoreCase("s") ? customer : null;
    }

    private void searchBookMenu() {
        System.out.println("Digite o título, id ou autor para a busca");
        List<Book> found = libraryService.searchBook(scanner.nextLine());

        if (found.isEmpty()) {
            System.out.println("Nenhum livro encontrado");
            return;
        }

        for (Book book : found) {
            System.out.println(book);
        }
    }

    private void addCustomerMenu() {
        System.out.println("Adicionar Cliente");
        System.out.println("Digite o nome do cliente");
        String name = scanner.nextLine();
        System.out.println("Digite o e-mail do cliente");
        String email = scanner.nextLine();

        try {
            libraryService.addCustomer(new Customer(name, email));
            System.out.println("Cliente cadastrado");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private void returnBook() {
        Customer customer = selectCustomer();
        if (customer == null) return;

        List<Loan> activeLoans = new ArrayList<>();
        for (Loan loan : libraryService.getLoans()) {
            if (loan.getCustomer().equals(customer) && loan.isActive()) {
                activeLoans.add(loan);
                System.out.println(loan);
            }
        }

        if (activeLoans.isEmpty()) {
            System.out.println("Esse cliente não tem nenhum empréstimo pendente");
            return;
        }

        Loan chosen = null;
        while (chosen == null) {
            System.out.println("Digite o id do empréstimo para devolução (0 para cancelar): ");
            int loanId = readInt();

            if (loanId == 0) {
                System.out.println("Devolução cancelada");
                return;
            }

            for (Loan loan : activeLoans) {
                if (loan.getId() == loanId) {
                    chosen = loan;
                    break;
                }
            }

            if (chosen == null) {
                System.err.println("Esse id não está na lista de empréstimos pendentes do cliente");
            }
        }

        System.out.println("Confirma a devolução do empréstimo #" + chosen.getId() + "? (s/n)");
        if (scanner.nextLine().equalsIgnoreCase("s")) {
            try {
                libraryService.markBookAsDelivered(chosen.getId());
                System.out.println("Devolução registrada");
            } catch (IllegalStateException | IllegalArgumentException e) {
                System.err.println(e.getMessage());
            }
        } else {
            System.out.println("Devolução cancelada");
        }
    }

    private int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public void showMenu(){
        boolean exit = false;
        while (!exit){
            String menu = """
                    ==========Menu=========
                    1 - Listar Livros
                    2 - Adicionar Livro
                    3 - Buscar Livro
                    4 - Listar Clientes
                    5 - Adicionar Cliente
                    6 - Cadastrar Empréstimo
                    7 - Listar Empréstimos
                    8 - Devolver Livro
                    0 - Sair
                    """;
            System.out.print(menu);
            int option = readInt();

            switch (option){
                case 0:
                    System.out.println("Encerrando...");
                    exit = true;
                    break;
                case 1:
                    System.out.println("====Livros======");
                    System.out.println();
                    libraryService.listBooks();
                    break;
                case 2:
                    System.out.println("====Adicionar Livro====");
                    libraryService.addBook(addBookMenu());
                    break;
                case 3:
                    searchBookMenu();
                    break;
                case 4:
                    System.out.println("====Clientes Cadastrados====");
                    System.out.println();
                    libraryService.listCustomers();
                    break;
                case 5:
                    addCustomerMenu();
                    break;
                case 6:
                    System.out.println();
                    createLoan();
                    break;
                case 7:
                    System.out.println();
                    libraryService.listLoans();
                    break;
                case 8:
                    returnBook();
                    break;
                default:
                    System.err.println("Opção inválida!");
                    System.out.println("Insira uma opção válida...");
                    System.out.println();
                    break;
            }
        }
    }
}
