package ru.wirbel.lab01.mylib;

import java.util.ArrayList;
import java.util.List;

/** Utility class for searching books. */
public class BookSearch {

  /** Finds books by author. */
  public static <T> List<T> findByAuthor(List<T> books,
      java.util.function.Function<T, String> getAuthor, String author) {
    List<T> results = new ArrayList<>();
    for (T book : books) {
      if (getAuthor.apply(book).toLowerCase()
          .contains(author.toLowerCase())) {
        results.add(book);
      }
    }
    return results;
  }

  /** Finds books by year. */
  public static <T> List<T> findByYear(List<T> books,
      java.util.function.Function<T, Integer> getYear, int year) {
    List<T> results = new ArrayList<>();
    for (T book : books) {
      if (getYear.apply(book) == year) {
        results.add(book);
      }
    }
    return results;
  }

  /** Finds books by title. */
  public static <T> List<T> findByTitle(List<T> books,
      java.util.function.Function<T, String> getTitle, String title) {
    List<T> results = new ArrayList<>();
    for (T book : books) {
      if (getTitle.apply(book).toLowerCase()
          .contains(title.toLowerCase())) {
        results.add(book);
      }
    }
    return results;
  }

  /** Prints search results. */
  public static <T> void printSearchResults(List<T> results,
      String criteria) {
    System.out.println("Search results by criteria '" + criteria + "':");
    if (results.isEmpty()) {
      System.out.println("Nothing found");
    } else {
      for (T book : results) {
        System.out.println(book.toString());
      }
    }
  }
}
