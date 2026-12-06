package com.hitms.lms.model;

/** Stores the identifying details of a library book. */
public class Book extends LibraryItem {
  private final String author;
  private final String isbn;

  /**
   * Creates a book record.
   *
   * @param title the title of the book
   * @param author the author of the book
   * @param isbn the book's ISBN
   */
  public Book(String title, String author, String isbn) {
    super(title, isbn);
    this.author = author;
    this.isbn = isbn;
  }

  @Override
  public int getLoanPeriodDays() {
    return 14;
  }

  /**
   * Returns the book author.
   *
   * @return the book author
   */
  public String getAuthor() {
    return this.author;
  }

  /**
   * Returns the book ISBN.
   *
   * @return the book ISBN
   */
  public String getIsbn() {
    return this.isbn;
  }
}
