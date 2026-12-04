package com.hitms.lms.exception;

/** Indicates that a requested member is not registered. */
public class MemberNotFoundException extends Exception {
  /**
   * Creates the exception with a useful message.
   *
   * @param message the reason the member was not found
   */
  public MemberNotFoundException(String message) {
    super(message);
  }
}
