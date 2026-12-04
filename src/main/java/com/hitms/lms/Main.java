package com.hitms.lms;

import com.hitms.lms.model.Book;
import com.hitms.lms.model.Member;
import com.hitms.lms.service.LibraryService;
import com.hitms.lms.util.LibraryUtils;
import com.hitms.lms.util.ReportUtil;
import java.time.LocalDate;

/** Demonstrates the library records and utility methods. */
public class Main {

  /**
   * Prints sample results from the calculator and price utilities.
   *
   * @param args command-line arguments (unused)
   */
  public static void main(String[] args) {
    final int area = AreaCalculator.calculateArea(5, 4);
    final double[] prices = {120.0, 200.0, 130.0};
    Book book = new Book("Clean Code", "Robert C. Martin", "9780132350884");
    final Member member = new Member("M001", "Syed Naqi");
    LibraryService library = new LibraryService();
    library.addBook(book, 2);
    System.out.println("Formatted title: " + LibraryUtils.formatTitle(" the great gatsby "));
    System.out.println("Days between: " + LibraryUtils.daysBetween(
        LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 15)));
    ReportUtil.printReport(new int[] {78, 92, 55, 88});
    System.out.println("Book issued: " + library.issueBook(book.getIsbn()));
    System.out.println("Available after issue: " + library.getAvailableCopies(book.getIsbn()));
    System.out.println("Book returned: " + library.returnBook(book.getIsbn()));
    System.out.println("Available after return: " + library.getAvailableCopies(book.getIsbn()));
    System.out.println("Rectangle area: " + area);
    System.out.println("Total price: " + PriceUtils.total(prices));
    System.out.println("Average price: " + PriceUtils.average(prices));
    System.out.println("Book: " + book.getTitle() + " by " + book.getAuthor());
    System.out.println("Member: " + member.getName() + " (" + member.getMemberId() + ")");
  }
}
