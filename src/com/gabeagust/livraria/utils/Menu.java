package com.gabeagust.livraria.utils;


import com.gabeagust.livraria.model.Library;
import com.gabeagust.livraria.service.LibraryService;

import java.io.IOException;
import java.util.Scanner;

public class Menu {
    private Scanner scanner = new Scanner(System.in);
    private boolean exit = false;
    private final LibraryService libraryService = new LibraryService(new Library());
    private String menu = """
            ==========Menu=========
            1 - Listar Livros
            2 - Adicionar Livro
            3 - Buscar Livro
            4 - Listar Clientes
            5 - Adicionar Cliente
            """;
    private Integer option = null;

    public Menu() throws IOException {
    }

    public void exibirMenu(){
        while (!exit){
            System.out.print(menu);
            option = scanner.nextInt();
            switch (option){
                case 1:
                    System.out.println("====Livros======");
                    System.out.println();
                    libraryService.listBooks();
                    break;
                case 2:
                    System.out.println("Adicionar Livro");
                    break;
                case 3:
                    System.out.println("Digite o nome do livro, id ou autor pra busca");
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
