package com.gabeagust.livraria.model;

public class Customer {
    private static int nextId = 1;

    private final Integer id = nextId++;
    private String name;
    private String email;

    public Customer(String name, String email)  {
        this.name = name;
        setEmail(email);
    }

    private void setEmail(String email) {
        if (email == null || !email.matches("^[\\w.+-]+@[\\w-]+\\.[\\w.]+$")){
            throw new IllegalArgumentException("E-mail inválido: " + email);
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
