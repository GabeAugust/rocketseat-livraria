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
        System.out.println("Digite o titulo do seu livro");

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
            System.out.println("Esse livro nao pode ser alugado");
            return null;
        }
        System.out.println("Confirma esse livro? (s/n)");

        return scanner.nextLine().equalsIgnoreCase("s") ? book : null;
    }

    private Customer selectCustomer() {
        System.out.println("Digite o nome, e-mail ou id do cliente:");
        List<Customer> found = libraryService.searchCustormer(scanner.nextLine());

        if (found.isEmpty()) {
            System.out.println("Nenhum cliente encontrado");
            return null;
        }

        Customer customer = found.get(0);
        System.out.println(customer);
        System.out.println("Confirma esse cliente? (s/n)");

        return scanner.nextLine().equalsIgnoreCase("s") ? customer : null;
    }

    private void teste(){
        Customer customer = selectCustomer();
        List<Loan> loans = libraryService.getLoans();
        List<Loan> customerLoans = new ArrayList<>();

        for (Loan loan : loans){
            if (loan.getCustomer().equals(customer)){
                customerLoans.add(loan);
                System.out.println(loan);

            }
        }
        if (customerLoans.isEmpty()){
            System.out.println("Esse cliente nao tem nenhum emprestimo cadastrado");
            return;
        }

        System.out.println("Digite o id do emprestimo para fechamento: ");
        int numberLoan = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Confirma esse a devolução desse emprestimo com esse número: " + numberLoan + " (s/n) ");
        String option = scanner.nextLine();

        if (option.equalsIgnoreCase("s")){
            libraryService.markBookAsDelivered(numberLoan);
        }else {
            teste();
        }


    }


    public void exibirMenu(){
        boolean exit = false;
        while (!exit){
            String menu = """
                    ==========Menu=========
                    1 - Listar Livros
                    2 - Adicionar Livro
                    3 - Buscar Livro
                    4 - Listar Clientes
                    5 - Adicionar Cliente
                    6 - Cadastrar Emprestimo
                    7 - Listar Emprestimos
                    8 - Devolver Livro
                    """;
            System.out.print(menu);
            int option = Integer.parseInt(scanner.nextLine());

            switch (option){
                case 0:
                    System.out.println("Encerrando...");
                    exit = true;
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
                    System.out.println("Digite o nome do livro, id ou autor pra busca");
                    String term = scanner.nextLine();
                    libraryService.searchBook(term);
                    break;
                case 4:
                    System.out.println("====Clientes Cadastrados====");
                    System.out.println();
                    libraryService.listCustomers();
                    break;
                case 5:
                    System.out.println("Adicionar Cliente");
                    System.out.println("Digite o nome do cliente");
                    String name = scanner.nextLine();
                    System.out.println("Digite o email do cliente");
                    String email = scanner.nextLine();
                    libraryService.addCustomer(new Customer(name, email));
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
                    teste();

                default:
                    System.err.println("Opção Inválida!!!");
                    System.out.println("Insira uma opção válida...");
                    System.out.println();
                    break;
            }
        }
    }
}
