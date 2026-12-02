package com.gabeagust.livraria.model;

import java.time.LocalDate;
import java.util.Random;

public class Author {
    Random random = new Random();
    private final Integer id = random.nextInt();
    private String name;
    private LocalDate dateOfBirth;

    public Author(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}
