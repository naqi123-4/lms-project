package com.hitms.lms.service;

import com.hitms.lms.model.Book;
import java.util.HashMap;
import java.util.Map;

/** Manages book stock in a library catalogue. */
public class LibraryService {
  private final Map<String, Book> books = new HashMap<>();
  private final Map<String, Integer> availableCopies = new HashMap<>();
  private final Map<String, Integer> totalCopies = new HashMap<>();

  /**
   * Adds a new book and its initial copies.
   *
   * @param book the book to add
   * @param copies the number of copies
   */
  public void addBook(Book book, int copies) {
    if (copies <= 0 || books.containsKey(book.getIsbn())) {
      throw new IllegalArgumentException("Copies must be positive and ISBN must be new");
    }
    books.put(book.getIsbn(), book);
    availableCopies.put(book.getIsbn(), copies);
    totalCopies.put(book.getIsbn(), copies);
  }

  /**
   * Issues one available copy.
   *
   * @param isbn the ISBN of the book
   * @return true if a copy was issued
   */
  public boolean issueBook(String isbn) {
    int available = availableCopies.getOrDefault(isbn, 0);
    if (available == 0) {
      return false;
    }
    availableCopies.put(isbn, available - 1);
    return true;
  }

  /**
   * Returns one previously issued copy.
   *
   * @param isbn the ISBN of the book
   * @return true if the return was recorded
   */
  public boolean returnBook(String isbn) {
    Integer total = totalCopies.get(isbn);
    if (total == null || availableCopies.get(isbn) >= total) {
      return false;
    }
    availableCopies.put(isbn, availableCopies.get(isbn) + 1);
    return true;
  }

  /**
   * Gets the number of available copies.
   *
   * @param isbn the ISBN of the book
   * @return available copies, or zero for an unknown ISBN
   */
  public int getAvailableCopies(String isbn) {
    return availableCopies.getOrDefault(isbn, 0);
  }
}
