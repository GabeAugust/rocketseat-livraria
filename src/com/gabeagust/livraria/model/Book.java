package com.gabeagust.livraria.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class Book {

    Random random = new Random();
    private final Integer id = random.nextInt(); ;
    private String title;
    private Author author;
    private Boolean available;
    private final LocalDate registrationDate = LocalDate.now();
    private LocalDate lastUpdatedDate;

    public Book() {
    }

    public Book(String title, Author author) {
        this.title = title;
        this.author = author;
        this.available = true;
        this.lastUpdatedDate = LocalDate.now();
    }

    public Integer getId(){
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
        this.lastUpdatedDate = LocalDate.now();
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public LocalDate getLastUpdatedDate() {
        return lastUpdatedDate;
    }

    public void setLastUpdatedDate(LocalDate lastUpdatedDate) {
        this.lastUpdatedDate = lastUpdatedDate;
    }


    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    public String toString() {
        return """
            #%d - %s
               Autor: %s
               Status: %s
               Cadastro: %s | Atualização: %s
            """.formatted(
                id,
                title,
                author,
                available ? "Disponível" : "Emprestado",
                registrationDate.format(DATE_FORMAT),
                lastUpdatedDate.format(DATE_FORMAT)
        );
    }
}
