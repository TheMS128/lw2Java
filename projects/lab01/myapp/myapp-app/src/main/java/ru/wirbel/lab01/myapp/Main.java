package ru.wirbel.lab01.myapp;

import ru.wirbel.lab01.mylib.BookSearch;
import ru.wirbel.lab01.mylib.LibraryStatistics;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        library.loadBooksFromEnum();

        List<Book> books = library.getBooks();

        System.out.println("Books in library:");
        library.printBooks();

        System.out.println("\n--- Find ---");
        List<Book> foundByAuthor = BookSearch.findByAuthor(books, Book::getAuthor, "Author1");
        BookSearch.printSearchResults(foundByAuthor, "Author1");

        List<Book> foundByYear = BookSearch.findByYear(books, Book::getYear, 2010);
        BookSearch.printSearchResults(foundByYear, "год 2010");

        List<Book> foundByTitle = BookSearch.findByTitle(books, Book::getTitle, "Title");
        BookSearch.printSearchResults(foundByTitle, "Title");

        System.out.println("\n--- Statistics ---");
        LibraryStatistics.printStatistics(books, Book::getAuthor, Book::getYear);
    }
}