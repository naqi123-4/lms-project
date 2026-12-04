package com.hitms.lms.exception;

/** Indicates that a requested book has no available copies. */
public class BookUnavailableException extends Exception {
  /**
   * Creates the exception with a useful message.
   *
   * @param message the reason the book cannot be issued
   */
  public BookUnavailableException(String message) {
    super(message);
  }
}
