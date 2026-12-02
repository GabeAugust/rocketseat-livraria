package com.gabeagust.livraria;

import java.util.Scanner;

public class Menu {
    private Scanner scanner = new Scanner(System.in);
    private boolean exit = false;
    private String menu = """
            ==========Menu=========
            Deseja listar os livros
            (sim/nao)
            """;
    private String option = "";
    public void exibirMenu(){
        while (!exit){
            System.out.print(menu);
            option = scanner.nextLine();


            if(option.equalsIgnoreCase("sim")){
                System.out.println("listando os livros...");
            }
            else if(option.equalsIgnoreCase("nao")){
                System.out.println("Encerrando o programa...");
                exit = true;
            }
            else{
               System.err.println("Opção Inválida!!!");
                System.out.println("Insira uma opção válida...");
                System.out.println();
            }
        }
    }
}
