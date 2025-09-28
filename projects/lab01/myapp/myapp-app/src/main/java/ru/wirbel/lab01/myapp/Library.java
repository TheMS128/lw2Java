package ru.wirbel.lab01.myapp;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private final List<Book> books = new ArrayList<>();

    public void loadBooksFromEnum() {
        for (BookData bd : BookData.values()) {
            books.add(new Book(bd.getTitle(), bd.getAuthor(), bd.getYear()));
        }
    }

    public void printBooks() {
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public List<Book> getBooks() {
        return new ArrayList<>(books);
    }
}