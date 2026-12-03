package com.gabeagust.livraria.model;

import java.util.Random;

public class Customer {
    Random random = new Random();
    private final Integer id = random.nextInt();
    private String name;
    private String email;

    public Customer(String name, String email)  {
        this.name = name;
        setEmail(email);
    }

    private void setEmail(String email) {
        if (email == null || !email.matches("^[\\w.+-]+@[\\w-]+\\.[\\w.]+$")){
           System.err.println("Email inválido");
        }

        this.email = email;
    }


    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return """
            #%d - %s
               E-mail: %s
            """.formatted(id, name, email);
    }
}
