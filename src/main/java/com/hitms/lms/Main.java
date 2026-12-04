package com.hitms.lms;

/** Demonstrates the library records and utility methods. */
public class Main {

  /**
   * Prints sample results from the calculator and price utilities.
   *
   * @param args command-line arguments (unused)
   */
  public static void main(String[] args) {
    int area = AreaCalculator.calculateArea(5, 4);
    double[] prices = {120.0, 200.0, 130.0};
    Book book = new Book("Clean Code", "Robert C. Martin", "9780132350884");
    Member member = new Member("M001", "Syed Naqi");
    System.out.println("Rectangle area: " + area);
    System.out.println("Total price: " + PriceUtils.total(prices));
    System.out.println("Average price: " + PriceUtils.average(prices));
    System.out.println("Book: " + book.getTitle() + " by " + book.getAuthor());
    System.out.println("Member: " + member.getName() + " (" + member.getMemberId() + ")");
  }
}
