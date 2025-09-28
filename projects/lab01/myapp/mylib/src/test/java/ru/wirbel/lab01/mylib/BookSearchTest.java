package ru.wirbel.lab01.mylib;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;

/** Test class for BookSearch. */
public class BookSearchTest {

  private static class Book {
    String author;
    String title;
    int year;

    Book(String author, String title, int year) {
      this.author = author;
      this.title = title;
      this.year = year;
    }

    String getAuthor() {
      return author;
    }

    String getTitle() {
      return title;
    }

    int getYear() {
      return year;
    }

    @Override
    public String toString() {
      return String.format("Book[author=%s, title=%s, year=%d]",
          author, title, year);
    }
  }

  @Test
  void findByAuthorShouldReturnBooksMatchingAuthorIgnoreCase() {
    List<Book> books = List.of(
        new Book("Иван Иванов", "Приключения", 2001),
        new Book("Пётр Петров", "Наука и жизнь", 1999),
        new Book("иван иванов", "Мистика", 2010)
    );

    List<Book> results = BookSearch.findByAuthor(
        books,
        Book::getAuthor,
        "Иван"
    );

    assertThat(results)
        .hasSize(2)
        .extracting(Book::getTitle)
        .containsExactlyInAnyOrder("Приключения", "Мистика");
  }

  @Test
  void findByYearShouldReturnBooksWithMatchingYear() {
    List<Book> books = List.of(
        new Book("Автор А", "Книга А", 2000),
        new Book("Автор Б", "Книга Б", 2010),
        new Book("Автор В", "Книга В", 2000)
    );

    List<Book> results = BookSearch.findByYear(
        books,
        Book::getYear,
        2000
    );

    assertThat(results)
        .hasSize(2)
        .extracting(Book::getTitle)
        .containsExactlyInAnyOrder("Книга А", "Книга В");
  }
}
