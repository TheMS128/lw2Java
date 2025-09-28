package ru.wirbel.lab01.mylib;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;

/** Utility class for library statistics. */
public class LibraryStatistics {

  /** Gets total books count. */
  public static <T> int getTotalBooks(List<T> books) {
    return books.size();
  }

  /** Gets average year. */
  public static <T> double getAverageYear(List<T> books,
      Function<T, Integer> getYear) {
    if (books.isEmpty()) {
      return 0.0;
    }
    int sum = 0;
    for (T book : books) {
      sum += getYear.apply(book);
    }
    return (double) sum / books.size();
  }

  /** Gets earliest year. */
  public static <T> int getEarliestYear(List<T> books,
      Function<T, Integer> getYear) {
    if (books.isEmpty()) {
      return 0;
    }
    int minYear = Integer.MAX_VALUE;
    for (T book : books) {
      int y = getYear.apply(book);
      if (y < minYear) {
        minYear = y;
      }
    }
    return minYear;
  }

  /** Gets latest year. */
  public static <T> int getLatestYear(List<T> books,
      Function<T, Integer> getYear) {
    if (books.isEmpty()) {
      return 0;
    }
    int maxYear = Integer.MIN_VALUE;
    for (T book : books) {
      int y = getYear.apply(book);
      if (y > maxYear) {
        maxYear = y;
      }
    }
    return maxYear;
  }

  /** Gets unique authors count. */
  public static <T> int getUniqueAuthorsCount(List<T> books,
      Function<T, String> getAuthor) {
    Set<String> authors = new HashSet<>();
    for (T book : books) {
      authors.add(getAuthor.apply(book));
    }
    return authors.size();
  }

  /** Prints statistics. */
  public static <T> void printStatistics(List<T> books,
      Function<T, String> getAuthor, Function<T, Integer> getYear) {
    System.out.println("Library statistics:");
    System.out.println("Total number of books: " + getTotalBooks(books));
    System.out.println("Average year of publication: "
        + String.format("%.1f", getAverageYear(books, getYear)));
    System.out.println("The earliest year: "
        + getEarliestYear(books, getYear));
    System.out.println("The latest year: "
        + getLatestYear(books, getYear));
    System.out.println("Number of unique authors: "
        + getUniqueAuthorsCount(books, getAuthor));
  }
}
