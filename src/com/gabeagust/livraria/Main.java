package com.gabeagust.livraria;

import com.gabeagust.livraria.model.Author;
import com.gabeagust.livraria.model.Book;
import com.gabeagust.livraria.model.Library;
import com.gabeagust.livraria.service.LibraryService;
import com.gabeagust.livraria.utils.Menu;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {

        Menu menu = new Menu();
        menu.exibirMenu();

    }

}
