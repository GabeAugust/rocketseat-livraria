package com.gabeagust.livraria.utils;


import com.gabeagust.livraria.model.Author;
import com.gabeagust.livraria.model.Book;
import com.gabeagust.livraria.model.Library;
import com.gabeagust.livraria.service.LibraryService;

import java.io.IOException;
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

    private void searchBooks(String term){

        List<Book> found = libraryService.searchBook(term);

        if (found.isEmpty()) {
            System.out.println("Nenhum livro encontrado");
        } else {
            found.forEach(System.out::println);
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
                    searchBooks(term);
                    break;
                case 4:
                    System.out.println("====Clientes Cadastrados====");
                    break;
                case 5:
                    System.out.println("Adicionar Cliente");
                    break;
                default:
                    System.err.println("Opção Inválida!!!");
                    System.out.println("Insira uma opção válida...");
                    System.out.println();
                    break;
            }
        }
    }
}
