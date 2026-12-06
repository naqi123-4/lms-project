package com.hitms.lms;

import com.hitms.lms.exception.BookUnavailableException;
import com.hitms.lms.model.Book;
import com.hitms.lms.model.Loan;
import com.hitms.lms.model.Member;
import com.hitms.lms.service.LibraryService;
import java.time.LocalDate;

/** Demonstrates a lending workflow and an overdue notification. */
public class LibraryDemo {
  /** Runs the demonstration with an in-memory catalogue.
   *
   * @param args command-line arguments (unused)
   * @throws BookUnavailableException if the demonstration book cannot be issued
   */
  public static void main(String[] args) throws BookUnavailableException {
    LibraryService library = new LibraryService();
    Book book = new Book("Clean Code", "Robert C. Martin", "9780132350884");
    Member member = new Member("M001", "Syed Naqi");
    library.registerMember(member);
    library.addBook(book, 1);
    System.out.println("Added: " + book.getTitle());
    System.out.println("Available copies: " + library.getAvailableCopies(book.getIsbn()));

    library.issueBook(book.getIsbn());
    System.out.println("Issued to: " + member.getName());
    System.out.println("Available copies: " + library.getAvailableCopies(book.getIsbn()));

    Loan loan = new Loan(book, member.getName(), LocalDate.now().minusDays(1));
    loan.addObserver((item, name) -> System.out.println("Overdue notice: " + name
        + ", please return " + item));
    loan.notifyOverdue();

    System.out.println("Returned: " + library.returnBook(book.getIsbn()));
    System.out.println("Available copies: " + library.getAvailableCopies(book.getIsbn()));
  }
}
