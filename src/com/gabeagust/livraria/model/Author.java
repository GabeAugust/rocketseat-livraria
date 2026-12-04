package com.gabeagust.livraria.model;

import java.time.LocalDate;

public class Author {
    private static int nextId = 1;

    private final Integer id = nextId++;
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
