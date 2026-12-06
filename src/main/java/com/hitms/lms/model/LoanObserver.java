package com.hitms.lms.model;

/** Receives notifications about overdue loans. */
@FunctionalInterface
public interface LoanObserver {
  /** Handles an overdue item and its member.
   *
   * @param item the overdue item
   * @param memberName the borrower's name
   */
  void onOverdue(LibraryItem item, String memberName);
}
