package com.gabeagust.livraria.utils;

import com.gabeagust.livraria.model.Book;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class BookSearch {
    private final List<Book> books;

    private record BookMatch(Book book, int score) {}

    public BookSearch(List<Book> books) {
        this.books = books;
    }

    public List<Book> search(String term) {
        String searchTerm = term.trim().toLowerCase();
        List<BookMatch> matches = new ArrayList<>();

        for (Book book : books) {
            int score = score(book, searchTerm);
            if (score > 0) {
                matches.add(new BookMatch(book, score));
            }
        }

        matches.sort(Comparator.comparingInt(BookMatch::score).reversed()
                .thenComparing(match -> match.book().getTitle()));

        List<Book> result = new ArrayList<>();
        for (BookMatch match : matches) {
            result.add(match.book());
        }
        return result;
    }

    private int score(Book book, String term) {
        String title = book.getTitle().toLowerCase();
        String author = book.getAuthor().getName().toLowerCase();

        if (String.valueOf(book.getId()).equals(term)) return 100;
        if (title.equals(term)) return 90;
        if (title.startsWith(term)) return 70;
        if ((" " + title).contains(" " + term)) return 50;
        if (author.startsWith(term)) return 40;
        if ((" " + author).contains(" " + term)) return 35;
        if (title.contains(term)) return 30;
        if (author.contains(term)) return 10;
        return 0;
    }
}