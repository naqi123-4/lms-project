package com.hitms.lms.model;

/** Stores the identifying details of a library book. */
public class Book {
  private final String title;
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
    this.title = title;
    this.author = author;
    this.isbn = isbn;
  }

  /**
   * Returns the book title.
   *
   * @return the book title
   */
  public String getTitle() {
    return this.title;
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
