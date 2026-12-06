package com.hitms.lms;

import com.hitms.lms.exception.BookUnavailableException;
import com.hitms.lms.exception.MemberNotFoundException;
import com.hitms.lms.model.Book;
import com.hitms.lms.model.Dvd;
import com.hitms.lms.model.LibraryItem;
import com.hitms.lms.model.LibraryItemFactory;
import com.hitms.lms.model.Loan;
import com.hitms.lms.model.Magazine;
import com.hitms.lms.model.Member;
import com.hitms.lms.service.FineCalculator;
import com.hitms.lms.service.LibraryDatabase;
import com.hitms.lms.service.LibraryService;
import com.hitms.lms.util.AppLogger;
import com.hitms.lms.util.DivisionDemo;
import com.hitms.lms.util.LibraryUtils;
import com.hitms.lms.util.MaxFinder;
import com.hitms.lms.util.ReportUtil;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

/** Demonstrates the library records and utility methods. */
public class Main {

  /**
   * Runs the catalogue, lending, notification and utility demonstrations.
   *
   * @param args command-line arguments (unused)
   */
  public static void main(String[] args) {
    final int area = AreaCalculator.calculateArea(5, 4);
    final double[] prices = {120.0, 200.0, 130.0};
    final Book book = new Book("Clean Code", "Robert C. Martin", "9780132350884");
    final Member member = new Member("M001", "Syed Naqi");
    LibraryDatabase firstDb = LibraryDatabase.getInstance();
    LibraryDatabase secondDb = LibraryDatabase.getInstance();
    LibraryItem dvd = LibraryItemFactory.createLibraryItem("dvd", "The Matrix", "D-014");
    firstDb.addItem(dvd);
    System.out.println("Same database instance: " + (firstDb == secondDb));
    System.out.println("Shared catalogue item: " + secondDb.findItem("D-014"));
    for (String type : List.of("book", "dvd", "magazine")) {
      LibraryItem item = LibraryItemFactory.createLibraryItem(type, "Sample " + type, type + "-01");
      System.out.println("Factory " + type + ": " + item.getLoanPeriodDays() + " days");
    }
    Loan loan = new Loan(dvd, member.getName(), LocalDate.now().minusDays(1));
    loan.addObserver((item, name) -> System.out.println("[EMAIL] " + name
        + ", please return '" + item + "' - it is overdue."));
    loan.addObserver((item, name) -> System.out.println("[LIBRARIAN] Overdue: " + item));
    loan.notifyOverdue();
    System.out.println("Fine for 10 overdue days: " + new FineCalculator().calculateFine(10));
    // LibraryItem is abstract and cannot be instantiated directly.
    List<LibraryItem> catalogue = List.of(book,
        new Dvd("The Matrix", "D-014"),
        new Magazine("National Geographic", "M-102"));
    for (LibraryItem item : catalogue) {
      System.out.println(item + ": loan period = " + item.getLoanPeriodDays() + " days");
    }
    LibraryService library = new LibraryService();
    library.addBook(book, 2);
    System.out.println("Formatted title: " + LibraryUtils.formatTitle(" the great gatsby "));
    System.out.println("Days between: " + LibraryUtils.daysBetween(
        LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 15)));
    ReportUtil.printReport(new int[] {78, 92, 55, 88});
    try {
      System.out.println("Book issued: " + library.issueBook(book.getIsbn()));
      library.issueBook(book.getIsbn());
      library.issueBook(book.getIsbn());
    } catch (BookUnavailableException exception) {
      System.out.println("Issue failed: " + exception.getMessage());
    }
    System.out.println("Available after issue: " + library.getAvailableCopies(book.getIsbn()));
    System.out.println("Book returned: " + library.returnBook(book.getIsbn()));
    System.out.println("Available after return: " + library.getAvailableCopies(book.getIsbn()));
    library.registerMember(member);
    try {
      System.out.println("Registered member: " + library.findMemberById("M001").getName());
      library.findMemberById("M999");
    } catch (MemberNotFoundException exception) {
      System.out.println(exception.getMessage());
    }
    System.out.println("Division result: " + DivisionDemo.safeDivide(10, 2));
    DivisionDemo.safeDivide(10, 0);
    System.out.println("Maximum: " + MaxFinder.findMax(new int[] {-5, -2, -9}));
    try {
      AppLogger.logProgress();
      System.out.println("Progress written to app.log");
    } catch (IOException exception) {
      System.out.println("Could not write app.log: " + exception.getMessage());
    }
    System.out.println("Rectangle area: " + area);
    System.out.println("Total price: " + PriceUtils.total(prices));
    System.out.println("Average price: " + PriceUtils.average(prices));
    System.out.println("Book: " + book.getTitle() + " by " + book.getAuthor());
    System.out.println("Member: " + member.getName() + " (" + member.getMemberId() + ")");
  }
}
