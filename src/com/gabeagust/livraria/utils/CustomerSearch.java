package com.gabeagust.livraria.utils;

import com.gabeagust.livraria.model.Customer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CustomerSearch {
    private final List<Customer> customers;

    private record CustomerMatch(Customer customer, int score) {}

    public CustomerSearch(List<Customer> customers) {
        this.customers = customers;
    }

    public List<Customer> search(String term) {
        String searchTerm = term.trim().toLowerCase();
        List<CustomerMatch> matches = new ArrayList<>();

        for (Customer customer : customers) {
            int score = score(customer, searchTerm);
            if (score > 0) {
                matches.add(new CustomerMatch(customer, score));
            }
        }

        matches.sort(Comparator.comparingInt(CustomerMatch::score).reversed()
                .thenComparing(match -> match.customer().getName()));

        List<Customer> result = new ArrayList<>();
        for (CustomerMatch match : matches) {
            result.add(match.customer());
        }
        return result;
    }

    private int score(Customer customer, String term) {
        String name = customer.getName().toLowerCase();
        String email = customer.getEmail().toLowerCase();

        if (String.valueOf(customer.getId()).equals(term)) return 100; // id exato
        if (name.equals(term)) return 90;                            // nome exato
        if (name.startsWith(term)) return 70;                        // começo do nome
        if ((" " + name).contains(" " + term)) return 50;            // começo de outra palavra
        if (name.contains(term)) return 30;                          // meio do nome
        if (email.startsWith(term)) return 20;                       // começo do e-mail
        if (email.contains(term)) return 10;                         // meio do e-mail
        return 0;                                                    // não encontrou
    }
}
