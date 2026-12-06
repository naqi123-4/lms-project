package com.hitms.lms.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.hitms.lms.exception.BookUnavailableException;
import com.hitms.lms.model.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LibraryServiceTest {
  private LibraryService service;
  private Book book;

  @BeforeEach
  void setUp() {
    service = new LibraryService();
    book = new Book("Clean Code", "Robert C. Martin", "9780132350884");
  }

  @Test
  void addingBookRecordsAvailableCopies() {
    service.addBook(book, 3);
    assertEquals(3, service.getAvailableCopies(book.getIsbn()));
  }

  @Test
  void issuingBookDecreasesAvailableCopies() throws BookUnavailableException {
    service.addBook(book, 2);
    assertTrue(service.issueBook(book.getIsbn()));
    assertEquals(2, service.getAvailableCopies(book.getIsbn()));
  }

  @Test
  void returningIssuedBookIncreasesAvailableCopies() throws BookUnavailableException {
    service.addBook(book, 1);
    service.issueBook(book.getIsbn());
    assertTrue(service.returnBook(book.getIsbn()));
    assertEquals(1, service.getAvailableCopies(book.getIsbn()));
  }

  @Test
  void issuingExhaustedBookThrows() throws BookUnavailableException {
    service.addBook(book, 1);
    service.issueBook(book.getIsbn());
    assertThrows(BookUnavailableException.class, () -> service.issueBook(book.getIsbn()));
    assertEquals(0, service.getAvailableCopies(book.getIsbn()));
  }

  @Test
  void issuingUnknownBookThrows() {
    assertThrows(BookUnavailableException.class, () -> service.issueBook("unknown"));
    assertEquals(0, service.getAvailableCopies("unknown"));
  }

  @Test
  void addingZeroCopiesIsRejected() {
    assertThrows(IllegalArgumentException.class, () -> service.addBook(book, 0));
    assertEquals(0, service.getAvailableCopies(book.getIsbn()));
  }

  @Test
  void returnCannotExceedTotalCopies() {
    service.addBook(book, 1);
    assertFalse(service.returnBook(book.getIsbn()));
    assertEquals(1, service.getAvailableCopies(book.getIsbn()));
  }

  @Test
  void duplicateIsbnIsRejectedWithoutChangingStock() {
    service.addBook(book, 2);
    assertThrows(IllegalArgumentException.class, () -> service.addBook(book, 3));
    assertEquals(2, service.getAvailableCopies(book.getIsbn()));
  }
}
