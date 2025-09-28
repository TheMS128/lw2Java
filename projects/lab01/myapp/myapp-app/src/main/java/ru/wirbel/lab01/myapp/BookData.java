package ru.wirbel.lab01.myapp;

public enum BookData {
    BOOK1("Title1", "Author1", 2000),
    BOOK2("Title2", "Author2", 2010),
    BOOK3("Title3", "Author3", 2015);

    private final String title;
    private final String author;
    private final int year;

    BookData(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }
}